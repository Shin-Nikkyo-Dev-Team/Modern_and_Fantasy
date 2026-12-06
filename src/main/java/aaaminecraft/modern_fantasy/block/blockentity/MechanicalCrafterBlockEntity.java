package aaaminecraft.modern_fantasy.block.blockentity;

import aaaminecraft.modern_fantasy.MainEntrance;
import aaaminecraft.modern_fantasy.item.customs.MachineModuleItem;
import aaaminecraft.modern_fantasy.logics.energy.electronic.ElectricalEnergyDefinition;
import aaaminecraft.modern_fantasy.logics.mechanical_crafter.core.MachineModuleInventory;
import aaaminecraft.modern_fantasy.logics.mechanical_crafter.module.MachineModuleDefinition;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.items.ItemStackHandler;

import java.util.Optional;

/**
 * <h1>MechanicalCrafterBlockEntityクラス</h1>
 *
 * <p>
 *     Mechanical Crafterの機械本体を管理するBlockEntity。
 *     モジュールの装着状態、専用インベントリ、エネルギーを管理する。
 * </p>
 *
 * <p>
 *     モジュール交換時には旧モジュールの専用インベントリを回収し、
 *     プレイヤーのインベントリへ返却する。
 *     収容できないアイテムはプレイヤーの位置にドロップする。
 * </p>
 */
public class MechanicalCrafterBlockEntity extends MachineBlockEntity{

    /** 機械の識別子 */
    public static final ResourceLocation MACHINE_ID =
            new ResourceLocation(MainEntrance.MODID, "mechanical_crafter");

    /** モジュールスロットのNBTキー */
    private static final String TAG_MODULE_INVENTORY = "module_inventory";

    /** モジュール専用インベントリのNBTキー */
    private static final String TAG_PROCESSING_INVENTORY = "processing_inventory";

    /** エネルギー容量 */
    private static final double ENERGY_CAPACITY = 10000.0;

    /**
     * モジュール専用インベントリ。
     *
     * <p>
     *     1スロットのみを持ち、
     *     メカニカルクラフターに対応したMachineModuleItemのみ装着できる。
     * </p>
     */
    private final ItemStackHandler moduleInventory = new ItemStackHandler(1) {

        /**
         * スロットにアイテムを挿入できるか判定する。
         *
         * @param slot  スロット番号
         * @param stack 挿入するアイテム
         * @return 装着可能ならtrue
         */
        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return slot == 0
                    && !stack.isEmpty()
                    && stack.getItem() instanceof MachineModuleItem module
                    && module.isCompatibleWith(MACHINE_ID);
        }

        /**
         * スロットの最大スタック数を取得する。
         *
         * @param slot スロット番号
         * @return 最大スタック数(1)
         */
        @Override
        public int getSlotLimit(int slot) {
            return 1;
        }

        /**
         * インベントリの内容が変更された際に呼び出される。
         *
         * @param slot 変更されたスロット番号
         */
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }
    };

    /** 現在装着されているモジュールの専用インベントリ */
    private MachineModuleInventory processingInventory;

    /**
     * メカニカルクラフターを生成する。
     *
     * @param pos Blockの座標クラス(BlockPos)
     * @param state Blockの状態クラス(BlockState)
     */
    public MechanicalCrafterBlockEntity(BlockPos pos, BlockState state) {
        super(MFBlockEntities.MECHANICAL_CRAFTER.get(), pos, state, new ElectricalEnergyDefinition(), ENERGY_CAPACITY);
    }

    /**
     * モジュールインベントリを取得する。
     *
     * @return モジュール専用ItemStackHandler
     */
    public ItemStackHandler getModuleInventory() {
        return moduleInventory;
    }

    /**
     * 現在装着されているモジュールを取得する。
     *
     * @return 装備されているモジュール。未装着なら空のItemStack
     */
    public ItemStack getInstalledModule() {
        return moduleInventory.getStackInSlot(0);
    }

    /**
     * モジュールが装着されているか判定する。
     *
     * @return 装着されている場合はtrue
     */
    public boolean hasModule() {
        return !getInstalledModule().isEmpty();
    }

    /**
     * 現在装着されているモジュールが有効か判定する。
     *
     * @return 有効なモジュールが装着されている場合はtrue
     */
    public boolean hasValidModule() {
        ItemStack stack = getInstalledModule();

        if (stack.isEmpty()) return false;
        if (!(stack.getItem() instanceof MachineModuleItem module)) return false;

        return module.isCompatibleWith(MACHINE_ID);
    }

    /**
     * 現在のモジュール定義を取得する。
     *
     * @return モジュール定義。未装着・未登録の場合はempty
     */
    public Optional<MachineModuleDefinition> getModuleDefinition() {
        ItemStack stack = getInstalledModule();
        if (stack.isEmpty() || !(stack.getItem() instanceof MachineModuleItem module) )
            return Optional.empty();

        return module.getDefinition();
    }

    /**
     * モジュール専用インベントリを取得する。
     *
     * @return 専用インベントリ。未装着の場合はnull
     */
    public MachineModuleInventory getProcessingInventory() {
        return processingInventory;
    }

    /**
     * 新しいモジュール専用インベントリを生成する。
     *
     * @param definition モジュール定義
     * @return 生成されたインベントリ
     */
    private MachineModuleInventory createProcessingInventory(MachineModuleDefinition definition) {
        return new MachineModuleInventory(definition) {

            @Override
            protected  void onContentsChanged(int slot) {
                setChanged();
            }
        };
    }

    /**
     * モジュールを交換する。
     *
     * <P>
     *     旧モジュールの専用インベントリとモジュール本体を
     *     プレイヤーへ返却した後、新しいモジュールを装着する。
     * </P>
     *
     * <p>
     *     プレイヤーのインベントリに収容できないアイテムは、
     *     プレイヤーの位置にドロップする。
     * </p>
     *
     * <p>
     *     この処理はサーバー側でのみ実行する。
     *     成功した場合、新しいモジュールを1個消費する。
     * </p>
     *
     * @param player 交換を行うプレイヤー
     * @param newModuleStack 装着するモジュール
     * @return 交換に成功した場合true
     */
    public boolean replaceModule(
            ServerPlayer player,
            ItemStack newModuleStack
    ) {
        if (player == null
                || newModuleStack == null
                || newModuleStack.isEmpty()
                || level == null
                || level.isClientSide
                || player.level() != level) return false;

        // 新しいモジュールの種類と互換性を確認
        if (!(newModuleStack.getItem() instanceof MachineModuleItem module))
            return false;

        if (!module.isCompatibleWith(MACHINE_ID) || module.getDefinition().isEmpty())
            return false;

        // 同じモジュールへの交換は行わない
        if (!getInstalledModule().isEmpty() && ItemStack.isSameItem(getInstalledModule(), newModuleStack))
            return false;

        // 旧モジュール専用インベントリのアイテムを返却
        returnProcessingItem(player);

        // 旧モジュール本体を返却
        ItemStack oldModule = moduleInventory.extractItem(0, 1, false);
        if (!oldModule.isEmpty()) returnItemToPlayer(player, oldModule);

        // 新しいモジュールを1個消費
        ItemStack installedStack = newModuleStack.copyWithCount(1);
        newModuleStack.shrink(1);
        moduleInventory.setStackInSlot(0, newModuleStack);

        // 新しいモジュール定義に対応したインベントリを生成
        MachineModuleDefinition definition = module.getDefinition().orElseThrow();

        processingInventory = createProcessingInventory(definition);
        setChanged();
        return true;
    }

    /**
     * 現在のモジュール専用インベントリからアイテムを回収する。
     *
     * @param player 返却先プレイヤー
     */
    private void returnProcessingItem(ServerPlayer player) {
        if (processingInventory == null) return;

        for (int slot = 0; slot < processingInventory.getSlots(); slot++) {

            ItemStack stack = processingInventory.extractItem(
                    slot, processingInventory.getSlotLimit(slot), false
            );
            if (!stack.isEmpty()) returnItemToPlayer(player, stack);
        }

        processingInventory = null;
    }

    /**
     * アイテムをプレイヤーへ返却する、
     *
     * <p>インベントリに収容できない場合はドロップする。</p>
     *
     * @param player 返却先プレイヤー
     * @param stack 返却するアイテム
     */
    private void returnItemToPlayer(ServerPlayer player, ItemStack stack) {
        if (stack.isEmpty()) return;
        player.getInventory().add(stack);

        if (!stack.isEmpty()) player.drop(stack, false);
    }

    /**
     * 機械固有のデータをNBTに保存する。
     *
     * @param tag 保存先NBT
     */
    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);

        if (tag.contains(TAG_MODULE_INVENTORY, CompoundTag.TAG_COMPOUND)) {
            moduleInventory.deserializeNBT(
                    tag.getCompound(TAG_MODULE_INVENTORY)
            );
        }
    }

    /**
     * NBTから機械固有のデータを復元する。
     *
     * <p>
     *     保存データが現在のエネルギー容量を超えている場合は、
     *     現在の最大容量まで補正する。
     * </p>
     *
     * @param tag 読み込み元NBT
     */
    @Override
    public void load(CompoundTag tag) {
        super.load(tag);

        if (tag.contains(TAG_MODULE_INVENTORY, Tag.TAG_COMPOUND))
            moduleInventory.deserializeNBT(tag.getCompound(TAG_MODULE_INVENTORY));

        processingInventory = null;

        // 装着中のモジュールから専用インベントリを再構築
        getModuleDefinition().ifPresent(definition -> {
            processingInventory = createProcessingInventory(definition);

            if (tag.contains(
                    TAG_PROCESSING_INVENTORY,
                    CompoundTag.TAG_COMPOUND
            )) processingInventory.deserializeNBT(tag.getCompound(TAG_PROCESSING_INVENTORY));
        });
    }
}

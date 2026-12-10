package aaaminecraft.modern_fantasy.menu;

import aaaminecraft.modern_fantasy.block.MFBlocks;
import aaaminecraft.modern_fantasy.block.blockentity.MechanicalCrafterBlockEntity;
import aaaminecraft.modern_fantasy.logics.mechanical_crafter.core.MachineModuleInventory;
import aaaminecraft.modern_fantasy.logics.mechanical_crafter.core.ProcessingState;
import aaaminecraft.modern_fantasy.logics.mechanical_crafter.module.MachineModuleDefinition;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.SlotItemHandler;

/**
 * <h1>MechanicalCrafterMenuクラス</h1>
 *
 * <p>
 *     Mechanical CrafterのGUI操作とスロット構成を管理する。
 *     装着されているモジュールに応じて加工用スロットを構築する。
 * </p>
 *
 * <p>
 *     モジュール交換時はGUIを閉じる。
 *     再度開くことで新しいモジュールのスロット構成を反映する。
 * </p>
 */
public class MechanicalCrafterMenu extends AbstractContainerMenu {

    /** モジュールスロットのインデックス */
    private static final int MODULE_SLOT_INDEX = 0;

    /** スロットの基本配置 */
    private static final int SLOT_SIZE = 18;
    private static final int SLOT_START_X = 8;
    private static final int SLOT_START_Y = 36;
    private static final int MAX_COLUMNS = 9;

    /** プレイヤーインベントリの基本位置 */
    private static final int PLAYER_INVENTORY_X = 8;
    private static final int PLAYER_INVENTORY_Y_OFFSET = 14;

    private final MechanicalCrafterBlockEntity crafterEntity;
    private final ContainerData dataAccess;
    private final int machineSlotRows;
    private final int playerInventoryY;

    /**
     * コンストラクタ。
     */
    public MechanicalCrafterMenu(
            MenuType<?> menuType,
            int containerId,
            Inventory playerInventory,
            MechanicalCrafterBlockEntity mechanicalEntity
    ) {
        super(menuType, containerId);

        this.crafterEntity = mechanicalEntity;
        this.dataAccess = createContainerData();

        // モジュール交換前後でメニューを作り直すため、
        // コンストラクタ時点のスロット構成を固定する。
        MachineModuleInventory processingInventory = mechanicalEntity.getProcessingInventory();
        MachineModuleDefinition definition = mechanicalEntity.getModuleDefinition().orElse(null);

        int inputCount;
        if (definition == null) inputCount = 0;
        else inputCount = definition.inputSlotCount();

        int outputCount;
        if (definition == null) outputCount = 0;
        else outputCount = definition.outputSlotCount();

        // 入力・出力それぞれの必要行数
        int inputRows = (inputCount + MAX_COLUMNS - 1) / MAX_COLUMNS;
        int outputRows = (outputCount + MAX_COLUMNS - 1) / MAX_COLUMNS;

        // 機械全体の行数
        this.machineSlotRows = Math.max(1, inputRows + outputRows);

        this.playerInventoryY =
                SLOT_START_Y
                        + machineSlotRows * SLOT_SIZE
                        + PLAYER_INVENTORY_Y_OFFSET;

        // モジュール装着スロット
        addSlot(new SlotItemHandler(
                mechanicalEntity.getModuleInventory(),
                MODULE_SLOT_INDEX,
                80,
                12
        ) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }

            @Override
            public boolean mayPickup(Player player) {
                return false;
            }
        });

        // モジュールの処理スロット
        if (processingInventory != null && definition != null) {
            addProcessingSlots(processingInventory, inputCount, outputCount);
        }

        // プレイヤーインベントリ
        addPlayerInventory(playerInventory);
        addDataSlots(dataAccess);
    }

    /**
     * モジュールの入出力スロットを配置する。
     */
    private void addProcessingSlots(
            MachineModuleInventory inventory,
            int inputCount,
            int outputCount
    ) {
//        // 入力スロット
//        for (int i = 0; i < inputCount; i++) {
//            int x = SLOT_START_X + (i % MAX_COLUMNS) * SLOT_SIZE;
//            int y = SLOT_START_Y + (i / MAX_COLUMNS) * SLOT_SIZE;
//
//            addSlot(new SlotItemHandler(inventory, i, x, y));
//        }
//
//        // 出力スロット
//        for (int i = 0; i < outputCount; i++) {
//            int index = inputCount + i;
//
//            int x = SLOT_START_X + (i % MAX_COLUMNS) * SLOT_SIZE;
//            int y = SLOT_START_Y
//                    + ((inputCount + MAX_COLUMNS - 1) / MAX_COLUMNS
//                    + i / MAX_COLUMNS) * SLOT_SIZE;
//
//            addSlot(new SlotItemHandler(inventory, index, x, y) {
//                @Override
//                public boolean mayPlace(ItemStack stack) {
//                    return false;
//                }
//            });
//        }
    }

    /**
     * プレイヤーインベントリとホットバーを配置する。
     */
    private void addPlayerInventory(Inventory inventory) {
        // 通常インベントリ
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                addSlot(new Slot(
                        inventory,
                        column + row * 9 + 9,
                        PLAYER_INVENTORY_X + column * SLOT_SIZE,
                        playerInventoryY + row * SLOT_SIZE
                ));
            }
        }

        // ホットバー
        for (int column = 0; column < 9; column++) {
            addSlot(new Slot(
                    inventory,
                    column,
                    PLAYER_INVENTORY_X + column * SLOT_SIZE,
                    playerInventoryY + 58
            ));
        }
    }

    /**
     * コンテナの有効性を確認する。
     */
    @Override
    public boolean stillValid(Player player) {
        return crafterEntity.getLevel() != null
                && crafterEntity.getLevel().getBlockState(crafterEntity.getBlockPos())
                .is(MFBlocks.MECHANICAL_CRAFTER.get())
                && player.distanceToSqr(
                crafterEntity.getBlockPos().getX() + 0.5,
                crafterEntity.getBlockPos().getY() + 0.5,
                crafterEntity.getBlockPos().getZ() + 0.5
        ) <= 64.0;
    }

    /**
     * Shiftクリックによるアイテム移動を処理する。
     *
     * <p>
     * プレイヤーインベントリから機械の入力スロットへ移動する。
     * 機械の出力スロットからプレイヤーインベントリへも移動する。
     * モジュールスロットへの自動移動は禁止する。
     * </p>
     *
     * @param player 操作プレイヤー
     * @param index クリックされたスロットのインデックス
     * @return 移動前のItemStack。移動できない場合はEMPTY
     */
    @Override
    public ItemStack quickMoveStack(Player player, int index) {

        // スロット番号の範囲確認
        if (index < 0 || index >= slots.size()) {
            return ItemStack.EMPTY;
        }

        Slot slot = slots.get(index);

        if (!slot.hasItem()) {
            return ItemStack.EMPTY;
        }

        ItemStack sourceStack = slot.getItem();
        ItemStack originalStack = sourceStack.copy();

        // スロット構成
        int machineStart = 1;
        int playerInventoryStart = 1 + machineSlotRows * 0; // 下記で範囲を確定する

        // 実際の機械スロット数を計算
        int machineSlotCount = 0;

        for (int i = 1; i < slots.size(); i++) {
            if (slots.get(i).container != player.getInventory()) {
                machineSlotCount++;
            } else {
                break;
            }
        }

        playerInventoryStart = machineStart + machineSlotCount;

        int playerInventoryEnd = slots.size();

        // 機械スロットからプレイヤーへ
        if (index >= machineStart && index < playerInventoryStart) {

            if (!moveItemStackTo(
                    sourceStack,
                    playerInventoryStart,
                    playerInventoryEnd,
                    true
            )) {
                return ItemStack.EMPTY;
            }

        }
        // プレイヤーから機械の入力スロットへ
        else if (index >= playerInventoryStart && index < playerInventoryEnd) {

            if (machineSlotCount <= 0) {
                return ItemStack.EMPTY;
            }

            int inputSlotCount = 0;

            MachineModuleDefinition definition =
                    crafterEntity.getModuleDefinition().orElse(null);

            if (definition != null) {
                inputSlotCount = definition.inputSlotCount();
            }

            if (inputSlotCount <= 0) {
                return ItemStack.EMPTY;
            }

            if (!moveItemStackTo(
                    sourceStack,
                    machineStart,
                    machineStart + inputSlotCount,
                    false
            )) {
                return ItemStack.EMPTY;
            }

        } else {
            return ItemStack.EMPTY;
        }

        // 移動後の状態を更新
        if (sourceStack.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }

        if (sourceStack.getCount() == originalStack.getCount()) {
            return ItemStack.EMPTY;
        }

        slot.onTake(player, sourceStack);

        return originalStack;
    }

    /**
     * モジュール交換処理。
     */
    @Override
    public void clicked(
            int slotId,
            int button,
            ClickType clickType,
            Player player
    ) {
        if (slotId == MODULE_SLOT_INDEX
                && clickType == ClickType.PICKUP
                && button == 0
                && player instanceof ServerPlayer serverPlayer) {

            ItemStack carriedStack = getCarried();

            if (!carriedStack.isEmpty()) {
                boolean replaced =
                        crafterEntity.replaceModule(serverPlayer, carriedStack);

                if (replaced) {
                    serverPlayer.closeContainer();
                }
            }

            return;
        }

        super.clicked(slotId, button, clickType, player);
    }

    /**
     * 機械状態をクライアントへ同期するContainerDataを生成する。
     *
     * <p>
     *     サーバー側ではBlockEntityから値を取得し、
     *     クライアント側では同期パケットから受け取った値を保持する。
     * </p>
     */
    private ContainerData createContainerData() {

        // クライアント側で受信した同期値を保持する。
        int[] clientData = new int[3];
        return new ContainerData() {

            @Override
            public int get(int index) {
                if (index < 0 || index >= getCount())
                    return 0;

                // クライアント側は同期済みのローカル値を返す。
                if (crafterEntity.getLevel() != null
                        && crafterEntity.getLevel().isClientSide) {
                    return clientData[index];
                }

                // サーバー側はBlockEntityの最新値を返す。
                return switch (index) {
                    case 0 -> crafterEntity.getProcessingState().getId();
                    case 1 -> crafterEntity.getProgress();
                    case 2 -> crafterEntity.getMaxProgress();
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
                if (index < 0 || index >= getCount())
                    return;

                // クライアント側の同期値だけを更新する。
                // BlockEntityには書き戻さない。
                clientData[index] = value;
            }

            @Override
            public int getCount() {
                return 3;
            }
        };
    }

    /**
     * BlockEntityを取得する。
     */
    public MechanicalCrafterBlockEntity getBlockEntity() {
        return crafterEntity;
    }

    /**
     * 機械スロットの行数を取得する。
     */
    public int getMachineSlotRows() {
        return machineSlotRows;
    }

    /**
     * プレイヤーインベントリのY座標を取得する。
     */
    public int getPlayerInventoryY() {
        return playerInventoryY;
    }

    /**
     * 処理状態を取得する。
     *
     * @return 処理状態
     */
    public ProcessingState getProcessingState() {
        return ProcessingState.fromId(dataAccess.get(0));
    }

    /**
     * 現在の進行度を取得する。
     *
     * @return 現在の進行度
     */
    public int getProgress() {
        return dataAccess.get(1);
    }

    /**
     * 最大進行度を取得する。
     *
     * @return 最大進行度
     */
    public int getMaxProgress() {
        return dataAccess.get(2);
    }
}

package aaaminecraft.modern_fantasy.common.blocks.blockentities;

import aaaminecraft.modern_fantasy.common.logics.thermal.IThermalBurner;
import aaaminecraft.modern_fantasy.common.register.MFBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ThermalBurnerBlockEntity extends BlockEntity implements IThermalBurner {

    // ============ static定数フィールド ==============
    // チューニングはここの数字を弄ること。
    private static final int HEAT_PER_TICk = 20;
    private static final int MAX_HEAT = 400;
    // ==============================================
    // 以下からの数値は計算がおかしくなる・ゲーム中予期せぬ場所から支障が出るため絶対弄らないこと。

    private int burnTime = 0;
    private int totalBurnTime = 0;
    private int heatBuffer = 0;

    private final ItemStackHandler inventory = new ItemStackHandler(2) {

        @Override
        protected void onContentsChanged(int slot){
            setChanged();
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack){
            if (slot == 0) return ForgeHooks.getBurnTime(stack, RecipeType.SMELTING) > 0;
            // 容器返却スロットへの外部挿入は禁止
            return false;
        }
    };

    private final LazyOptional<IItemHandler> itemHandler = LazyOptional.of(() -> inventory);

    public ThermalBurnerBlockEntity(BlockPos pos, BlockState state) {
        super(MFBlockEntities.THERMAL_BURNER.get(), pos, state);
    }

    /**
     * サーバー側tick処理。
     * Block側からBlockEntityTickerを通して呼び出す。
     */
    public static void serverTick(Level world, BlockPos pos, BlockState state, ThermalBurnerBlockEntity entity){
        if (world.isClientSide) return;

        if (entity.burnTime <= 0) entity.startBurning();
        if (entity.burnTime > 0) {
            entity.burnTime--;
            entity.heatBuffer = Math.min(MAX_HEAT, entity.heatBuffer + HEAT_PER_TICk);
            entity.setChanged();
        }
    }

    private void startBurning() {
        ItemStack fuel = inventory.getStackInSlot(0);
        int fuelTime = ForgeHooks.getBurnTime(fuel, RecipeType.SMELTING);
        if (fuelTime <= 0) return;

        ItemStack remainder = fuel.getCraftingRemainingItem();

        // 容器を返却できない場合は燃料を消費しない
        if (!canStoreRemainder(remainder)) return;

        ItemStack remainingFuel = fuel.copy();
        remainingFuel.shrink(1);
        inventory.setStackInSlot(0, remainingFuel);

        if (!remainder.isEmpty()) storeRemainder(remainder);

        burnTime = fuelTime;
        totalBurnTime = fuelTime;

        setChanged();
    }

    /**
     * 燃料の容器を返却スロットへ格納する。
     */
    private void storeRemainder(ItemStack remainder) {
        ItemStack output = inventory.getStackInSlot(1);

        if (output.isEmpty()){
            inventory.setStackInSlot(1, remainder.copy());
            return;
        }

        ItemStack merged = output.copy();
        merged.grow(remainder.getCount());

        inventory.setStackInSlot(1, merged);
    }

    /**
     * 燃焼容器を返却できるか確認する。
     */
    private boolean canStoreRemainder(ItemStack remainder) {
        if (remainder.isEmpty()) return true;

        ItemStack output = inventory.getStackInSlot(1);
        if (output.isEmpty()) return remainder.getCount() <= remainder.getMaxStackSize();

        return ItemStack.isSameItemSameTags(output, remainder)
                && output.getCount() + remainder.getCount()
                <= output.getMaxStackSize();
    }

    /**
     * 現在供給可能な熱量を取得する。
     *
     * @return 供給可能な熱量
     */
    @Override
    public int getAvailableHeat() {
        return heatBuffer;
    }

    /**
     * 指定量の熱を出力する。
     *
     * @param amount 取得したい熱量
     * @return 実際に取得した熱量
     */
    @Override
    public int extractHeat(int amount) {
        if (amount <= 0) return 0;

        int extracted = Math.min(amount, heatBuffer);
        heatBuffer -= extracted;
        if (extracted > 0) setChanged();

        return extracted;
    }

    /**
     * 現在燃焼しているか確認する。
     */
    @Override
    public boolean isBurning() {
        return burnTime > 0;
    }

    public IItemHandler getInventory(){
        return inventory;
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == ForgeCapabilities.ITEM_HANDLER) return itemHandler.cast();
        return super.getCapability(cap, side);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        itemHandler.invalidate();
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putInt("BurnTime", burnTime);
        tag.putInt("TotalBurnTime", totalBurnTime);
        tag.putInt("HeatBuffer", heatBuffer);
        tag.put("Inventory", inventory.serializeNBT());
    }

    @Override
    public void load(@NotNull CompoundTag tag) {
        super.load(tag);

        burnTime = tag.getInt("BurnTime");
        totalBurnTime = tag.getInt("TotalBurnTime");
        heatBuffer = tag.getInt("HeatBuffer");

        inventory.deserializeNBT(tag.getCompound("Inventory"));
    }
}

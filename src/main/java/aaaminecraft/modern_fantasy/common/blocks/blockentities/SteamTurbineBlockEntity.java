package aaaminecraft.modern_fantasy.common.blocks.blockentities;

import aaaminecraft.modern_fantasy.common.logics.rotation.IRotationSource;
import aaaminecraft.modern_fantasy.common.register.MFBlockEntities;
import aaaminecraft.modern_fantasy.common.register.MFFluids;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.templates.FluidTank;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SteamTurbineBlockEntity extends BlockEntity implements IRotationSource {

    // =============== static定数フィールド======================
    // チューニングはここの数字を弄ること。
    private static final int MAX_STEAM = 8000;
    private static final int MAX_ROTATION = 10000;
    private static final int STEAM_CONSUMPTION = 10;
    private static final int ROTATION_PRODUCTION = 8;
    // =======================================================
    // 以下からの数値は計算がおかしくなる・ゲーム中予期せぬ場所から支障が出るため絶対弄らないこと。

    private int storedRotation = 0;
    private final FluidTank steamTank = new FluidTank(MAX_STEAM, fluid -> fluid.getFluid() == MFFluids.STEAM.getStill()) {
        @Override
        protected void onContentsChanged(){
            setChanged();
        }
    };
    private LazyOptional<IFluidHandler> capability = LazyOptional.of(SteamFluidHandler::new);

    public SteamTurbineBlockEntity(BlockPos pos, BlockState state) {
        super(MFBlockEntities.STEAM_TURBINE.get(), pos, state);
    }

    /**
     * 蒸気を消費して回転動力を生成する。
     *
     * @return 実際に成功した回転動力量
     */
    @Override
    public int generatorRotation() {
        // 蒸気が不足している場合は生成しない
        if (steamTank.getFluidAmount() < STEAM_CONSUMPTION) return 0;
        // 回転動力の空き容量が不足している場合は生成しない
        if (MAX_ROTATION - storedRotation < ROTATION_PRODUCTION) return 0;

        // 蒸気を消費
        FluidStack drained = steamTank.drain(STEAM_CONSUMPTION, IFluidHandler.FluidAction.EXECUTE);
        if (drained.getAmount() != STEAM_CONSUMPTION) return 0;

        // 回転動力生成
        storedRotation += ROTATION_PRODUCTION;
        setChanged();
        return ROTATION_PRODUCTION;
    }

    /**
     * 現在貯蔵されている回転動力を取得する。
     *
     * @return 貯蔵回転動力量
     */
    @Override
    public int getStoredRotation() {
        return storedRotation;
    }

    /**
     * 回転動力を取り出す
     *
     * @param amount 取り出しを要求する量
     * @return 実際に取り出した量
     */
    @Override
    public int extractRotation(int amount) {

        if (amount <= 0) return 0;

        int extracted = Math.min(amount, storedRotation);
        if (extracted <= 0) return 0;

        storedRotation -= extracted;
        setChanged();
        return extracted;
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        capability.invalidate();
    }

    @Override
    public void reviveCaps() {
        super.reviveCaps();
        capability = LazyOptional.of(SteamFluidHandler::new);
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {

        if (cap == ForgeCapabilities.FLUID_HANDLER) return capability.cast();
        return super.getCapability(cap, side);
    }

    @Override
    public void load(@NotNull CompoundTag tag) {
        super.load(tag);
        steamTank.readFromNBT(tag.getCompound("SteamTank"));
        storedRotation = Math.max(0, Math.min(tag.getInt("StoredRotation"), MAX_ROTATION));
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putInt("StoredRotation", storedRotation);
        tag.put("SteamTank", steamTank.writeToNBT(new CompoundTag()));
    }

    private class SteamFluidHandler implements IFluidHandler {

        @Override
        public int getTanks() {
            return 1;
        }

        @Override
        public @NotNull FluidStack getFluidInTank(int tank) {
            if (tank != 0) return FluidStack.EMPTY;
            return steamTank.getFluid();
        }

        @Override
        public int getTankCapacity(int tank) {
            if (tank != 0) return 0;
            return MAX_STEAM;
        }

        @Override
        public boolean isFluidValid(int tank, @NotNull FluidStack stack) {
            return tank == 0 && steamTank.isFluidValid(stack);
        }

        @Override
        public int fill(FluidStack resource, FluidAction action) {
            if (resource.isEmpty()) return 0;
            return steamTank.fill(resource, action);
        }

        @Override
        public @NotNull FluidStack drain(FluidStack resource, FluidAction action) {
            // 蒸気タービンからは蒸気を外部へ排出しない。
            return FluidStack.EMPTY;
        }

        @Override
        public @NotNull FluidStack drain(int maxDrain, FluidAction action) {
            // 蒸気タービンからは蒸気を外部へ排出しない。
            return FluidStack.EMPTY;
        }
    }
}

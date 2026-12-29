package aaaminecraft.modern_fantasy.common.blocks.blockentities;

import aaaminecraft.modern_fantasy.MainEntrance;
import aaaminecraft.modern_fantasy.common.logics.thermal.IThermalBoiler;
import aaaminecraft.modern_fantasy.common.menus.gui.data.IMFTankGuiProvider;
import aaaminecraft.modern_fantasy.common.menus.gui.data.tank.MFTankGroupGuiData;
import aaaminecraft.modern_fantasy.common.menus.gui.data.tank.MFTankGuiData;
import aaaminecraft.modern_fantasy.common.register.MFBlockEntities;
import aaaminecraft.modern_fantasy.common.register.MFFluids;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.templates.FluidTank;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;

public class ThermalBoilerBlockEntity extends BlockEntity implements IThermalBoiler, IMFTankGuiProvider {

    // ============= static定数フィールド==============
    // チューニングはここの数字を弄ること。
    private static final int MAX_WATER = 15000;
    private static final int MAX_STEAM = 30000;
    private static final int MAX_HEAT = 1000;

    private static final int WATER_PER_OPERATION = 1;
    private static final int HEAT_PER_OPERATION = 1;
    private static final int STEAM_PER_OPERATION = 2;
    // ==============================================
    // 以下からの数値は計算がおかしくなる・ゲーム中予期せぬ場所から支障が出るため絶対弄らないこと。

    private int storedHeat = 0;
    private LazyOptional<IFluidHandler> capability;
    private final FluidTank waterTank = new FluidTank(MAX_WATER, fluid -> fluid.getFluid() == Fluids.WATER);
    private final FluidTank steamTank = new FluidTank(MAX_STEAM, fluid -> fluid.getFluid() == MFFluids.STEAM.getStill());

    public ThermalBoilerBlockEntity(BlockPos pos, BlockState state) {
        super(MFBlockEntities.THERMAL_BOILER.get(), pos, state);
        capability = LazyOptional.of(BoilerFluidHandler::new);
    }

    /**
     * 熱量を受け取る
     *
     * @param amount 取得したい熱量
     * @return 実際に取得した熱量
     */
    @Override
    public int receiveHeat(int amount) {
        if (amount <= 0) return 0;

        int available = MAX_HEAT - storedHeat;
        int received = Math.min(amount, available);
        storedHeat += received;

        if (received > 0) setChanged();
        return received;
    }

    /**
     * 水と熱を消費して蒸気を生成する。
     *
     * @param requestedAmount 生成を要求する蒸気量(mB)
     * @return 実際に生成した蒸気量(mB)
     */
    @Override
    public int generatorSteam(int requestedAmount) {
        if (requestedAmount < STEAM_PER_OPERATION) return 0;

        // 各資源から生成可能な操作回数を計算する
        int waterOperations = waterTank.getFluidAmount() / WATER_PER_OPERATION;
        int heatOperations = storedHeat / HEAT_PER_OPERATION;
        int steamSpace = (MAX_STEAM - steamTank.getFluidAmount()) / STEAM_PER_OPERATION;
        int requestedOperations = requestedAmount / STEAM_PER_OPERATION;
        int operations = Math.min(requestedOperations,Math.min(waterOperations ,Math.min(heatOperations, steamSpace)));
        if (operations <= 0) return 0;

        // 消費・生産量の計算
        int waterConsumer = operations * WATER_PER_OPERATION;
        int heatConsumer = operations * HEAT_PER_OPERATION;
        int steamProduced = operations * STEAM_PER_OPERATION;

        waterTank.drain(waterConsumer, IFluidHandler.FluidAction.EXECUTE); // 水を消費
        storedHeat -= heatConsumer; // 熱を消費
        steamTank.fill(new FluidStack(MFFluids.STEAM.getStill(), steamProduced), IFluidHandler.FluidAction.EXECUTE); // 蒸気を生成

        setChanged();
        return steamProduced;
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == ForgeCapabilities.FLUID_HANDLER) return capability.cast();
        return super.getCapability(cap, side);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        capability.invalidate();
    }

    @Override
    public void reviveCaps() {
        super.reviveCaps();
        capability = LazyOptional.of(BoilerFluidHandler::new);
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putInt("StoredHeat", storedHeat);
        tag.put("WaterTank", waterTank.writeToNBT(new CompoundTag()));
        tag.put("SteamTank", steamTank.writeToNBT(new CompoundTag()));
    }

    @Override
    public void load(@NotNull CompoundTag tag) {
        super.load(tag);

        storedHeat = Math.max(0, Math.min(tag.getInt("StoredHeat"), MAX_HEAT));

        waterTank.readFromNBT(tag.getCompound("WaterTank"));
        steamTank.readFromNBT(tag.getCompound("SteamTank"));
    }

    /**
     * Gets all Tank information provided by this BlockEntity.
     * <br> このBlockEntityが提供するすべてのタンク情報を取得する。
     *
     * @return Tank group GUI data
     * <br> タンクのGUIデータ
     */
    @Override
    public MFTankGroupGuiData getTankGuiData() {

        ResourceLocation waterFluidId = Objects.requireNonNull(
                ForgeRegistries.FLUIDS.getKey(Fluids.WATER),
                "[MF-THERMALBOILER-GUI-001] Water fluid registry ID cannot be null. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on."
        );

        ResourceLocation steamFluidId = Objects.requireNonNull(
                ForgeRegistries.FLUIDS.getKey(MFFluids.STEAM.getStill()),
                "[MF-THERMALBOILER-GUI-002] Steam fluid registry ID cannot be null. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on."
        );

        MFTankGuiData waterData = new MFTankGuiData(new ResourceLocation(MainEntrance.MODID, "water"), waterFluidId, waterTank.getFluidAmount(), MAX_WATER, true, false);
        MFTankGuiData steamData = new MFTankGuiData(new ResourceLocation(MainEntrance.MODID, "steam"), steamFluidId, steamTank.getFluidAmount(), MAX_STEAM, false, true);
        return new MFTankGroupGuiData(List.of(waterData, steamData));
    }

    private class BoilerFluidHandler implements IFluidHandler {

        private static final int WATER_TANK = 0;
        private static final int STEAM_TANK = 1;

        @Override
        public int getTanks() {
            return 2;
        }

        @Override
        public @NotNull FluidStack getFluidInTank(int tank) {
            return switch (tank) {
                case WATER_TANK -> waterTank.getFluid().copy();
                case STEAM_TANK -> steamTank.getFluid().copy();
                default -> FluidStack.EMPTY;
            };
        }

        @Override
        public int getTankCapacity(int tank) {
            return switch (tank) {
                case WATER_TANK -> MAX_WATER;
                case STEAM_TANK -> MAX_STEAM;
                default -> 0;
            };
        }

        @Override
        public boolean isFluidValid(int tank, @NotNull FluidStack stack) {
            return switch (tank){
                case WATER_TANK -> waterTank.isFluidValid(stack);
                case STEAM_TANK -> steamTank.isFluidValid(stack);
                default -> false;
            };
        }

        @Override
        public int fill(FluidStack resource, FluidAction action) {
            if (resource.isEmpty()) return 0;

            int filled = waterTank.fill(resource, action);
            if (filled > 0 && action.execute()) setChanged();
            return filled;
        }

        @Override
        public @NotNull FluidStack drain(FluidStack resource, FluidAction action) {
            if (resource.isEmpty() || !steamTank.isFluidValid(resource)) return FluidStack.EMPTY;

            FluidStack drained = steamTank.drain(resource, action);
            if (!drained.isEmpty() && action.execute()) setChanged();
            return drained;
        }

        @Override
        public @NotNull FluidStack drain(int maxDrain, FluidAction action) {
            if (maxDrain <= 0) return FluidStack.EMPTY;

            FluidStack drained = steamTank.drain(maxDrain, action);
            if (!drained.isEmpty() && action.execute()) setChanged();
            return drained;
        }
    }
}

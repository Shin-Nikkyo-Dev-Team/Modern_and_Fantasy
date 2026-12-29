package aaaminecraft.modern_fantasy.common.blocks.blockentities;

import aaaminecraft.modern_fantasy.common.menus.gui.data.energy.MFEnergyStorageGuiData;
import aaaminecraft.modern_fantasy.common.menus.gui.data.IMFEnergyStorageGuiProvider;
import aaaminecraft.modern_fantasy.common.logics.energy.storage.MFEnergyStorage;
import aaaminecraft.modern_fantasy.common.logics.energy.storage.MFEnergyStorageConfig;
import aaaminecraft.modern_fantasy.common.register.MFBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.energy.IEnergyStorage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class EnergyExtractBlockEntity extends BlockEntity implements IMFEnergyStorageGuiProvider {

    private static final String TAG_ENERGY = "Energy";
    private final MFEnergyStorage storage;
    private LazyOptional<IEnergyStorage> energyCapability = LazyOptional.empty();

    public EnergyExtractBlockEntity(BlockPos pos, BlockState state) {
        super(MFBlockEntities.ENERGY_EXTRACT_BLOCK.get(), pos, state);
        this.storage = new MFEnergyStorage(new MFEnergyStorageConfig(10000, 10000, 1000, true, true));
    }

    /**
     * Called when this is first added to the world (by {@link LevelChunk#addAndRegisterBlockEntity(BlockEntity)})
     * or right before the first tick when the chunk is generated or loaded from disk.
     * Override instead of adding {@code if (firstTick)} stuff in update.
     * <br>
     * * 本オブジェクトがワールドに初めて追加される際（{@link LevelChunk#addAndRegisterBlockEntity(BlockEntity)}経由）、
     * * あるいはチャンクが生成またはディスクから読み込まれた後の、最初のティックの直前に呼び出される。
     * * 更新処理（update）内で {@code if (firstTick)} のような条件分岐を追加するのではなく、このメソッドをオーバーライドすること。
     */
    @Override
    public void onLoad() {
        super.onLoad();

        energyCapability = LazyOptional.of(
                () -> new IEnergyStorage() {
                    @Override
                    public int receiveEnergy(int maxReceive, boolean simulate) {
                        return 0;
                    }

                    @Override
                    public int extractEnergy(int maxExtract, boolean simulate) {

                        int extracted = storage.extractEnergy(maxExtract, simulate);
                        if (!simulate && extracted > 0) setChanged();
                        return extracted;
                    }

                    @Override
                    public int getEnergyStored() {
                        return storage.getEnergyStored();
                    }

                    @Override
                    public int getMaxEnergyStored() {
                        return storage.getMaxEnergyStored();
                    }

                    @Override
                    public boolean canExtract() {
                        return storage.canExtract();
                    }

                    @Override
                    public boolean canReceive() {
                        return false;
                    }
                }
        );
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        energyCapability.invalidate();
    }

    @Override
    public void reviveCaps() {
        super.reviveCaps();
        energyCapability = LazyOptional.empty();
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {

        if (cap == ForgeCapabilities.ENERGY) return energyCapability.cast();
        return super.getCapability(cap, side);
    }

    /**
     * 発電機などからFEを受け取る
     */
    public int receiveEnergy(int amount, boolean simulate){

        int received = storage.receiveEnergy(amount, simulate);
        if (!simulate && received > 0) setChanged();

        return received;
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);

        tag.putInt(TAG_ENERGY, storage.getEnergyStored());
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);

        if (tag.contains(TAG_ENERGY, CompoundTag.TAG_INT)) storage.setEnergyStored(tag.getInt(TAG_ENERGY));
    }

    /**
     * Gets the current energy storage GUI data.
     * <br>
     * 現在のEnergyStorageのGUIDataを取得する。
     *
     * @return Energy storage GUI Data
     * <br> EnergyStorageのGuiData
     */
    @Override
    public MFEnergyStorageGuiData getEnergyStorageGuiData() {
        return new MFEnergyStorageGuiData(
                storage.getEnergyStored(),
                storage.getMaxEnergyStored(),
                storage.getMaxReceive(),
                storage.getMaxExtract(),
                storage.canReceive(),
                storage.canExtract()
        );
    }
}

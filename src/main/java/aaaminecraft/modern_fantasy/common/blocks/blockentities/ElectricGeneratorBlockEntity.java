package aaaminecraft.modern_fantasy.common.blocks.blockentities;

import aaaminecraft.modern_fantasy.MainEntrance;
import aaaminecraft.modern_fantasy.common.blocks.ElectricGeneratorBlock;
import aaaminecraft.modern_fantasy.common.blocks.multiblocks.powerplant.IPowerPlantLogic;
import aaaminecraft.modern_fantasy.common.blocks.parent.MFMasterMultiBlockEntity;
import aaaminecraft.modern_fantasy.common.logics.animations.IRotationVisual;
import aaaminecraft.modern_fantasy.common.logics.energy.EnergyPort;
import aaaminecraft.modern_fantasy.common.logics.energy.powerplant.PowerPlantConfig;
import aaaminecraft.modern_fantasy.common.logics.rotation.IRotationSource;
import aaaminecraft.modern_fantasy.common.register.MFBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class ElectricGeneratorBlockEntity extends MFMasterMultiBlockEntity implements IRotationVisual {

    private float visualRotationSpeed = 0.0F;
    private final List<BlockPos> rotationSourcePos = new ArrayList<>();
    private boolean initialized = false;
    private @Nullable IPowerPlantLogic powerPlantLogic;
    private @Nullable PowerPlantConfig powerPlantConfig;
    private @Nullable ResourceLocation initializedStructureId;
    private final EnergyPort port = new EnergyPort();

    public ElectricGeneratorBlockEntity(BlockPos pos, BlockState state) {
        super(MFBlockEntities.ELECTRIC_GENERATOR.get(), pos, state, MainEntrance.getInstance().getMultiBlockResourceManager());
    }

    public static void serverTick(Level world, BlockPos pos, BlockState state, ElectricGeneratorBlockEntity be){
        if (!(world instanceof ServerLevel serverWorld)) return;
        be.tickServer(serverWorld);
    }

    private void tickServer(ServerLevel world){

        // マルチブロックが稼働可能でなければ停止
        if (!canOperate()) {
            setVisualRotationSpeed(0.0F);

            if (initialized || powerPlantLogic != null || powerPlantConfig != null || initializedStructureId != null){
                rotationSourcePos.clear();
                initialized = false;
                clearPowerPlant();
            }
            return;
        }

        ResourceLocation structureId = getMultiBlockId();
        if (structureId == null){
            setVisualRotationSpeed(0.0F);
            initialized = false;
            clearPowerPlant();
            return;
        }

        // 構造が変わった場合は再初期化
        if (!structureId.equals(initializedStructureId)) {
            rotationSourcePos.clear();
            clearPowerPlant();
            initialized = false;
        }

        // 回転動力源の検索
        if (!initialized) {
            findRotationSources();
            if (!initialized) return;
        }

        // 発電LogicとConfigの初期化
        if (powerPlantLogic == null || powerPlantConfig == null){
            if (!initializePowerPlantLogic()) return;
        }

        // 発電処理
        assert powerPlantLogic != null;
        powerPlantLogic.tick(this, world);
    }

    private boolean initializePowerPlantLogic() {

        ResourceLocation structureId = getMultiBlockId();

        if (structureId == null){
            clearPowerPlant();
            return false;
        }

        IPowerPlantLogic logic = MainEntrance.getInstance().getPowerPlantLogicRegistry().get(structureId);
        PowerPlantConfig config = MainEntrance.getInstance().getPowerPlantConfigs().get(structureId);

        if (logic == null || config == null) {
            clearPowerPlant();
            return false;
        }

        powerPlantLogic = logic;
        powerPlantConfig = config;
        initializedStructureId = structureId;

        return true;
    }
    private void findRotationSources() {
        rotationSourcePos.clear();
        initialized = false;

        if (!canOperate()) return;
        if (!(level instanceof ServerLevel world)) return;

        for (BlockPos pos : getBlockMembers()){
            BlockEntity be = world.getBlockEntity(pos);

            if (be instanceof IRotationSource) rotationSourcePos.add(pos.immutable());
        }

        initialized = true;
    }

    private void clearPowerPlant(){
        powerPlantConfig = null;
        powerPlantLogic = null;
        initializedStructureId = null;
    }

    public void setVisualRotationSpeed(float speed){
        float newSpeed = Math.max(0.0F, speed);

        // 値が変わらなければ同期しない
        if (Math.abs(this.visualRotationSpeed - newSpeed) < 0.001F) return;
        visualRotationSpeed = newSpeed;

        // サーバーからクライアントへ同期
        if (level != null && !level.isClientSide) level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
    }

    @Nullable
    public PowerPlantConfig getPowerPlantConfig() {
        return powerPlantConfig;
    }

    public List<IRotationSource> getRotationSources() {
        List<IRotationSource> sources = new ArrayList<>();

        if (level == null) return sources;
        for (BlockPos pos : rotationSourcePos){
            BlockEntity be = level.getBlockEntity(pos);

            if (be instanceof IRotationSource source){
                sources.add(source);
            }
        }

        return sources;
    }

    @Override
    public void disassemble(){
        super.disassemble();

        setVisualRotationSpeed(0.0F);
        rotationSourcePos.clear();
        initialized = false;
        clearPowerPlant();
    }

    @Override
    public Direction getDirection() {
        return getBlockState().getValue(ElectricGeneratorBlock.FACING);
    }

    public EnergyPort getEnergyPort() {
        return port;
    }

    /**
     * 1tickあたりの回転角度。
     * 単位はDegree/tick。
     */
    @Override
    public float getVisualRotationSpeed() {
        return visualRotationSpeed;
    }

    /**
     * 回転軸の方向
     */
    @Override
    public Direction.Axis getVisualRotationAxis() {
        return Direction.Axis.Z;
    }

    /**
     * クライアント同期用データを取得する。
     */
    @Override
    public CompoundTag getUpdateTag() {

        CompoundTag tag = new CompoundTag();
        tag.putFloat("VisualRotationSpeed", visualRotationSpeed);
        return tag;
    }

    /**
     * クライアント側で同期データを受け取る。
     */
    @Override
    public void handleUpdateTag(CompoundTag tag) {
        super.handleUpdateTag(tag);

        visualRotationSpeed = tag.getFloat("VisualRotationSpeed");
    }

    /**
     * BlockEntity更新パケットを生成する。
     */
    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    /**
     * BlockEntity更新パケットを受信する。
     */
    @Override
    public void onDataPacket(Connection connection, ClientboundBlockEntityDataPacket packet) {

        super.onDataPacket(connection, packet);
        handleUpdateTag(packet.getTag());
    }
}

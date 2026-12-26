package aaaminecraft.modern_fantasy.common.blocks.blockentities;

import aaaminecraft.modern_fantasy.MainEntrance;
import aaaminecraft.modern_fantasy.common.blocks.ElectricGeneratorBlock;
import aaaminecraft.modern_fantasy.common.blocks.multiblocks.powerplant.IPowerPlantLogic;
import aaaminecraft.modern_fantasy.common.blocks.parent.MFMasterMultiBlockEntity;
import aaaminecraft.modern_fantasy.common.logics.rotation.IRotationSource;
import aaaminecraft.modern_fantasy.common.register.MFBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class ElectricGeneratorBlockEntity extends MFMasterMultiBlockEntity {

    private final List<BlockPos> rotationSourcePos = new ArrayList<>();
    private boolean initialized = false;
    private @Nullable IPowerPlantLogic powerPlantLogic;
    private @Nullable ResourceLocation initializedStructureId;

    public ElectricGeneratorBlockEntity(BlockPos pos, BlockState state) {
        super(MFBlockEntities.ELECTRIC_GENERATOR.get(), pos, state, MainEntrance.getInstance().getMultiBlockResourceManager());
    }

    public static void serverTick(Level world, BlockPos pos, BlockState state, ElectricGeneratorBlockEntity be){
        if (!(world instanceof ServerLevel serverWorld)) return;

    }

    private void tickServer(ServerLevel world){

        // マルチブロックが稼働可能でなければ停止
        if (!canOperate()) {
            if (initialized){
                rotationSourcePos.clear();
                initialized = false;
            }
            return;
        }

        // 構成部品が未検索なら検索
        if (!initialized) {
            findRotationSources();
        }

        // TODO: ここで施設固有Logicを実行する。
    }

    private void initializePowerPlantLogic() {
        ResourceLocation structureId = getMultiBlockId();

        if (structureId == null){
            powerPlantLogic = null;
            initializedStructureId = null;
            return;
        }

        powerPlantLogic = MainEntrance.getInstance().getPowerPlantLogicRegistry().get(structureId);
        initializedStructureId = structureId;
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

    private List<IRotationSource> getRotationSources() {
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

        rotationSourcePos.clear();
        initialized = false;
    }

    @Override
    public Direction getDirection() {
        return getBlockState().getValue(ElectricGeneratorBlock.FACING);
    }
}

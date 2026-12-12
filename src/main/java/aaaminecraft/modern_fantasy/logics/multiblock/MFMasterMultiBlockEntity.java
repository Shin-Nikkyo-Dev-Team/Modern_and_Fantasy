package aaaminecraft.modern_fantasy.logics.multiblock;

import aaaminecraft.modern_fantasy.logics.multiblock.MultiBlockHandler.IMFMultiBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author Yuyuto - 10.12.2026
 * <br>
 * このクラスはマルチブロックが共通で持つ処理を抽象化したクラス。
 */
public abstract class MFMasterMultiBlockEntity extends BlockEntity implements IMFMultiBlock {

    private boolean assembled = false;
    private final MultiBlockResourceManager manager;
    private List<BlockPos> blockMember = new ArrayList<>();

    public MFMasterMultiBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, MultiBlockResourceManager manager) {
        super(type, pos, state);
        this.manager = manager;
    }

    @Override
    public abstract ResourceLocation getMultiBlockId();

    /**
     * マルチブロックを構築するときの処理。
     *
     * @param world    Minecraftのディメンション。
     * @param dir      向き
     * @return 正常に作られたならtrue
     */
    @Override
    public boolean assembleMultiBlock(ServerLevel world, Direction dir) {
        ResourceLocation structureID = getMultiBlockId();
        MultiBlockStructure structure = manager.getStructureMap(structureID);

        BlockPos rotatedLocalPos = MultiBlockMatcher.rotateLocalPos(structure.masterLocalPos(), dir);
        BlockPos startWorldPos = worldPosition.subtract(rotatedLocalPos);
        boolean matched = MultiBlockMatcher.checkStructure(world, structure, startWorldPos, dir);

        if (matched){
            blockMember = MultiBlockMatcher.getBlocks(world, structure, startWorldPos, dir);
            assembled = true;
            return true;
        }

        return false;
    }

    /**
     * マルチブロック構造の解体と機能の停止。
     * ここでは構成したブロックを一斉に壊す。
     *
     * @return 正常に消された場合はtrue
     */
    @Override
    public boolean disassemble() {
        for (BlockPos pos : blockMember){

            BlockState state = Objects.requireNonNull(level).getBlockState(pos);
            Block block = state.getBlock();
            block.destroy(level, pos, state);
        }
        assembled = false;
        return true;
    }

    public boolean canOperate() {
        return assembled && !isRemoved();
    }

    // ======== Getter field ========
    @Override
    public boolean isAssembled() {
        return assembled;
    }
    // ===============================
}

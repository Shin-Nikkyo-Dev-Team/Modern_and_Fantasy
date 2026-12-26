package aaaminecraft.modern_fantasy.common.blocks.parent;

import aaaminecraft.modern_fantasy.common.logics.multiblock.MultiBlockHandler;
import aaaminecraft.modern_fantasy.common.logics.multiblock.MultiBlockHandler.IMFMultiBlock;
import aaaminecraft.modern_fantasy.common.logics.multiblock.MultiBlockMatcher;
import aaaminecraft.modern_fantasy.common.logics.multiblock.MultiBlockResourceManager;
import aaaminecraft.modern_fantasy.common.logics.multiblock.MultiBlockStructure;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Yuyuto - 10.12.2026
 * <br>
 * このクラスはマルチブロックが共通で持つ処理を抽象化したクラス。
 */
public abstract class MFMasterMultiBlockEntity extends BlockEntity implements IMFMultiBlock {

    private boolean assembled = false;
    private boolean validated = false;
    private final MultiBlockResourceManager manager;
    private List<BlockPos> blockMember = new ArrayList<>();

    public MFMasterMultiBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, MultiBlockResourceManager manager) {
        super(type, pos, state);
        this.manager = manager;
    }

    @Override
    public abstract ResourceLocation getMultiBlockId();
    public abstract Direction getDirection();

    /**
     * マルチブロックを構築するときの処理。
     *
     * @param world Minecraftのディメンション。
     * @return 正常に作られたならtrue
     */
    @Override
    public boolean assembleMultiBlock(ServerLevel world) {
        assembled = false;
        validated = false;

        MultiBlockHandler.unregisterMember(world, worldPosition, blockMember);
        blockMember.clear();

        ResourceLocation structureID = getMultiBlockId();
        MultiBlockStructure structure = manager.getStructureMap(structureID);
        if (structure == null){
            setChanged();
            return false;
        }

        BlockPos rotatedLocalPos = MultiBlockMatcher.rotateLocalPos(structure.masterLocalPos(), getDirection());
        BlockPos startWorldPos = worldPosition.subtract(rotatedLocalPos);
        boolean matched = MultiBlockMatcher.checkStructure(world, structure, startWorldPos, getDirection());

        if (!matched) {
            setChanged();
            return false;
        }
        blockMember = MultiBlockMatcher.getBlocks(world, structure, startWorldPos, getDirection());
        if (!MultiBlockHandler.registerMember(world, worldPosition, blockMember)){
            blockMember.clear();
            assembled = false;
            validated = false;
            setChanged();
            return false;
        }
        
        assembled = true;
        validated = true;
        setChanged();
        return true;

    }

    /**
     * マルチブロック構造の解体と機能の停止。
     */
    @Override
    public void disassemble() {
        if (!assembled) return;

        if (level instanceof ServerLevel serverWorld) {
            MultiBlockHandler.unregisterMember(serverWorld, worldPosition, blockMember);
        }
        assembled = false;
        validated = false;
        blockMember.clear();
        setChanged();
    }

    @Override
    public void onLoad() {
        super.onLoad();

        if (!(level instanceof ServerLevel world)) return;
        if (!assembled) return;

        if (!MultiBlockHandler.registerMember(world, worldPosition, blockMember)){
            disassemble();
            return;
        }

        MultiBlockHandler.queueMasterForValidation(world, worldPosition);
    }

    public void reloadAsMultiBlocks(ServerLevel world){
        validated = false;
        ResourceLocation structureID = getMultiBlockId();
        MultiBlockStructure structure = manager.getStructureMap(structureID);
        if (structure == null){
            disassemble();
            return;
        }

        if (blockMember.isEmpty()) {
            disassemble();
            return;
        }

        for (BlockPos pos : blockMember){
            if (!world.hasChunkAt(pos)) return;
        }

        boolean match = MultiBlockMatcher.checkStructure(world, structure, worldPosition.subtract(MultiBlockMatcher.rotateLocalPos(structure.masterLocalPos(), getDirection())), getDirection());
        if (match) {
            validated = true;
            setChanged();
        } else {
            disassemble();
        }
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag tag) {
        super.saveAdditional(tag);
        ListTag memberTag = new ListTag();
        for (BlockPos pos : blockMember){
            CompoundTag posTag = NbtUtils.writeBlockPos(pos);
            memberTag.add(posTag);
        }
        tag.putBoolean("assembled", assembled);
        tag.put("members", memberTag);
    }

    @Override
    public void load(@NotNull CompoundTag tag) {
        super.load(tag);
        validated = false;
        blockMember.clear();

        assembled = tag.getBoolean("assembled");
        ListTag memberTag = tag.getList("members", Tag.TAG_COMPOUND);

        for (int i = 0; i < memberTag.size(); i++){
            blockMember.add(NbtUtils.readBlockPos(memberTag.getCompound(i)));
        }
    }

    public boolean canOperate() {
        return assembled && validated && !isRemoved();
    }
}

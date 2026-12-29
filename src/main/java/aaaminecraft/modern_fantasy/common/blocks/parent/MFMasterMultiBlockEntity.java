/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.blocks.parent;

import aaaminecraft.modern_fantasy.common.logics.multiblock.MultiBlockHandler;
import aaaminecraft.modern_fantasy.common.logics.multiblock.MultiBlockHandler.IMFMultiBlock;
import aaaminecraft.modern_fantasy.common.logics.multiblock.MultiBlockMatcher;
import aaaminecraft.modern_fantasy.common.logics.multiblock.MultiBlockResourceManager;
import aaaminecraft.modern_fantasy.common.logics.multiblock.MultiBlockStructure;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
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
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public abstract class MFMasterMultiBlockEntity extends BlockEntity implements IMFMultiBlock {

    private boolean assembled = false;
    private boolean validated = false;
    private final MultiBlockResourceManager manager;
    private List<BlockPos> blockMember = new ArrayList<>();
    @Nullable
    private ResourceLocation activeStructureID;

    public MFMasterMultiBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, MultiBlockResourceManager manager) {
        super(type, pos, state);
        this.manager = manager;
    }

    @Override
    public @Nullable ResourceLocation getMultiBlockId() {
        return activeStructureID;
    }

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
        activeStructureID = null;

        MultiBlockHandler.unregisterMember(world, worldPosition, blockMember);
        blockMember.clear();

        // 自分自身のBlockIDを取得
        @SuppressWarnings("deprecation") String masterBlockID = BuiltInRegistries.BLOCK
                .getKey(getBlockState().getBlock())
                .toString();

        // このMasterBlockを使用する構造を全て取得
        List<MultiBlockStructure> candidates = manager.getStructuresForMaster(masterBlockID);
        MultiBlockStructure matchedStructure = null;
        BlockPos matchedStartPos = null;

        // 構造候補を順番に照合
        for (MultiBlockStructure candidate : candidates){

            BlockPos rotatedLocalPos = MultiBlockMatcher.rotateLocalPos(candidate.masterLocalPos(), getDirection());
            BlockPos startWorldPos = worldPosition.subtract(rotatedLocalPos);

            if (MultiBlockMatcher.checkStructure(world, candidate, startWorldPos, getDirection())) {
                // 複数の構造が一致した場合は曖昧->失敗扱い
                if (matchedStructure != null){
                    setChanged();
                    return false;
                }

                matchedStructure = candidate;
                matchedStartPos = startWorldPos;
            }
        }

        // 一致する構造がなかった
        if (matchedStructure == null){
            setChanged();
            return false;
        }

        // 一致した構造を確定指せる
        activeStructureID = matchedStructure.id();
        blockMember = MultiBlockMatcher.getBlocks(world, matchedStructure, matchedStartPos, getDirection());

        // 構造メンバー登録
        if (!MultiBlockHandler.registerMember(world, worldPosition, blockMember)){
            blockMember.clear();
            activeStructureID = null;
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
        activeStructureID = null;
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
        if (activeStructureID == null || blockMember.isEmpty()){
            disassemble();
            return;
        }

        MultiBlockStructure structure = manager.getStructureMap(activeStructureID);
        if (structure == null){
            disassemble();
            return;
        }

        for (BlockPos pos : blockMember) {
            //noinspection deprecation
            if (!world.hasChunkAt(pos)) return;
        }

        BlockPos rotatedLocalPos = MultiBlockMatcher.rotateLocalPos(structure.masterLocalPos(), getDirection());
        BlockPos startWorldPos = worldPosition.subtract(rotatedLocalPos);
        boolean match = MultiBlockMatcher.checkStructure(world, structure, startWorldPos, getDirection());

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
        tag.putString("ActiveStructureID", activeStructureID == null ? "" : activeStructureID.toString());
        tag.put("members", memberTag);
    }

    @Override
    public void load(@NotNull CompoundTag tag) {
        super.load(tag);
        validated = false;
        blockMember.clear();

        assembled = tag.getBoolean("assembled");

        String structureID = tag.getString("ActiveStructureID");
        if (structureID.isEmpty()) {
            activeStructureID = null;
        } else {
            activeStructureID = ResourceLocation.tryParse(structureID);
        }
        ListTag memberTag = tag.getList("members", Tag.TAG_COMPOUND);

        for (int i = 0; i < memberTag.size(); i++){
            blockMember.add(NbtUtils.readBlockPos(memberTag.getCompound(i)));
        }
        if (activeStructureID == null){
            assembled = false;
            blockMember.clear();
        }
    }

    @SuppressWarnings("BooleanMethodIsAlwaysInverted")
    public boolean canOperate() {
        return assembled && validated && !isRemoved();
    }

    public List<BlockPos> getBlockMembers() {
        return List.copyOf(blockMember);
    }
}

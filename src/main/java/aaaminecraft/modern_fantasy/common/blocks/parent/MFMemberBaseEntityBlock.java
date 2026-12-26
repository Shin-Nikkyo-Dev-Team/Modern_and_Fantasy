package aaaminecraft.modern_fantasy.common.blocks.parent;

import aaaminecraft.modern_fantasy.common.logics.multiblock.MultiBlockHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.state.BlockState;

public abstract class MFMemberBaseEntityBlock extends BaseEntityBlock {

    protected MFMemberBaseEntityBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void onRemove(BlockState state, Level world, BlockPos pos, BlockState newState, boolean b) {
        if (!state.is(newState.getBlock()) && world instanceof ServerLevel serverWorld){
            MultiBlockHandler.onMemberRemoved(serverWorld, pos);
        }
        super.onRemove(state, world, pos, newState, b);
    }
}

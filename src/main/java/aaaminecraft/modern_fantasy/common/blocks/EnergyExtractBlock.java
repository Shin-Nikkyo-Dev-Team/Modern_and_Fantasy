package aaaminecraft.modern_fantasy.common.blocks;

import aaaminecraft.modern_fantasy.common.blocks.blockentities.EnergyExtractBlockEntity;
import aaaminecraft.modern_fantasy.common.blocks.parent.MFMemberBaseEntityBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class EnergyExtractBlock extends MFMemberBaseEntityBlock {

    public EnergyExtractBlock(Properties properties) {
        super(properties);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new EnergyExtractBlockEntity(pos, state);
    }
}

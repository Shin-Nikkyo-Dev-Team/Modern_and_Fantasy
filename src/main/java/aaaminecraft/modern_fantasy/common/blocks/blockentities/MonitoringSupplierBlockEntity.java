package aaaminecraft.modern_fantasy.common.blocks.blockentities;

import aaaminecraft.modern_fantasy.common.blocks.parent.MFMasterMultiBlockEntity;
import aaaminecraft.modern_fantasy.common.logics.multiblock.MultiBlockHandler;
import aaaminecraft.modern_fantasy.common.register.MFBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class MonitoringSupplierBlockEntity extends BlockEntity {

    public MonitoringSupplierBlockEntity(BlockPos pos, BlockState state) {
        super(MFBlockEntities.MONITORING_SUPPLIER.get(), pos, state);
    }

    @Nullable
    public MFMasterMultiBlockEntity getMaster() {
        if (!(level instanceof ServerLevel serverLevel)) return null;
        return MultiBlockHandler.getMaster(serverLevel, worldPosition);
    }
}

package aaaminecraft.modern_fantasy.block.blockentity

import net.minecraft.core.BlockPos
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState

class PrimitiveFurnaceBlockEntity(
    pos: BlockPos,
    state: BlockState
) : BlockEntity(
    MFBlockEntities.PRIMITIVE_FURNACE.get(),
    pos,
    state
)
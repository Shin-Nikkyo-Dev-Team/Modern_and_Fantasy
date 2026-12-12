package aaaminecraft.modern_fantasy.block.customs

import aaaminecraft.modern_fantasy.block.blockentity.PrimitiveFurnaceBlockEntity
import net.minecraft.core.BlockPos
import net.minecraft.world.level.block.BaseEntityBlock
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState

class PrimitiveFurnaceBlock(
    properties: Properties
) : BaseEntityBlock(properties){
    override fun newBlockEntity(pos: BlockPos, state: BlockState): BlockEntity {
        return PrimitiveFurnaceBlockEntity(pos, state)
    }

}

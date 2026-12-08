package aaaminecraft.modern_fantasy.block.customs

import aaaminecraft.modern_fantasy.block.blockentity.MFBlockEntities
import aaaminecraft.modern_fantasy.block.blockentity.MotorBlockEntity
import net.minecraft.core.BlockPos
import net.minecraft.world.level.block.BaseEntityBlock
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState

class MotorBlock(
    properties: Properties
) : BaseEntityBlock(properties) {
    override fun newBlockEntity(pos: BlockPos, state: BlockState): BlockEntity? {
        val dummy = MotorBlockEntity(MFBlockEntities.MOTOR.get(),pos,state)
        return dummy
    }
}
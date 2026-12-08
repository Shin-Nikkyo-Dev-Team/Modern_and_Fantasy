/**
 * @since 26.12
 * @author Rei
 */
package aaaminecraft.modern_fantasy.block.blockentity

import aaaminecraft.modern_fantasy.logics.energy.electronic.ElectricalEnergyDefinition
import net.minecraft.core.BlockPos
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.world.level.block.state.BlockState

class MotorBlockEntity(
    type: BlockEntityType<*>,
    pos: BlockPos,
    state: BlockState
) : MachineBlockEntity(
    type,
    pos,
    state,
    ElectricalEnergyDefinition(),
    10000.0
)
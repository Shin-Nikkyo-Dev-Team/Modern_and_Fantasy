package aaaminecraft.modern_fantasy.block.blockentity

import aaaminecraft.modern_fantasy.logics.energy.electronic.ElectricalEnergyDefinition
import net.minecraft.core.BlockPos
import net.minecraft.world.level.block.state.BlockState

/**
 * # MotorBlockEntityクラス
 *
 * 聞いた話によれば回転運動を電磁誘導で電気に変換するとか言っていたので継承はAbstractGeneratorBlockEntityかも
 *
 * @since 26.12
 * @author Rei
 */

@Deprecated(
    message = "そもそもここに関しては出来上がっていない"
)
class MotorBlockEntity(
    pos: BlockPos,
    state: BlockState
) : AbstractEnergyBlockEntity(
    MFBlockEntities.MOTOR.get(),
    pos,
    state,
    ElectricalEnergyDefinition(),
    10000.0
)
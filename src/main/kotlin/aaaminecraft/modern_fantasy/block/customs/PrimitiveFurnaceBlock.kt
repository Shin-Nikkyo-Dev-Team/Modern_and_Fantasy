package aaaminecraft.modern_fantasy.block.customs

import aaaminecraft.modern_fantasy.block.blockentity.PrimitiveFurnaceBlockEntity
import net.minecraft.core.BlockPos
import net.minecraft.world.level.block.BaseEntityBlock
import net.minecraft.world.level.block.RenderShape
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState

class PrimitiveFurnaceBlock(
    properties: Properties
) : BaseEntityBlock(properties) {
    /**
     * 通常のブロックモデルで描画する。
     *
     * @param state ブロック状態
     * @return モデル描画
     * @author Rei
     */
    override fun getRenderShape(state: BlockState): RenderShape = RenderShape.MODEL

    override fun newBlockEntity(pos: BlockPos, state: BlockState): BlockEntity {
        return PrimitiveFurnaceBlockEntity(pos, state)
    }
}

package aaaminecraft.modern_fantasy.block.customs.magic

import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.state.StateDefinition
import net.minecraft.world.level.block.state.properties.BlockStateProperties
import net.minecraft.world.level.block.state.properties.BooleanProperty

class MagicReactorBlock(properties: Properties) : Block(properties) {
    init {
        registerDefaultState(
            this.stateDefinition.any().setValue(LIT, false)
        )
    }

    override fun createBlockStateDefinition(
        builder: StateDefinition.Builder<Block, BlockState>
    ) {
        builder.add(LIT)
    }

    companion object {
        val LIT: BooleanProperty = BlockStateProperties.LIT
    }
}

package aaaminecraft.modern_fantasy.block.customs.industry

import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.world.item.context.BlockPlaceContext
import net.minecraft.world.level.BlockGetter
import net.minecraft.world.level.LevelAccessor
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.state.StateDefinition
import net.minecraft.world.level.block.state.properties.BlockStateProperties
import net.minecraft.world.level.block.state.properties.BooleanProperty
import net.minecraft.world.phys.shapes.CollisionContext
import net.minecraft.world.phys.shapes.Shapes
import net.minecraft.world.phys.shapes.VoxelShape

class EnergyCableBlock(properties: Properties) : Block(properties) {
    init {
        registerDefaultState(
            stateDefinition.any()
                .setValue(NORTH, java.lang.Boolean.FALSE)
                .setValue(SOUTH, java.lang.Boolean.FALSE)
                .setValue(EAST, java.lang.Boolean.FALSE)
                .setValue(WEST, java.lang.Boolean.FALSE)
                .setValue(UP, java.lang.Boolean.FALSE)
                .setValue(DOWN, java.lang.Boolean.FALSE)
        )
    }

    override fun createBlockStateDefinition(builder: StateDefinition.Builder<Block, BlockState>) {
        builder.add(NORTH, SOUTH, EAST, WEST, UP, DOWN)
    }

    private fun canConnect(world: LevelAccessor, pos: BlockPos): Boolean {
        return world.getBlockState(pos).block === this
    }

    override fun getStateForPlacement(context: BlockPlaceContext): BlockState? {
        val world = context.level
        val pos = context.clickedPos

        return defaultBlockState()
            .setValue(NORTH, canConnect(world, pos))
            .setValue(SOUTH, canConnect(world, pos))
            .setValue(EAST, canConnect(world, pos))
            .setValue(WEST, canConnect(world, pos))
            .setValue(UP, canConnect(world, pos))
            .setValue(DOWN, canConnect(world, pos))
    }

    @Deprecated("Deprecated in Java")
    override fun updateShape(
        state: BlockState,
        direction: Direction,
        neighborState: BlockState,
        world: LevelAccessor,
        pos: BlockPos,
        neighborPos: BlockPos
    ): BlockState {
        return when (direction) {
            Direction.NORTH -> state.setValue(NORTH, canConnect(world, neighborPos))
            Direction.SOUTH -> state.setValue(SOUTH, canConnect(world, neighborPos))
            Direction.EAST -> state.setValue(EAST, canConnect(world, neighborPos))
            Direction.WEST -> state.setValue(WEST, canConnect(world, neighborPos))
            Direction.UP -> state.setValue(UP, canConnect(world, neighborPos))
            Direction.DOWN -> state.setValue(DOWN, canConnect(world, neighborPos))
        }
    }

    @Deprecated("Deprecated in Java")
    override fun getShape(
        state: BlockState,
        getter: BlockGetter,
        pos: BlockPos,
        context: CollisionContext
    ): VoxelShape {
        var shape: VoxelShape = CENTER_VOXEL

        if (state.getValue(NORTH)) {
            shape = Shapes.or(shape, NORTH_VOXEL)
        }

        if (state.getValue(SOUTH)) {
            shape = Shapes.or(shape, SOUTH_VOXEL)
        }

        if (state.getValue(EAST)) {
            shape = Shapes.or(shape, EAST_VOXEL)
        }

        if (state.getValue(WEST)) {
            shape = Shapes.or(shape, WEST_VOXEL)
        }

        if (state.getValue(UP)) {
            shape = Shapes.or(shape, UP_VOXEL)
        }

        if (state.getValue(DOWN)) {
            shape = Shapes.or(shape, DOWN_VOXEL)
        }

        return shape
    }

    companion object {
        private val CENTER_VOXEL: VoxelShape = box(6.0, 6.0, 6.0, 10.0, 10.0, 10.0)
        private val NORTH_VOXEL: VoxelShape = box(6.0, 6.0, 0.0, 10.0, 10.0, 6.0)
        private val SOUTH_VOXEL: VoxelShape = box(6.0, 6.0, 10.0, 10.0, 10.0, 16.0)
        private val EAST_VOXEL: VoxelShape = box(10.0, 6.0, 6.0, 16.0, 10.0, 10.0)
        private val WEST_VOXEL: VoxelShape = box(0.0, 6.0, 6.0, 6.0, 10.0, 10.0)
        private val UP_VOXEL: VoxelShape = box(6.0, 10.0, 6.0, 10.0, 16.0, 10.0)
        private val DOWN_VOXEL: VoxelShape = box(6.0, 0.0, 6.0, 10.0, 6.0, 10.0)

        val NORTH: BooleanProperty = BlockStateProperties.NORTH
        val SOUTH: BooleanProperty = BlockStateProperties.SOUTH
        val EAST: BooleanProperty = BlockStateProperties.EAST
        val WEST: BooleanProperty = BlockStateProperties.WEST
        val UP: BooleanProperty = BlockStateProperties.UP
        val DOWN: BooleanProperty = BlockStateProperties.DOWN
    }
}

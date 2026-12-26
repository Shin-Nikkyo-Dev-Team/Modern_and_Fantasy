package aaaminecraft.modern_fantasy.common.logics.multiblock;

import aaaminecraft.modern_fantasy.common.logics.multiblock.MultiBlockStructure.MultiBlockLayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;

public class MultiBlockMatcher {

    public static boolean checkStructure(
            ServerLevel world,
            MultiBlockStructure structure,
            BlockPos starWorldPos,
            Direction direction
    ){
        for (MultiBlockLayer layer : structure.layers()) {
            for (int z = 0; z < layer.pattern().size(); z++){

                String patternRow = layer.pattern().get(z);
                for (int x = 0; x < patternRow.length(); x++){

                    BlockPos checkWorldPos = transformPos(
                            starWorldPos,
                            layer.offsetX() + x,
                            layer.y(),
                            layer.offsetZ() + z,
                            direction
                    );
                    char symbol = patternRow.charAt(x);
                    if (symbol == ' ') continue;
                    String expectedBlockId = structure.blockMap().get(String.valueOf(symbol));
                    Block actualBlock = world.getBlockState(checkWorldPos).getBlock();

                    if (!BuiltInRegistries.BLOCK.getKey(actualBlock).toString().equals(expectedBlockId)) return false;
                }
            }
        }
        return true;
    }

    public static List<BlockPos> getBlocks(
            ServerLevel world,
            MultiBlockStructure structure,
            BlockPos startWorldPos,
            Direction direction
    ) {
        List<BlockPos> blocks = new ArrayList<>();
        for (MultiBlockLayer layer : structure.layers()) {
            for (int z = 0; z < layer.pattern().size(); z++){

                String patternRow = layer.pattern().get(z);
                for (int x = 0; x < patternRow.length(); x++){

                    BlockPos checkWorldPos = transformPos(
                            startWorldPos,
                            layer.offsetX() + x,
                            layer.y(),
                            layer.offsetZ() + z,
                            direction
                    );
                    char symbol = patternRow.charAt(x);
                    if (symbol == ' ') continue;
                    String expectedBlockId = structure.blockMap().get(String.valueOf(symbol));
                    Block actualBlock = world.getBlockState(checkWorldPos).getBlock();

                    if (!BuiltInRegistries.BLOCK.getKey(actualBlock).toString().equals(expectedBlockId)) throw new IllegalArgumentException();
                    blocks.add(checkWorldPos);
                }
            }
        }
        return blocks;
    }

    public static BlockPos rotateLocalPos(
            int x,
            int y,
            int z,
            Direction direction
    ) {
        return switch (direction){
            case EAST -> new BlockPos(x, y, -z);
            case WEST -> new BlockPos(-z, y, x);
            case NORTH -> new BlockPos(x, y, z);
            case SOUTH -> new BlockPos(-z, y, -x);
            default -> throw new IllegalArgumentException();
        };
    }

    public static BlockPos rotateLocalPos(BlockPos pos, Direction direction){
        return rotateLocalPos(
                pos.getX(),
                pos.getY(),
                pos.getZ(),
                direction
        );
    }

    /**
     * Directionの向きに応じて座標の位置を相対的に求める。
     *
     * @param startPos 原点
     * @param x X方向にずらす量
     * @param y Y座標
     * @param z Z方向にずらす量
     * @param dir Direction(向き)
     * @return 相対変換したBlockPosクラス
     */
    private static BlockPos transformPos(
            BlockPos startPos,
            int x,
            int y,
            int z,
            Direction dir
    ) {
        return startPos.offset(rotateLocalPos(x, y, z, dir));
    }
}

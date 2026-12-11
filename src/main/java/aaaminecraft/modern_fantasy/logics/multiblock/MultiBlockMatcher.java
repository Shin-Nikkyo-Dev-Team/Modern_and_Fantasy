package aaaminecraft.modern_fantasy.logics.multiblock;

import aaaminecraft.modern_fantasy.logics.multiblock.MultiBlockStructure.MultiBlockLayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;

public class MultiBlockMatcher {

    public static boolean checkStructure(
            ServerLevel world,
            MultiBlockStructure structure,
            BlockPos startPos,
            Direction direction
    ){
        for (MultiBlockLayer layer : structure.layers()) {
            for (int z = 0; z < layer.pattern().size(); z++){

                String patternRow = layer.pattern().get(z);
                for (int x = 0; x < patternRow.length(); x++){

                    BlockPos checkPos = transformPos(
                            startPos,
                            layer.offsetX() + x,
                            layer.y(),
                            layer.offsetZ() + z,
                            direction
                    );
                    char symbol = patternRow.charAt(x);
                    if (symbol == ' ') continue;
                    String expectedBlockId = structure.blockMap().get(String.valueOf(symbol));
                    Block actualBlock = world.getBlockState(checkPos).getBlock();

                    if (!BuiltInRegistries.BLOCK.getKey(actualBlock).toString().equals(expectedBlockId)) return false;
                }
            }
        }
        return true;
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
        int dx = 0;
        int dz = 0;
        switch (dir) {
            case NORTH -> {
                dx = x;
                dz = z;
            }

            case SOUTH -> {
                dx = -x;
                dz = -z;
            }

            case EAST -> {
                dx = -z;
                dz = x;
            }

            case WEST -> {
                dx = z;
                dz = -x;
            }
        }

        return startPos.offset(dx, y, dz);
    }
}

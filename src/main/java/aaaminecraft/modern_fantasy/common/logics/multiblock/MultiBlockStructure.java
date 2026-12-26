package aaaminecraft.modern_fantasy.common.logics.multiblock;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;

import java.util.List;
import java.util.Map;

/**
 *
 * @author Yuyuto - 10.12.2026
 * <br>
 * Jsonのマルチブロック定義のうち、IDとレイヤーを保持する一時クラス。
 */
public record MultiBlockStructure(
        ResourceLocation id,
        String masterBlockId,
        BlockPos masterLocalPos,
        Map<String, String> blockMap,
        List<MultiBlockLayer> layers
){
    /**
     * @author Yuyuto - 10.12.2026
     * <br>
     * マルチブロックのJson構造のうち、階層単位で生成されるオブジェクト。
     *
     * @param y 階層数。下から数えて何番目か。
     * @param offsetX マルチブロック定義Jsonのoffset:[x, z]のX
     * @param offsetZ マルチブロック定義Jsonのoffset[x, z]のz
     * @param pattern ブロックの配置
     */
    public record MultiBlockLayer(
            int y,
            int offsetX,
            int offsetZ,
            List<String> pattern
    ) { }
}

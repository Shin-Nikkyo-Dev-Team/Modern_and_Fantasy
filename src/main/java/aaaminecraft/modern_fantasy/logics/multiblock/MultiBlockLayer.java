package aaaminecraft.modern_fantasy.logics.multiblock;

import java.util.List;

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
) {
}

package aaaminecraft.modern_fantasy.logics.multiblock;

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
        Map<String, String> blockMap,
        List<MultiBlockLayer> layers
){}

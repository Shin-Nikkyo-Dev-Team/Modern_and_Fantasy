package aaaminecraft.modern_fantasy.common.logics.energy.wire;

import net.minecraft.resources.ResourceLocation;

/**
 * @author Yuyuto - 22.12.2026
 * <br>
 * 電力をつなぐためのケーブルに匹敵するワイヤーの規格を管理する
 */
public record EnergyWireType(ResourceLocation id, int maxLength) {

    public EnergyWireType {
        if (id == null) throw new IllegalArgumentException("Wire type ID cannot be null.");
        if (maxLength <= 0) throw new IllegalArgumentException("Max length must be positive.");
    }
}

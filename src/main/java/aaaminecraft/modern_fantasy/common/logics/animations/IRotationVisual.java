/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.logics.animations;

import net.minecraft.core.Direction;

public interface IRotationVisual {

    /**
     * 1tickあたりの回転角度。
     * 単位はDegree/tick。
     */
    float getVisualRotationSpeed();

    /**
     * 回転軸の方向
     */
    Direction.Axis getVisualRotationAxis();

    /**
     * 回転中かどうか
     */
    default boolean isVisualRotating() {
        return getVisualRotationSpeed() != 0.0F;
    }
}

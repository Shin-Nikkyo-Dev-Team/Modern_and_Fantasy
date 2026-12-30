/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.menus.gui.data.tank;

import aaaminecraft.modern_fantasy.common.menus.gui.data.MFGuiIOState;
import net.minecraft.resources.ResourceLocation;

import java.util.Objects;

/**
 * GUI表示用のTank情報
 *
 * @param tankId　Tankの識別子
 * @param fluidId 格納されているFluidのRegistry ID
 * @param amount 現在の液体量
 * @param capacity 最大容量
 * @param canFill 外部から液体を投入可能か
 * @param canDrain 外部へ液体を排出可能か
 */
public record MFTankGuiData(
        ResourceLocation tankId,
        ResourceLocation fluidId,
        int amount,
        int capacity,
        boolean canFill,
        boolean canDrain
) {

    public MFTankGuiData {
        Objects.requireNonNull(tankId, "[MF-TANK-GUI-001] Tank ID cannot be null. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
        Objects.requireNonNull(fluidId, "[MF-TANK-GUI-002] Fluid ID cannot be null. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");

        capacity = Math.max(0, capacity);
        amount = Math.max(0, Math.min(amount, capacity));
    }

    public float getFillRatio() {
        if (capacity <= 0) return 0.0F;
        return (float) amount / capacity;
    }

    public MFGuiIOState getIOState() {
        return MFGuiIOState.from(canFill, canDrain);
    }

    public boolean isEmpty() {
        return amount <= 0;
    }
}

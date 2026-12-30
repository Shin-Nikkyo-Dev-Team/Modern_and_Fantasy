/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.menus.gui.data.energy;

import aaaminecraft.modern_fantasy.common.menus.gui.data.MFGuiIOState;

/**
 * Energy Storage GUIに表示する情報。
 *
 * @param energyStored 現在の蓄積量
 * @param capacity 最大蓄積量
 * @param input 最大入力速度
 * @param output 最大出力速度
 * @param canReceive 入力可能か
 * @param canExtract 出力可能か
 */
public record MFEnergyStorageGuiData(
        int energyStored,
        int capacity,
        int input,
        int output,
        boolean canReceive,
        boolean canExtract
) {
    public MFEnergyStorageGuiData {
        energyStored = Math.max(0, energyStored);
        capacity = Math.max(0, capacity);
        input = Math.max(0, input);
        output = Math.max(0, output);

        if (capacity > 0) {
            energyStored = Math.min(energyStored, capacity);
        } else {
            energyStored = 0;
        }
    }

    public float getEnergyRatio() {
        if (capacity <= 0) return 0.0F;
        return (float) energyStored / (float) capacity;
    }

    public MFGuiIOState getIOState() {
        return MFGuiIOState.from(canReceive, canExtract);
    }
}

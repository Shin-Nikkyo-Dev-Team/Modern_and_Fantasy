/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.menus.gui.data;

import net.minecraft.network.chat.Component;

/**
 * I/O state displayed by the GUI. <br>
 * GUIに表示するI/O状態。
 */
public enum MFGuiIOState {

    DISABLED,
    INPUT,
    OUTPUT,
    INPUT_OUTPUT;

    /**
     * Gets the I/O state.<br>
     * I/O状態を取得する。
     *
     * @param canInput Input availability / 入力可能か
     * @param canOutput Output availability / 出力可能か
     * @return I/O state / I/O状態
     */
    public static MFGuiIOState from(boolean canInput, boolean canOutput) {
        if (canInput && canOutput) return INPUT_OUTPUT;
        if (canInput) return INPUT;
        if (canOutput) return OUTPUT;
        return DISABLED;
    }

    public Component getDisplayName() {
        return Component.translatable(switch (this) {
            case DISABLED -> "gui.modern_fantasy.io.disabled";
            case INPUT -> "gui.modern_fantasy.io.input";
            case OUTPUT -> "gui.modern_fantasy.io.output";
            case INPUT_OUTPUT -> "gui.modern_fantasy.io.input_output";
        });
    }
}

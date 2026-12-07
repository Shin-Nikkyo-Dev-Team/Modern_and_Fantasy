package aaaminecraft.modern_fantasy.gui.mechanical_crafter;

import aaaminecraft.modern_fantasy.logics.mechanical_crafter.module.MachineModuleDefinition;

/**
 * 機械モジュールGUIの構築コンテキスト。
 *
 * @param definition       モジュールの定義
 * @param machineSlotRoes  機械スロットの行数
 * @param playerInventoryY プレイヤーインベントリのY座標
 */
public record MachineModuleGuiContext(
        MachineModuleDefinition definition,
        int machineSlotRoes,
        int playerInventoryY
) {
    /**
     * コンストラクタ
     */
    public MachineModuleGuiContext {
        if (definition == null)
            throw new IllegalArgumentException("Module definition must not be null.");
        if (machineSlotRoes < 0 || playerInventoryY < 0)
            throw new IllegalArgumentException("GUI layout values cannot be negative.");
    }
}

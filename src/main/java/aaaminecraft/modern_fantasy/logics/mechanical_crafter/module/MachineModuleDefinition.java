package aaaminecraft.modern_fantasy.logics.mechanical_crafter.module;

import aaaminecraft.modern_fantasy.libs.gui_framework.component.MFGuiComponent;

import java.util.List;

/**
 * 機械モジュールの基本定義。
 *
 * <p>
 *     モジュールが持つ基本的な情報を管理する。
 *     MinecraftのアイテムやBlockEntityには依存しない。
 * </p>
 *
 * @param id モジュールの一意な識別子
 * @param inputSlotCount 入力スロット数
 * @param outputSlotCount 出力スロット数
 */
public record MachineModuleDefinition(
        String id,
        int inputSlotCount,
        int outputSlotCount
) {

    /**
     * モジュール定義を生成する。
     *
     * @throws IllegalArgumentException 識別子が不正またはスロット数が負の場合
     */
    public MachineModuleDefinition {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("Module cannot be null or blank.");
        if (inputSlotCount < 0 || outputSlotCount < 0)
            throw new IllegalArgumentException("Slot counts cannot be negative.");
    }

    /**
     * 入力スロットと出力スロットの合計数を取得する。
     *
     * @return スロット総数
     */
    public int getTotalSlotCount() {
        return inputSlotCount + outputSlotCount;
    }
}

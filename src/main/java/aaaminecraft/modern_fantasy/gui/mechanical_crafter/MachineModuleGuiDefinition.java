package aaaminecraft.modern_fantasy.gui.mechanical_crafter;

import aaaminecraft.modern_fantasy.libs.gui_framework.component.MFGuiComponent;

import java.util.List;

/**
 * 機械モジュール固有のGUI定義。
 *
 * <p>
 *     モジュール固有の表示や操作コンポーネントを生成する。
 *     共通GUIの構築や機械処理そのものには関与しない。
 * </p>
 */
public interface MachineModuleGuiDefinition {
    /**
     * 対応するモジュールIDを取得する。
     *
     * @return モジュールID
     */
    String getModuleId();

    /**
     * モジュール固有のGUIコンポーネントを生成する。
     *
     * @param context GUI構築コンテキスト
     * @return GUIコンポーネント一覧
     */
    List<MFGuiComponent> createComponents(MachineModuleGuiContext context);
}

/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.client.gui.page;

import aaaminecraft.modern_fantasy.common.menus.gui.core.MFGuiTab;
import aaaminecraft.modern_fantasy.common.menus.MFMultiblockMenu;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;

/**
 * GUIページの描画を担当するRendererの共通インターフェース。<br>
 * Interface for rendering GUI pages.
 */
public interface IMFGuiPageRenderer {

    /**
     * GUIページを描画する。
     *
     * @param graphics 描画するやつ
     * @param font フォント設定
     * @param menu GUIメニュー
     * @param tab 描画対象のタブ
     * @param mouseX マウスのX座標
     * @param mouseY マウスのY座標
     * @param partialTick 描画補間値
     * @param leftPos GUI左端の画面座標
     * @param topPos GUI上端の画面座標
     * @param scrollOffset 現在のスクロール位置
     */
    void renderer(
            GuiGraphics graphics,
            Font font,
            MFMultiblockMenu menu,
            MFGuiTab tab,
            int mouseX,
            int mouseY,
            float partialTick,
            int leftPos,
            int topPos,
            int scrollOffset
    );

    /**
     * スクロール可能な領域上にマウスが存在するかを判定する。
     *
     * @param mouseX マウスのX座標
     * @param mouseY マウスのY座標
     * @param leftPos GUI左端の画面座標
     * @param topPos GUI上端の画面座標
     * @return スクロール領域内ならtrue
     */
    default boolean isMouseOverScrollableArea(int mouseX, int mouseY, int leftPos, int topPos) {
        return false;
    }

    /**
     * ページの最大スクロール量を取得する。
     *
     * @param menu GUIメニュー
     * @param tab 対象のタブ
     * @return 最大スクロール量。スクロール不要なら0
     */
    default int getMaxScrollOffset(MFMultiblockMenu menu, MFGuiTab tab) {
        return 0;
    }
}

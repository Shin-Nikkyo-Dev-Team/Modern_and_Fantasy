/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.menus.gui.core;

public interface IMFGuiMemberProvider {

    /**
     * マルチブロックGUIに表示するBlockMemberの情報を取得する。
     * @return BlockMemberのGUI表示情報
     * @see MFGuiMember
     */
    MFGuiMember getGuiMember();
}

/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.menus.gui.core;

import net.minecraft.core.BlockPos;

import java.util.Objects;

/**
 * Represents a GUI tab provided by a specific BlockEntity.
 * <br>
 * 特定のBlockEntityが提供するGUIタブのBlockPosとGUI情報を保持する。
 *
 * <p>
 *     A tab is unique identified by the combination of
 *     its BlockEntity position and GUI descriptor ID.
 * </p>
 * <p>
 *     タブは、そのBlockEntityの位置とGUI記述子IDの組み合わせによって一意に識別される。
 * </p>
 *
 * @param pos position of the GUI provider BlockEntity.
 *            <br> GUIを提供するBlockEntityのBlockPos
 * @param descriptor GUI descriptor.
 *                   <br> GUI記述子。
 *
 * @author Yuyuto - 29.12.2026
 */
public record MFGuiTab(
        BlockPos pos,
        MFGuiDescriptor descriptor
) {

    public MFGuiTab {
        Objects.requireNonNull(pos, "[MF-GUI-TAB-RECORD-001] descriptor BlockPos cannot be null. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
        Objects.requireNonNull(descriptor, "[MF-GUI-TAB-RECORD-002] GUI descriptor cannot be null. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
    }

    /**
     * Checks whether another tab has the same identity.
     * <br>
     * 別のタブが同一の識別情報を持っているかどうかを確認する。
     *
     * <p>
     *     Changes to presentation information such as title or icon,
     *     do not affect tab identity.
     * </p>
     * <p>
     *     タイトルやアイコンといった表示情報に変更を加えても、タブの識別情報には影響しない。
     * </p>
     *
     * @param tab other another GUI tab.
     *            <br> 別のGUIタブ。
     * @return true if both tabs have the same BlockPos and GUI ID.
     * <br>両方のタブが同じBlockPosとGUI IDを持つ場合はtrue。
     */
    public boolean hasSameIdentity(MFGuiTab tab) {
        if (tab == null) return false;

        return pos.equals(tab.pos) && descriptor.id().equals(tab.descriptor.id());
    }
}

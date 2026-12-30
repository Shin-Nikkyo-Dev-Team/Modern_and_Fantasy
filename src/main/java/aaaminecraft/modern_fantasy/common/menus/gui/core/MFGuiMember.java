/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.menus.gui.core;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.Objects;

/**
 * マルチブロックGUIに表示するBlockMemberの情報。
 *
 * @param pos BlockMemberの座標
 * @param title BlockMemberの表示名
 * @param icon BlockMemberのアイコン
 * @param order BlockMemberの表示順
 */
public record MFGuiMember(
        BlockPos pos,
        Component title,
        ResourceLocation icon,
        int order
) {
    public MFGuiMember {
        Objects.requireNonNull(pos, "[MF-GUI-MULTIBLOCK-MEMBERS-001] BlockPos class cannot be null. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
        Objects.requireNonNull(title, "[MF-GUI-MULTIBLOCK-MEMBERS-002] Title component cannot be null. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
        Objects.requireNonNull(icon, "[MF-GUI-MULTIBLOCK-MEMBERS-003] Icon resource location class parameter cannot be null. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
    }

    /**
     * BlockMemberの識別情報が一致するか判定する。
     *
     * @param member 比較対象
     * @return 同じBlockMemberならtrue
     */
    public boolean hasSameIdentity(MFGuiMember member){
        return member != null && pos.equals(member.pos);
    }
}

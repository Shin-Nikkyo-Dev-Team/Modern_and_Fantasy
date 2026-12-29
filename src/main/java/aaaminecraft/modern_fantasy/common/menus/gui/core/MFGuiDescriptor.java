/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.menus.gui.core;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.Objects;

/**
 * Describes a GUI provided by a BlockEntity.
 * <br>
 * BlockEntityが提供するGUIについての情報を記録する。
 * <p>
 *     This class contains only GUI identification and presentation information.
 *     It does not contain any client-side rendering logic.
 * </p>
 * <p>
 *     このクラスには、GUIの識別情報および表示情報のみが含まれる。
 *     クライアント側でのレンダリングロジックは一切含まれていない。
 * </p>
 *
 * @param id unique identifier of this GUI.
 *           <br>このGUIの一意の識別子。
 * @param type identifier used to determine the GUI rendering type.
 *             <br>クライアント側のGUI描画タイプの識別子。
 * @param title title displayed on the GUI tab.
 *              <br>Since this is a component, please register the translation key.
 *              <br>GUIタブに表示される表示名。
 *              <br>Componentのため、翻訳キーを登録すること。
 * @param icon texture resource location used as the tab icon.
 *             <br>タブアイコンのテクスチャ。
 * @param order display priority of the GUi tab.
 *              <br>タブの表示順。
 *
 * @author Yuyuto - 29.12.2026
 */
public record MFGuiDescriptor(
        ResourceLocation id,
        ResourceLocation type,
        Component title,
        ResourceLocation icon,
        int order
) {
    public MFGuiDescriptor {
        Objects.requireNonNull(id, "[MF-GUI-DESCRIPTOR-RECORD-001] GUI ID cannot be null. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
        Objects.requireNonNull(type, "[MF-GUI-DESCRIPTOR-RECORD-002] GUI type cannot be null. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
        Objects.requireNonNull(title, "[MF-GUI-DESCRIPTOR-RECORD-003] GUI title cannot be null. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
        Objects.requireNonNull(icon, "[MF-GUI-DESCRIPTOR-RECORD-004] GUI icon cannot be null. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
    }
}

/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.menus.gui.core;

import java.util.List;

/**
 * Providers GUI descriptors for a BlockEntity.
 * <br>
 * BlockEntityのGUI記述子を提供する。
 *
 * <p>
 *     BlockEntities implementing this interface can expose one or more
 *     GUI tabs through the MF GUI System.
 *     The exposed GUI tabs can be viewed on
 *     a tab-by-tab basis via specific GUI-aggregating blocks.
 * </p>
 * <p>
 *     このインターフェースを実装するBlockEntityは、MF GUIシステムを通じて1つ以上のGUIタブを公開できる。
 *     公開されたGUIタブは特定のGUI集約Blockによりタブ単位で閲覧できる。
 * </p>
 *
 * @author Yuyuto - 29.12.2026
 */
public interface IMFGuiProvider {

    /**
     * Gets the GUI descriptors provided by this BlockEntity.
     * <br>
     * このBlockEntityが提供するGUI記述子を取得する。
     *
     * @return an immutable or independently managed list of GUI descriptors
     * <br> 不変、あるいは独立して管理されるGUI記述子のリスト
     */
    List<MFGuiDescriptor> getGuiDescriptors();
}

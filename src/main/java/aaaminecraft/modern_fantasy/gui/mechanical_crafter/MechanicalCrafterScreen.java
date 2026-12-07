
package aaaminecraft.modern_fantasy.gui.mechanical_crafter;

import aaaminecraft.modern_fantasy.libs.gui_framework.core.MFAbstractContainerScreen;
import aaaminecraft.modern_fantasy.menu.MechanicalCrafterMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

/**
 * Mechanical CrafterのGUI画面。
 *
 * <p>
 *     GUIフレームワークを使用して機械情報とスロット構成を管理する。
 *     アイテムスロットの実体はMechanicalCrafterMenuが管理する。
 * </p>
 */
public class MechanicalCrafterScreen
        extends MFAbstractContainerScreen<MechanicalCrafterMenu> {

    /**
     * コンストラクタ。
     *
     * @param menu メニュー
     * @param inventory プレイヤーインベントリ
     * @param title GUIタイトル
     */
    public MechanicalCrafterScreen(
            MechanicalCrafterMenu menu,
            Inventory inventory,
            Component title
    ) {
        super(menu, inventory, title, MechanicalCrafterGuiProvider.createDefinition(menu));

        this.imageWidth = 176;
        this.imageHeight = menu.getPlayerInventoryY() + 82;
        this.inventoryLabelY = menu.getPlayerInventoryY() - 10;
    }

}

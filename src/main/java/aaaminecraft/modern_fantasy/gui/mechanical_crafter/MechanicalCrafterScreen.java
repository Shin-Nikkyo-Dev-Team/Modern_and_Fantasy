package aaaminecraft.modern_fantasy.gui.mechanical_crafter;

import aaaminecraft.modern_fantasy.menu.MechanicalCrafterMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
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
        extends AbstractContainerScreen<MechanicalCrafterMenu> {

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
        super(menu, inventory, title);

        this.imageWidth = 176;
        this.imageHeight = menu.getPlayerInventoryY() + 82;
        this.inventoryLabelY = menu.getPlayerInventoryY() - 10;
    }

    /**
     * @param p_283065_
     * @param p_97788_
     * @param p_97789_
     * @param p_97790_
     */
    @Override
    protected void renderBg(GuiGraphics p_283065_, float p_97788_, int p_97789_, int p_97790_) {

    }

}

package aaaminecraft.modern_fantasy.gui.diesel_engine;

import aaaminecraft.modern_fantasy.libs.gui_framework.core.MFAbstractContainerScreen;
import aaaminecraft.modern_fantasy.menu.MechanicalCrafterMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class DieselEngineScreen
        extends MFAbstractContainerScreen<MechanicalCrafterMenu> {

    /**
     * コンストラクタ。
     *
     * @param menu      メニュー
     * @param inventory プレイヤーインベントリ
     * @param title     GUIタイトル
     */
    public DieselEngineScreen(
            MechanicalCrafterMenu menu,
            Inventory inventory,
            Component title
    ) {
        super(menu, inventory, title, DieselEngineGuiProvider.createDefinition(menu));

        this.imageWidth = 176;
        this.imageHeight = menu.getPlayerInventoryY() + 82;
        this.inventoryLabelY = menu.getPlayerInventoryY() - 10;
    }
}
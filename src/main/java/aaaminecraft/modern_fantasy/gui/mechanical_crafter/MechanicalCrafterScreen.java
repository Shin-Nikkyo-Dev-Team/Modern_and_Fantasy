
package aaaminecraft.modern_fantasy.gui.mechanical_crafter;

import aaaminecraft.modern_fantasy.libs.gui_framework.component.label.MFGuiLabel;
import aaaminecraft.modern_fantasy.libs.gui_framework.component.slot.MFGuiSlot;
import aaaminecraft.modern_fantasy.libs.gui_framework.core.MFAbstractContainerScreen;
import aaaminecraft.modern_fantasy.libs.gui_framework.core.MFGuiDefinition;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiLayout;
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

    /** GUI背景テクスチャ */
    private static final ResourceLocation BACKGROUND =
            new ResourceLocation("modern_fantasy", "textures/gui/mechanical_crafter.png");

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
        super(menu, inventory, title, createDefinition(menu));

        this.imageWidth = 176;
        this.imageHeight = menu.getPlayerInventoryY() + 82;
        this.inventoryLabelY = menu.getPlayerInventoryY() - 10;
    }

    /**
     * GUI定義を生成する。
     *
     * @param menu メニュー
     * @return GUI定義
     */
    private static MFGuiDefinition createDefinition(
            MechanicalCrafterMenu menu
    ) {
        int height = menu.getPlayerInventoryY() + 82;

        MFGuiDefinition.Builder builder =
                MFGuiDefinition.builder("mechanical_crafter")
                        .size(176, height)
                        .background(BACKGROUND);

        // Menuに登録済みのスロットをGUIコンポーネントとして登録する。
        for (int i = 0; i < menu.slots.size(); i++) {
            builder.component(new MFGuiSlot(
                    "slot_" + i,
                    menu.getSlot(i)
            ));
        }

        // モジュール情報を取得する。
        String moduleInfo = menu.getBlockEntity()
                .getModuleDefinition()
                .map(definition ->
                        "Input: " + definition.inputSlotCount()
                                + "  Output: " + definition.outputSlotCount()
                )
                .orElse("No module installed");

        // モジュール情報ラベル
        builder.component(new MFGuiLabel(
                "module_info",
                MFGuiLayout.fixed(8, 24, 160, 10),
                Component.literal(moduleInfo)
        ));

        return builder.build();
    }
}

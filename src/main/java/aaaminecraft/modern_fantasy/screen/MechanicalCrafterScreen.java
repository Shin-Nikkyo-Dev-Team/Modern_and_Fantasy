package aaaminecraft.modern_fantasy.screen;

import aaaminecraft.modern_fantasy.logics.machine.module.MachineModuleDefinition;
import aaaminecraft.modern_fantasy.menu.MechanicalCrafterMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

/**
 * Mechanical CrafterのGUI画面。
 *
 * <p>
 *     Menuから取得したスロット構成に応じてGUIの高さを変更する。
 *     装着中のモジュール情報と入出力スロット数も表示する。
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

        // プレイヤーインベントリとホットバーが収まる高さ
        this.imageHeight = menu.getPlayerInventoryY() + 82;

        // プレイヤーインベントリのラベル位置
        this.inventoryLabelY = menu.getPlayerInventoryY() - 10;
    }

    /**
     * GUI背景を描画する。
     *
     * @param guiGraphics 描画コンテキスト
     * @param partialTick 部分Tick
     * @param mouseX マウスX座標
     * @param mouseY マウスY座標
     */
    @Override
    protected void renderBg(
            GuiGraphics guiGraphics,
            float partialTick,
            int mouseX,
            int mouseY
    ) {
        int left = leftPos;
        int top = topPos;
        int right = left + imageWidth;
        int bottom = top + imageHeight;

        // 外枠
        guiGraphics.fill(
                left, top, right, bottom,
                0xFF303030
        );

        // 内側の背景
        guiGraphics.fill(
                left + 2, top + 2,
                right - 2, bottom - 2,
                0xFFC6C6C6
        );

        // 機械領域とプレイヤーインベントリの区切り
        int separatorY = top + menu.getPlayerInventoryY() - 14;

        guiGraphics.fill(
                left + 7,
                separatorY,
                right - 7,
                separatorY + 1,
                0xFF555555
        );

        // モジュール情報領域
        guiGraphics.fill(
                left + 98,
                top + 5,
                right - 7,
                top + 29,
                0xFFAAAAAA
        );
    }

    /**
     * モジュール名を取得する。
     *
     * <p>
     *     モジュールIDから翻訳キーを生成する。
     *     翻訳が未登録の場合はモジュールIDのパスを表示する。
     * </p>
     *
     * @param definition モジュール定義
     * @return 表示名
     */
    private String getModuleDisplayName(MachineModuleDefinition definition) {

        ResourceLocation id = ResourceLocation.tryParse(definition.id());
        if (id == null) return definition.id();

        String translationKey = "module." + id.getNamespace() + "." + id.getPath();

        Component component = Component.translatable(translationKey);
        String translated = component.getString();

        // 翻訳が未登録ならIDのパスを表示
        if (!translated.equals(translationKey)) return id.getPath();

        return translated;
    }

    /**
     * GUI上のラベルを描画する。
     *
     * @param guiGraphics 描画コンテキスト
     * @param mouseX マウスX座標
     * @param mouseY マウスY座標
     */
    @Override
    protected void renderLabels(
            GuiGraphics guiGraphics,
            int mouseX,
            int mouseY
    ) {
        // GUIタイトル
        guiGraphics.drawString(
                font,
                title,
                titleLabelX,
                titleLabelY,
                0x404040,
                false
        );

        // プレイヤーインベントリ
        guiGraphics.drawString(
                font,
                playerInventoryTitle,
                inventoryLabelX,
                inventoryLabelY,
                0x404040,
                false
        );

        // プレイヤーインベントリ
        guiGraphics.drawString(
                font,
                playerInventoryTitle,
                inventoryLabelX,
                inventoryLabelY,
                0x404040,
                false
        );

        // モジュール情報
        MachineModuleDefinition definition =
                menu.getBlockEntity()
                        .getModuleDefinition()
                        .orElse(null);

        if (definition == null) {
            guiGraphics.drawString(
                    font,
                    "Module: None",
                    101,
                    8,
                    0x404040,
                    false
            );
            return;
        }

        String moduleName = getModuleDisplayName(definition);

        // 表示幅を制限
        moduleName = font.plainSubstrByWidth(moduleName, 68);

        guiGraphics.drawString(
                font,
                moduleName,
                101,
                8,
                0x202020,
                false
        );

        // 入出力スロット数
        String slotInfo = "I: "
                + definition.inputSlotCount()
                + " / O: "
                + definition.outputSlotCount();

        guiGraphics.drawString(
                font,
                slotInfo,
                101,
                19,
                0x404040,
                false
        );
    }

    /**
     * GUI全体を描画する。
     *
     * @param guiGraphics 描画コンテキスト
     * @param mouseX マウスX座標
     * @param mouseY マウスY座標
     * @param partialTick 部分Tick
     */
    @Override
    public void render(
            GuiGraphics guiGraphics,
            int mouseX,
            int mouseY,
            float partialTick
    ) {
        renderBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        renderTooltip(guiGraphics, mouseX, mouseY);
    }
}

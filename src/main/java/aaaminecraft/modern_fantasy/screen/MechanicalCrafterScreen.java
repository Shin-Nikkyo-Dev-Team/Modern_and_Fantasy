package aaaminecraft.modern_fantasy.screen;

import aaaminecraft.modern_fantasy.menu.MechanicalCrafterMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

/**
 * Mechanical CrafterのGUI画面。
 *
 * <p>Menuから取得したスロット配置に応じて、
 * GUIの高さを動的に変更する。</p>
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
        guiGraphics.drawString(
                font,
                title,
                titleLabelX,
                titleLabelY,
                0x404040,
                false
        );

        guiGraphics.drawString(
                font,
                playerInventoryTitle,
                inventoryLabelX,
                inventoryLabelY,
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

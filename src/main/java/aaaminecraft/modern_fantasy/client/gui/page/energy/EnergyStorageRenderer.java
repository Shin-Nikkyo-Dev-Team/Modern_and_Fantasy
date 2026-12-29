package aaaminecraft.modern_fantasy.client.gui.page.energy;

import aaaminecraft.modern_fantasy.client.gui.page.IMFGuiPageRenderer;
import aaaminecraft.modern_fantasy.common.menus.gui.core.MFGuiTab;
import aaaminecraft.modern_fantasy.common.menus.gui.data.energy.MFEnergyStorageGuiData;
import aaaminecraft.modern_fantasy.common.menus.MFMultiblockMenu;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

public class EnergyStorageRenderer implements IMFGuiPageRenderer {

    private static final int CONTENT_X = 52;
    private static final int CONTENT_Y = 36;
    private static final int BAR_WIDTH = 170;
    private static final int BAR_HEIGHT = 12;
    private static final int COLOR_TEXT = 0xFFFFFFFF;
    private static final int COLOR_SECONDARY = 0xFFAAAAAA;
    private static final int COLOR_BACKGROUND = 0xFF151C24;
    private static final int COLOR_ENERGY = 0xFF36B9E9;
    private static final int COLOR_DISABLED = 0xFF555555;

    /**
     * GUIページを描画する。
     *
     * @param graphics    描画するやつ
     * @param font        フォント設定
     * @param menu        GUIメニュー
     * @param tab         描画対象のタブ
     * @param mouseX      マウスのX座標
     * @param mouseY      マウスのY座標
     * @param partialTick 描画補間値
     * @param leftPos     GUI左端の画面座標(GUIの画面X原点)
     * @param topPos      GUI上端の画面座標(GUIの画面Y原点)
     */
    @Override
    public void renderer(
            GuiGraphics graphics,
            Font font,
            MFMultiblockMenu menu,
            MFGuiTab tab,
            int mouseX,
            int mouseY,
            float partialTick,
            int leftPos,
            int topPos
    ) {
        MFEnergyStorageGuiData data = menu.getEnergyStorageData(tab);

        if (data == null) {
            renderUnavailable(graphics, font, leftPos, topPos);
            return;
        }

        int x = leftPos + CONTENT_X;
        int y = topPos + CONTENT_Y;

        renderTitle(graphics, font, x, y);
        renderEnergyBar(graphics, font, data, x, y + 24);
        renderEnergyValues(graphics, font, data, x, y + 44);
        renderTransferInformation(graphics, font, data, x, y + 76);
    }

    private void renderTitle(GuiGraphics graphics, Font font, int x, int y) {
        graphics.drawString(font, Component.translatable("gui.modern_fantasy.energy_storage.title"), x, y, COLOR_TEXT);
    }

    private void renderEnergyBar(GuiGraphics graphics, Font font, MFEnergyStorageGuiData data, int x, int y) {
        graphics.fill(x, y, x + BAR_WIDTH, y + BAR_HEIGHT, COLOR_BACKGROUND);

        int filledWidth = Math.round(BAR_WIDTH * data.getEnergyRatio());
        if (filledWidth > 0) graphics.fill(x, y, x + filledWidth, y + BAR_HEIGHT, COLOR_ENERGY);

        graphics.renderOutline(x, y, BAR_WIDTH, BAR_HEIGHT, COLOR_SECONDARY);
    }

    private void renderEnergyValues(GuiGraphics graphics, Font font, MFEnergyStorageGuiData data, int x, int y) {

        String stored = String.format("%,d / %,d FE", data.energyStored(), data.capacity());
        graphics.drawString(font, stored, x, y, COLOR_TEXT);
    }

    private void renderTransferInformation(GuiGraphics graphics, Font font, MFEnergyStorageGuiData data, int x, int y) {

        int inputColor = data.canReceive() ? COLOR_TEXT : COLOR_DISABLED;
        int outputColor = data.canExtract() ? COLOR_TEXT : COLOR_DISABLED;
        graphics.drawString(font, Component.translatable("gui.modern_fantasy.energy_storage.input", data.input()), x, y, inputColor);
        graphics.drawString(font, Component.translatable("gui.modern_fantasy.energy_storage.output", data.output()), x, y + 14, outputColor);
    }

    private void renderUnavailable(GuiGraphics graphics, Font font, int leftPos, int topPos) {
        graphics.drawString(font, Component.translatable("gui.modern_fantasy.energy_storage.unavailable"), leftPos + CONTENT_X, topPos + CONTENT_Y, COLOR_DISABLED);
    }
}

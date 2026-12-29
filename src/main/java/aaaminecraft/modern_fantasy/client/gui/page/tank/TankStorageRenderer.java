/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.client.gui.page.tank;

import aaaminecraft.modern_fantasy.client.gui.page.IMFGuiPageRenderer;
import aaaminecraft.modern_fantasy.common.menus.MFMultiblockMenu;
import aaaminecraft.modern_fantasy.common.menus.gui.core.MFGuiTab;
import aaaminecraft.modern_fantasy.common.menus.gui.data.tank.MFTankGroupGuiData;
import aaaminecraft.modern_fantasy.common.menus.gui.data.tank.MFTankGuiData;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.registries.ForgeRegistries;

public class TankStorageRenderer implements IMFGuiPageRenderer {

    private static final int CONTENT_X = 52;
    private static final int CONTENT_Y = 36;
    private static final int BAR_WIDTH = 170;
    private static final int BAR_HEIGHT = 12;
    private static final int TANK_ROW_HEIGHT = 58;
    private static final int COLOR_TEXT = 0xFFFFFFFF;
    private static final int COLOR_SECONDARY = 0xFFAAAAAA;
    private static final int COLOR_BACKGROUND = 0xFF151C24;
    private static final int COLOR_FLUID = 0xFF36B9E9;
    private static final int COLOR_DISABLED = 0xFF555555;

    /**
     * GUIページを描画する。
     *
     * @param graphics 描画するやつ
     * @param font フォント設定
     * @param menu GUIメニュー
     * @param tab 描画対象のタブ
     * @param mouseX マウスのX座標
     * @param mouseY マウスのY座標
     * @param partialTick 描画補間値
     * @param leftPos GUI左端の画面座標(GUIの画面X原点)
     * @param topPos GUI上端の画面座標(GUIの画面Y原点)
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

        MFTankGroupGuiData groupData = menu.getTankData(tab);

        if (groupData == null || groupData.isEmpty()) {
            renderUnavailable(graphics, font, leftPos, topPos);
            return;
        }

        int x = leftPos + CONTENT_X;
        int y = topPos + CONTENT_Y;

        renderTitle(graphics, font, x, y);

        int tankY = y + 22;
        for (MFTankGuiData tankData : groupData.tanks()) {

            renderTank(graphics, font, tankData, x, tankY);
            tankY += TANK_ROW_HEIGHT;
        }
    }

    /**
     * Renders the page title.
     * <br>
     * ページタイトルを描画する。
     */
    private void renderTitle(GuiGraphics graphics, Font font, int x, int y) {
        graphics.drawString(font, Component.translatable("gui.modern_fantasy.tank_storage.title"), x, y, COLOR_TEXT);
    }

    /**
     * Renders one Tank.
     * <br>
     * 1つのタンクを描画する。
     */
    private void renderTank(GuiGraphics graphics, Font font, MFTankGuiData data, int x, int y) {

        renderFluidName(graphics, font, data, x, y);
        renderTankBar(graphics, data, x, y + 14);
        renderTankAmount(graphics, font, data, x, y + 30);
        renderTankAccess(graphics, font, data, x, y + 44);
    }

    /**
     * Renders the Fluid name.
     * <br>
     * Fluid名を描画する。
     */
    private void renderFluidName(GuiGraphics graphics, Font font, MFTankGuiData data, int x, int y) {

        ResourceLocation fluidId = data.fluidId();
        net.minecraft.world.level.material.Fluid fluid = ForgeRegistries.FLUIDS.getValue(fluidId);
        Component fluidName;

        if (fluid == null) {
            fluidName = Component.literal(fluidId.toString());
        } else {
            fluidName = new FluidStack(fluid, data.amount()).getDisplayName();
        }

        graphics.drawString(font, fluidName, x, y, COLOR_TEXT);
    }

    /**
     * Renders the Tank capacity bar.
     * <br> タンクの充填率バーを描画する。
     */
    private void renderTankBar(GuiGraphics graphics, MFTankGuiData data, int x, int y) {

        graphics.fill(x, y, x + BAR_WIDTH, y + BAR_HEIGHT, COLOR_BACKGROUND);
        int filledWidth = Math.round(BAR_WIDTH * data.getFillRatio());

        if (filledWidth > 0) graphics.fill(x, y, x + filledWidth, y + BAR_HEIGHT, COLOR_FLUID);
        graphics.renderOutline(x, y, BAR_WIDTH, BAR_HEIGHT, COLOR_SECONDARY);
    }

    /**
     * Renders the current amount and capacity.
     * <br> 現在量と最大容量を描画する。
     */
    private void renderTankAmount(GuiGraphics graphics, Font font, MFTankGuiData data, int x, int y) {

        String amount = String.format("%,d / %,d mB", data.amount(), data.capacity());
        graphics.drawString(font, amount, x, y, COLOR_TEXT);
    }

    /**
     * Renders external Tank access information.
     * <br> 外部からのタンク操作情報を描画する。
     */
    private void renderTankAccess(GuiGraphics graphics, Font font, MFTankGuiData data, int x, int y) {

        Component accessText;
        int color;

        if (data.canFill() && data.canDrain()) {
            accessText = Component.translatable("gui.modern_fantasy.tank_storage.input_output");
            color = COLOR_TEXT;

        } else if (data.canFill()) {
            accessText = Component.translatable("gui.modern_fantasy.tank_storage.input");
            color = COLOR_TEXT;

        } else if (data.canDrain()) {
            accessText = Component.translatable("gui.modern_fantasy.tank_storage.output");
            color = COLOR_TEXT;

        } else {
            accessText = Component.translatable("gui.modern_fantasy.tank_storage.inactive");
            color = COLOR_DISABLED;
        }

        graphics.drawString(font, accessText, x, y, color);
    }

    /**
     * Renders an unavailable message.
     * <br> データが利用できない場合のメッセージを描画する。
     */
    private void renderUnavailable(GuiGraphics graphics, Font font, int leftPos, int topPos) {
        graphics.drawString(font, Component.translatable("gui.modern_fantasy.tank_storage.unavailable"), leftPos + CONTENT_X, topPos + CONTENT_Y, COLOR_DISABLED);
    }
}

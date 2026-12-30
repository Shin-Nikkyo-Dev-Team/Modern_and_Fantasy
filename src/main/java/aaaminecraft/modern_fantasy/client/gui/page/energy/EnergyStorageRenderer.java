/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.client.gui.page.energy;

import aaaminecraft.modern_fantasy.client.gui.page.IMFGuiPageRenderer;
import aaaminecraft.modern_fantasy.common.menus.MFMultiblockMenu;
import aaaminecraft.modern_fantasy.common.menus.gui.core.MFGuiTab;
import aaaminecraft.modern_fantasy.common.menus.gui.data.energy.MFEnergyStorageGuiData;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

import java.util.List;
import java.util.Optional;

public class EnergyStorageRenderer implements IMFGuiPageRenderer {

    private static final int CONTENT_X = 52;
    private static final int CONTENT_Y = 36;
    private static final int BAR_WIDTH = 170;
    private static final int BAR_HEIGHT = 12;
    private static final int IO_INDICATOR_SIZE = 8;
    private static final int COLOR_TEXT = 0xFFFFFFFF;
    private static final int COLOR_SECONDARY = 0xFFAAAAAA;
    private static final int COLOR_BACKGROUND = 0xFF151C24;
    private static final int COLOR_ENERGY = 0xFF36B9E9;
    private static final int COLOR_DISABLED = 0xFF555555;
    private static final int COLOR_ACTIVE = 0xFF36B9E9;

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
            int topPos,
            int scrollOffset
    ) {
        MFEnergyStorageGuiData data = menu.getEnergyStorageData(tab);

        if (data == null) {
            renderUnavailable(graphics, font, leftPos, topPos);
            return;
        }

        int x = leftPos + CONTENT_X;
        int y = topPos + CONTENT_Y;

        renderTitle(graphics, font, x, y);
        renderEnergyBar(graphics, data, x, y + 24);
        renderEnergyValues(graphics, font, data, x, y + 44);
        renderTransferInformation(graphics, font, data, x, y + 76);
        renderIOTooltip(graphics, font, data, mouseX, mouseY, leftPos, topPos);
    }

    private void renderTitle(GuiGraphics graphics, Font font, int x, int y) {
        graphics.drawString(font, Component.translatable("gui.modern_fantasy.energy_storage.title"), x, y, COLOR_TEXT);
    }

    private void renderEnergyBar(GuiGraphics graphics, MFEnergyStorageGuiData data, int x, int y) {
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
        renderIODirection(graphics, font, Component.translatable("gui.modern_fantasy.energy_storage.input", data.input()), data.canReceive(), x, y);
        renderIODirection(graphics, font, Component.translatable("gui.modern_fantasy.energy_storage.output", data.output()), data.canExtract(), x, y + 14);
    }

    private void renderIODirection(GuiGraphics graphics, Font font, Component text, boolean available, int x, int y) {
        int color = available ? COLOR_TEXT : COLOR_DISABLED;
        int indicatorColor = available
                ? COLOR_ACTIVE
                : COLOR_DISABLED;

        graphics.fill(x, y + 3, x + IO_INDICATOR_SIZE, y + 3 + IO_INDICATOR_SIZE, indicatorColor);
        graphics.drawString(font, text, x + IO_INDICATOR_SIZE + 5, y, color);
    }

    private void renderIOTooltip(GuiGraphics graphics, Font font, MFEnergyStorageGuiData data, int mouseX, int mouseY, int leftPos, int topPos) {
        int x = leftPos + CONTENT_X;
        int y = topPos + CONTENT_Y + 76;
        int inputY = y;
        int outputY = y + 14;

        if (isInside(mouseX, mouseY, x, inputY, BAR_WIDTH, 12)) {
            renderDirectionTooltip(graphics, font, data.canReceive(), data.input(), "gui.modern_fantasy.energy_storage.input", mouseX, mouseY);
            return;
        }

        if (isInside(mouseX, mouseY, x, outputY, BAR_WIDTH, 12)) renderDirectionTooltip(graphics, font, data.canExtract(), data.output(), "gui.modern_fantasy.energy_storage.output", mouseX, mouseY);
    }

    private void renderDirectionTooltip(GuiGraphics graphics, Font font, boolean available, int transferRate, String titleKey, int mouseX, int mouseY) {
        Component title = Component.translatable(titleKey, transferRate);
        Component state = available
                ? Component.translatable("gui.modern_fantasy.io.input")
                : Component.translatable("gui.modern_fantasy.io.disabled");

        graphics.renderTooltip(font, List.of(title, state), Optional.empty(), mouseX, mouseY);
    }

    private boolean isInside(double mouseX, double mouseY, int x, int y, int width, int height) {
        return mouseX >= x
                && mouseX < x + width
                && mouseY >= y
                && mouseY < y + height;
    }

    private void renderUnavailable(GuiGraphics graphics, Font font, int leftPos, int topPos) {
        graphics.drawString(font, Component.translatable("gui.modern_fantasy.energy_storage.unavailable"), leftPos + CONTENT_X, topPos + CONTENT_Y, COLOR_DISABLED);
    }
}

/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.client.gui.page.tank;

import aaaminecraft.modern_fantasy.client.gui.page.IMFGuiPageRenderer;
import aaaminecraft.modern_fantasy.common.menus.MFMultiblockMenu;
import aaaminecraft.modern_fantasy.common.menus.gui.core.MFGuiTab;
import aaaminecraft.modern_fantasy.common.menus.gui.data.MFGuiIOState;
import aaaminecraft.modern_fantasy.common.menus.gui.data.tank.MFTankGroupGuiData;
import aaaminecraft.modern_fantasy.common.menus.gui.data.tank.MFTankGuiData;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.List;
import java.util.Optional;

public class TankStorageRenderer implements IMFGuiPageRenderer {

    private static final int CONTENT_X = 52;
    private static final int CONTENT_Y = 36;
    private static final int BAR_WIDTH = 170;
    private static final int BAR_HEIGHT = 12;

    private static final int TANK_ROW_HEIGHT = 56;
    private static final int IO_INDICATOR_SIZE = 8;

    /**
     * Tank一覧の表示領域。
     */
    private static final int LIST_START_Y = CONTENT_Y + 22;
    private static final int LIST_END_Y = 172;
    private static final int COLOR_TEXT = 0xFFFFFFFF;
    private static final int COLOR_SECONDARY = 0xFFAAAAAA;
    private static final int COLOR_BACKGROUND = 0xFF151C24;
    private static final int COLOR_FLUID = 0xFF36B9E9;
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
        MFTankGroupGuiData groupData = menu.getTankData(tab);

        if (groupData == null || groupData.isEmpty()) {
            renderUnavailable(graphics, font, leftPos, topPos);
            return;
        }

        int x = leftPos + CONTENT_X;
        int y = topPos + CONTENT_Y;
        renderTitle(graphics, font, x, y);
        int listTop = topPos + LIST_START_Y;
        int listBottom = topPos + LIST_END_Y;

        MFTankGuiData hoveredTank = null;
        int hoveredTankY = 0;

        /*
         * Tank一覧の描画範囲を制限する。
         */
        graphics.enableScissor(x, listTop, x + BAR_WIDTH, listBottom);

        try {
            int tankY = listTop - scrollOffset;
            for (MFTankGuiData tankData : groupData.tanks()) {
                renderTank(graphics, font, tankData, x, tankY);
                int accessY = tankY + 44;
                if (isInside(mouseX, mouseY, x, accessY, BAR_WIDTH, 12)) {
                    hoveredTank = tankData;
                    hoveredTankY = tankY;
                }

                tankY += TANK_ROW_HEIGHT;
            }
        } finally {
            graphics.disableScissor();
        }

        /*
         * TooltipはScissor解除後に描画する。
         */
        if (hoveredTank != null) {
            renderIOTooltip(graphics, font, hoveredTank, mouseX, mouseY);
        }
    }

    @Override
    public boolean isMouseOverScrollableArea(int mouseX, int mouseY, int leftPos, int topPos) {
        int x = leftPos + CONTENT_X;
        int y = topPos + LIST_START_Y;
        int height = LIST_END_Y - LIST_START_Y;

        return isInside(mouseX, mouseY, x, y, BAR_WIDTH, height);
    }

    @Override
    public int getMaxScrollOffset(MFMultiblockMenu menu, MFGuiTab tab) {
        MFTankGroupGuiData groupData = menu.getTankData(tab);
        if (groupData == null || groupData.isEmpty()) return 0;

        int contentHeight = groupData.tanks().size() * TANK_ROW_HEIGHT;
        int viewportHeight = LIST_END_Y - LIST_START_Y;

        return Math.max(0, contentHeight - viewportHeight);
    }

    private void renderTitle(GuiGraphics graphics, Font font, int x, int y) {
        graphics.drawString(font, Component.translatable("gui.modern_fantasy.tank_storage.title"), x, y, COLOR_TEXT);
    }

    private void renderTank(GuiGraphics graphics, Font font, MFTankGuiData data, int x, int y) {
        renderFluidName(graphics, font, data, x, y);
        renderTankBar(graphics, data, x, y + 14);
        renderTankAmount(graphics, font, data, x, y + 30);
        renderTankAccess(graphics, font, data, x, y + 44);
    }

    private void renderFluidName(GuiGraphics graphics, Font font, MFTankGuiData data, int x, int y) {
        ResourceLocation fluidId = data.fluidId();
        Fluid fluid = ForgeRegistries.FLUIDS.getValue(fluidId);
        Component fluidName;

        if (fluid == null) {
            fluidName = Component.literal(fluidId.toString());
        } else {
            fluidName = new FluidStack(fluid, data.amount()).getDisplayName();
        }

        graphics.drawString(font, fluidName, x, y, COLOR_TEXT);
    }

    private void renderTankBar(GuiGraphics graphics, MFTankGuiData data, int x, int y) {
        graphics.fill(x, y, x + BAR_WIDTH, y + BAR_HEIGHT, COLOR_BACKGROUND);
        int filledWidth = Math.round(BAR_WIDTH * data.getFillRatio());
        if (filledWidth > 0) graphics.fill(x, y, x + filledWidth, y + BAR_HEIGHT, COLOR_FLUID);

        graphics.renderOutline(x, y, BAR_WIDTH, BAR_HEIGHT, COLOR_SECONDARY);
    }

    private void renderTankAmount(GuiGraphics graphics, Font font, MFTankGuiData data, int x, int y) {
        String amount = String.format("%,d / %,d mB", data.amount(), data.capacity());
        graphics.drawString(font, amount, x, y, COLOR_TEXT);
    }

    private void renderTankAccess(GuiGraphics graphics, Font font, MFTankGuiData data, int x, int y) {
        MFGuiIOState state = data.getIOState();
        Component accessText = getIOComponent(state);
        int color = state == MFGuiIOState.DISABLED
                ? COLOR_DISABLED
                : COLOR_TEXT;

        renderIOIndicator(graphics, data, x, y);
        graphics.drawString(font, accessText, x + IO_INDICATOR_SIZE + 5, y, color);
    }

    private void renderIOIndicator(GuiGraphics graphics, MFTankGuiData data, int x, int y) {
        MFGuiIOState state = data.getIOState();
        int color = state == MFGuiIOState.DISABLED
                ? COLOR_DISABLED
                : COLOR_ACTIVE;

        graphics.fill(x, y + 3, x + IO_INDICATOR_SIZE, y + 3 + IO_INDICATOR_SIZE, color);
    }

    private void renderIOTooltip(GuiGraphics graphics, Font font, MFTankGuiData data, int mouseX, int mouseY) {
        Component title = getIOComponent(data.getIOState());
        Component tankId = Component.literal(data.tankId().toString());

        graphics.renderTooltip(font, List.of(title, tankId), Optional.empty(), mouseX, mouseY);
    }

    private Component getIOComponent(MFGuiIOState state) {
        return switch (state) {
            case DISABLED -> Component.translatable("gui.modern_fantasy.io.disabled");
            case INPUT -> Component.translatable("gui.modern_fantasy.io.input");
            case OUTPUT -> Component.translatable("gui.modern_fantasy.io.output");
            case INPUT_OUTPUT -> Component.translatable("gui.modern_fantasy.io.input_output");
        };
    }

    private boolean isInside(double mouseX, double mouseY, int x, int y, int width, int height) {
        return mouseX >= x
                && mouseX < x + width
                && mouseY >= y
                && mouseY < y + height;
    }

    private void renderUnavailable(GuiGraphics graphics, Font font, int leftPos, int topPos) {
        graphics.drawString(font, Component.translatable("gui.modern_fantasy.tank_storage.unavailable"), leftPos + CONTENT_X, topPos + CONTENT_Y, COLOR_DISABLED);
    }
}

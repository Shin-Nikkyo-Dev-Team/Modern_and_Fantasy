package aaaminecraft.modern_fantasy.client.gui.screen;

import aaaminecraft.modern_fantasy.client.gui.page.IMFGuiPageRenderer;
import aaaminecraft.modern_fantasy.client.gui.page.MFGuiPages;
import aaaminecraft.modern_fantasy.common.menus.gui.core.MFGuiTab;
import aaaminecraft.modern_fantasy.common.menus.MFMultiblockMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

import java.util.List;

public class MFGuiScreen extends AbstractContainerScreen<MFMultiblockMenu> {

    private static final int TAB_SIZE = 24;
    private static final int TAB_GAP = 2;
    private static final int TAB_START_X = 8;
    private static final int TAB_START_Y = 28;
    private MFGuiTab selectedTab;

    public MFGuiScreen(MFMultiblockMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);

        this.imageWidth = 256;
        this.imageHeight = 180;
        this.inventoryLabelY = this.imageHeight + 100;
        this.titleLabelY = 10;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {

        updateSelectedTab();

        int left = this.leftPos;
        int top = this.topPos;

        // MainPanel
        graphics.fill(left, top, left + imageWidth, top + imageHeight, 0xFF202832);
        //Header
        graphics.fill(left, top, left + imageWidth, top + 24, 0xFF151C24);
        // Tab Background
        graphics.fill(left + 42, top + 26, left + imageWidth - 8, top + imageHeight - 8, 0xFF303B47);

        renderTabs(graphics, mouseX, mouseY);
        renderPage(graphics, mouseX, mouseY, partialTick);
    }

    private void renderTabs(GuiGraphics graphics, int mouseX, int mouseY){

        List<MFGuiTab> tabs = menu.getTabs();
        for (int i = 0; i < tabs.size(); i++){

            MFGuiTab tab = tabs.get(i);

            int x = leftPos + TAB_START_X;
            int y = topPos + TAB_START_Y + i * (TAB_SIZE + TAB_GAP);

            boolean selected = selectedTab != null && selectedTab.hasSameIdentity(tab);
            boolean hovered = mouseX >= x && mouseX < x + TAB_SIZE && mouseY >= y && mouseY < y + TAB_SIZE;
            int backgroundColor;

            if (selected) {
                backgroundColor = 0xFF52677C;
            } else if (hovered) {
                backgroundColor = 0xFF40505F;
            } else {
                backgroundColor = 0xFF29333E;
            }

            graphics.fill(x, y, x + TAB_SIZE, y + TAB_SIZE, backgroundColor);
            renderTabIcon(graphics, tab, x + 4, y + 4);
        }
    }

    private void renderTabIcon(GuiGraphics graphics, MFGuiTab tab, int x, int y) {

        ResourceLocation icon = tab.descriptor().icon();
        graphics.blit(icon, x, y, 0, 0, 16, 16, 16, 16);
    }

    protected void renderPage(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {

        if (selectedTab == null) {
            graphics.drawString(font, Component.translatable("gui.modern_fantasy.no_tabs"), leftPos + 52, topPos + 38, 0xFFFFFFFF);
            return;
        }

        ResourceLocation pageType = selectedTab.descriptor().type();
        IMFGuiPageRenderer renderer = MFGuiPages.REGISTER.get(pageType);

        if (renderer == null) {

            graphics.drawString(font, Component.translatable("gui.modern_fantasy.unknown_page"), leftPos + 52, topPos + 36, 0xFFFF5555);
            graphics.drawString(font, pageType.toString(), leftPos + 52, topPos + 48, 0xFFAAAAAA);

            return;
        }

        renderer.renderer(
                graphics,
                font,
                menu,
                selectedTab,
                mouseX,
                mouseY,
                partialTick,
                leftPos,
                topPos
        );
    }

    private void updateSelectedTab() {

        List<MFGuiTab> tabs = menu.getTabs();
        if (tabs.isEmpty()) {

            selectedTab = null;
            return;
        }

        if (selectedTab != null){
            for (MFGuiTab tab : tabs){
                if (selectedTab.hasSameIdentity(tab)) {
                    selectedTab = tab;
                    return;
                }
            }
        }

        selectedTab = tabs.get(0);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {

        if (button == 0) {
            List<MFGuiTab> tabs = menu.getTabs();
            for (int i = 0; i < tabs.size(); i++){

                int x = leftPos + TAB_START_X;
                int y = topPos + TAB_START_Y + i * (TAB_SIZE + TAB_GAP);

                boolean inside = mouseX >= x && mouseX < x + TAB_SIZE && mouseY >= y && mouseY < y + TAB_SIZE;
                if (inside) {
                    selectedTab = tabs.get(i);
                    return true;
                }
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        // Labels are rendered in renderBg.
    }
}

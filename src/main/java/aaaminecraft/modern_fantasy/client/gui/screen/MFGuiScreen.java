/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.client.gui.screen;

import aaaminecraft.modern_fantasy.client.gui.page.IMFGuiPageRenderer;
import aaaminecraft.modern_fantasy.client.gui.page.MFGuiPages;
import aaaminecraft.modern_fantasy.common.menus.MFMultiblockMenu;
import aaaminecraft.modern_fantasy.common.menus.gui.core.MFGuiMember;
import aaaminecraft.modern_fantasy.common.menus.gui.core.MFGuiTab;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class MFGuiScreen extends AbstractContainerScreen<MFMultiblockMenu> {

    private static final int MEMBER_WIDTH = 28;
    private static final int MEMBER_HEIGHT = 28;
    private static final int MEMBER_GAP = 2;
    private static final int MEMBER_START_X = 8;
    private static final int MEMBER_START_Y = 30;
    private static final int PAGE_SIZE = 24;
    private static final int PAGE_GAP = 2;
    private static final int PAGE_START_X = 46;
    private static final int PAGE_START_Y = 30;

    private MFGuiMember selectedMember;
    private MFGuiTab selectedTab;
    private int scrollOffset = 0;
    private static final int SCROLL_STEP = 18;

    public MFGuiScreen(MFMultiblockMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);

        this.imageWidth = 256;
        this.imageHeight = 180;
        this.inventoryLabelY = this.imageHeight + 100;
        this.titleLabelY = 10;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {

        updateSelection();
        int left = this.leftPos;
        int top = this.topPos;

        // Main panel
        graphics.fill(left, top, left + imageWidth, top + imageHeight, 0xFF202832);
        // Header
        graphics.fill(left, top, left + imageWidth, top + 24, 0xFF151C24);
        // Member panel
        graphics.fill(left + 4, top + 26, left + 40, top + imageHeight - 8, 0xFF29333E);
        // Page panel
        graphics.fill(left + 42, top + 26, left + imageWidth - 8, top + imageHeight - 8, 0xFF303B47);

        renderMembers(graphics, mouseX, mouseY);
        renderMemberHeader(graphics);
        renderPageTabs(graphics, mouseX, mouseY);
        renderPage(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderHoverTooltip(graphics, mouseX, mouseY);
    }

    /**
     * Render tooltip for the hovered GUI element.<br>
     * ホバー中のGUI要素に対するツールチップを描画する。
     *
     * @param graphics GUI rendering context / GUI描画コンテキスト
     * @param mouseX Mouse X coordinate / マウスX座標
     * @param mouseY Mouse Y coordinate / マウスY座標
     */
    private void renderHoverTooltip(GuiGraphics graphics, int mouseX, int mouseY) {
        Component tooltip = getHoveredTooltip(mouseX, mouseY);
        if (tooltip != null) graphics.renderTooltip(this.font, tooltip, mouseX, mouseY);
    }

    /**
     * BlockMember一覧を描画する。
     */
    private void renderMembers(GuiGraphics graphics, int mouseX, int mouseY) {

        List<MFGuiMember> members = menu.getGuiMembers();
        for (int i = 0; i < members.size(); i++) {

            MFGuiMember member = members.get(i);
            int x = leftPos + MEMBER_START_X;
            int y = topPos + MEMBER_START_Y + i * (MEMBER_HEIGHT + MEMBER_GAP);

            boolean selected = selectedMember != null && selectedMember.hasSameIdentity(member);
            boolean hovered = isInside(mouseX, mouseY, x, y, MEMBER_WIDTH, MEMBER_HEIGHT);
            int color = selected ? 0xFF52677C : hovered
                    ? 0xFF40505F : 0xFF202832;

            graphics.fill(x, y, x + MEMBER_WIDTH, y + MEMBER_HEIGHT, color);
            graphics.blit(member.icon(), x + 6, y + 6, 0, 0, 16, 16, 16, 16);
        }
    }

    /**
     * 選択中のBlockMember名を描画する。
     */
    private void renderMemberHeader(GuiGraphics graphics) {

        if (selectedMember == null) {
            graphics.drawString(font, Component.translatable("gui.modern_fantasy.no_members"), leftPos + 48, topPos + 8, 0xFFFFFFFF);
            return;
        }

        graphics.drawString(font, selectedMember.title(), leftPos + 48, topPos + 8, 0xFFFFFFFF);
    }

    /**
     * 選択中のBlockMemberに所属するページタブを描画する。
     */
    private void renderPageTabs(GuiGraphics graphics, int mouseX, int mouseY) {

        List<MFGuiTab> tabs = getSelectedMemberTabs();
        for (int i = 0; i < tabs.size(); i++) {

            MFGuiTab tab = tabs.get(i);
            int x = leftPos + PAGE_START_X + i * (PAGE_SIZE + PAGE_GAP);
            int y = topPos + PAGE_START_Y;
            boolean selected = selectedTab != null && selectedTab.hasSameIdentity(tab);
            boolean hovered = isInside(mouseX, mouseY, x, y, PAGE_SIZE, PAGE_SIZE);
            int color = selected ? 0xFF52677C : hovered
                    ? 0xFF40505F : 0xFF29333E;

            graphics.fill(x, y, x + PAGE_SIZE, y + PAGE_SIZE, color);
            graphics.blit(tab.descriptor().icon(), x + 4, y + 4, 0, 0, 16, 16, 16, 16);
        }
    }

    /**
     * 選択中のBlockMemberに所属するタブ一覧を取得する。
     */
    private List<MFGuiTab> getSelectedMemberTabs() {

        if (selectedMember == null) return List.of();
        List<MFGuiTab> result = new ArrayList<>();
        for (MFGuiTab tab : menu.getTabs()) {
            if (tab.pos().equals(selectedMember.pos())) result.add(tab);
        }

        return result;
    }

    /**
     * 選択中のページを描画する。
     */
    private void renderPage(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {

        if (selectedMember == null) {
            drawMessage(graphics, "gui.modern_fantasy.no_members", 0xFFFFFFFF);
            return;
        }

        if (selectedTab == null) {
            drawMessage(graphics, "gui.modern_fantasy.no_tabs", 0xFFFFFFFF);
            return;
        }

        ResourceLocation pageType = selectedTab.descriptor().type();
        IMFGuiPageRenderer renderer = MFGuiPages.REGISTER.get(pageType);

        if (renderer == null) {

            graphics.drawString(font, Component.translatable("gui.modern_fantasy.unknown_page"), leftPos + 50, topPos + 66, 0xFFFF5555);
            graphics.drawString(font, pageType.toString(), leftPos + 50, topPos + 78, 0xFFAAAAAA);
            return;
        }

        renderer.renderer(graphics, font, menu, selectedTab, mouseX, mouseY, partialTick, leftPos, topPos, scrollOffset);
    }

    private void drawMessage(GuiGraphics graphics, String translationKey, int color) {
        graphics.drawString(font, Component.translatable(translationKey), leftPos + 50, topPos + 66, color);
    }

    /**
     * MemberとTabの選択状態を最新の同期情報に合わせる。
     */
    private void updateSelection() {

        MFGuiMember previousMember = selectedMember;
        MFGuiTab previousTab = selectedTab;

        List<MFGuiMember> members = menu.getGuiMembers();
        if (members.isEmpty()) {
            selectedMember = null;
            selectedTab = null;
            scrollOffset = 0;
            return;
        }

        boolean memberExists = false;
        if (selectedMember != null) {
            for (MFGuiMember member : members) {
                if (selectedMember.hasSameIdentity(member)) {
                    selectedMember = member;
                    memberExists = true;
                    break;
                }
            }
        }

        if (!memberExists) {
            selectedMember = members.get(0);
            selectedTab = null;
        }

        List<MFGuiTab> tabs = getSelectedMemberTabs();
        if (tabs.isEmpty()) {
            selectedTab = null;
            return;
        }

        boolean tabExists = false;
        if (selectedTab != null) {
            for (MFGuiTab tab : tabs) {
                if (selectedTab.hasSameIdentity(tab)) {
                    selectedTab = tab;
                    tabExists = true;
                    break;
                }
            }
        }

        if (!tabExists) {
            selectedTab = tabs.get(0);
        }

        boolean memberChanged = previousMember == null
                || selectedMember == null
                || !previousMember.hasSameIdentity(selectedMember);

        boolean tabChanged = previousTab == null
                || selectedTab == null
                || !previousTab.hasSameIdentity(selectedTab);

        if (memberChanged || tabChanged) scrollOffset = 0;

    }

    /**
     * 指定領域内にマウスが存在するか判定する。
     */
    private boolean isInside(double mouseX, double mouseY, int x, int y, int width, int height) {
        return mouseX >= x && mouseX < x + width && mouseY >= y && mouseY < y + height;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {

        if (button == 0) {

            // BlockMember selection
            List<MFGuiMember> members = menu.getGuiMembers();
            for (int i = 0; i < members.size(); i++) {
                int x = leftPos + MEMBER_START_X;
                int y = topPos + MEMBER_START_Y + i * (MEMBER_HEIGHT + MEMBER_GAP);
                if (isInside(mouseX, mouseY, x, y, MEMBER_WIDTH, MEMBER_HEIGHT)) {

                    MFGuiMember member = members.get(i);
                    if (selectedMember == null || !selectedMember.hasSameIdentity(member)) {
                        selectedMember = member;
                        selectedTab = null;
                        scrollOffset = 0;
                    }

                    return true;
                }
            }

            // Page selection
            List<MFGuiTab> tabs = getSelectedMemberTabs();
            for (int i = 0; i < tabs.size(); i++) {
                int x = leftPos + PAGE_START_X + i * (PAGE_SIZE + PAGE_GAP);
                int y = topPos + PAGE_START_Y;
                if (isInside(mouseX, mouseY, x, y, PAGE_SIZE, PAGE_SIZE)) {

                    MFGuiTab newTab = tabs.get(i);
                    if (selectedTab == null || !selectedTab.hasSameIdentity(newTab)) {
                        selectedTab = newTab;
                        scrollOffset = 0;
                    }

                    return true;
                }
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    /**
     * Handle mouse wheel scrolling for the selected GUI page.
     * 選択中のGUIページに対するマウスホイール操作を処理する。
     *
     * @param mouseX Mouse X coordinate / マウスX座標
     * @param mouseY Mouse Y coordinate / マウスY座標
     * @param delta Scroll wheel delta / スクロール量
     * @return Whether the event was consumed / イベントを処理したか
     */
    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double delta) {
        if (selectedTab == null) return super.mouseScrolled(mouseX, mouseY, delta);

        ResourceLocation pageType = selectedTab.descriptor().type();
        IMFGuiPageRenderer renderer = MFGuiPages.REGISTER.get(pageType);
        if (renderer == null) return super.mouseScrolled(mouseX, mouseY, delta);

        boolean insideScrollArea = renderer.isMouseOverScrollableArea((int) mouseX, (int) mouseY, leftPos, topPos);
        if (!insideScrollArea) return super.mouseScrolled(mouseX, mouseY, delta);

        int maxScrollOffset = renderer.getMaxScrollOffset(menu, selectedTab);
        if (maxScrollOffset <= 0) return super.mouseScrolled(mouseX, mouseY, delta);

        int scrollAmount = (int) Math.round(delta * SCROLL_STEP);
        if (scrollAmount == 0) return true;

        scrollOffset = Math.max(0, Math.min(maxScrollOffset, scrollOffset - scrollAmount));
        return true;
    }

    /**
     * Get tooltip of the hovered GUI element.<br>
     * ホバー中のGUI要素のツールチップを取得する。
     *
     * @param mouseX Mouse X coordinate / マウスX座標
     * @param mouseY Mouse Y coordinate / マウスY座標
     * @return Tooltip component, or null if none / ツールチップ。存在しない場合はnull
     */
    @Nullable
    private Component getHoveredTooltip(int mouseX, int mouseY) {

        // BlockMember tooltip
        List<MFGuiMember> members = menu.getGuiMembers();

        for (int i = 0; i < members.size(); i++) {

            int x = leftPos + MEMBER_START_X;
            int y = topPos + MEMBER_START_Y + i * (MEMBER_HEIGHT + MEMBER_GAP);
            if (isInside(mouseX, mouseY, x, y, MEMBER_WIDTH, MEMBER_HEIGHT)) return members.get(i).title();
        }

        // GUI Page tooltip
        List<MFGuiTab> tabs = getSelectedMemberTabs();
        for (int i = 0; i < tabs.size(); i++) {

            int x = leftPos + PAGE_START_X + i * (PAGE_SIZE + PAGE_GAP);
            int y = topPos + PAGE_START_Y;
            if (isInside(mouseX, mouseY, x, y, PAGE_SIZE, PAGE_SIZE)) return tabs.get(i).descriptor().title();
        }

        return null;
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        // Labels are rendered in renderBg.
    }
}
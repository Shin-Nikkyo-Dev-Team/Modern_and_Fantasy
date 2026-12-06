package aaaminecraft.modern_fantasy.libs.gui_framework.core;

import aaaminecraft.modern_fantasy.libs.gui_framework.event.MFGuiEvent;
import aaaminecraft.modern_fantasy.libs.gui_framework.event.MFGuiEventHandler;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;

import java.util.Objects;

/**
 * MOD独自のコンテナGUI画面の基底クラス。
 *
 * <p>
 *     Minecraft標準のAbstractContainerScreenと
 *     MOD独自のGUいフレームワークを接続する。
 * </p>
 *
 * <p>
 *     GUIのサイズはMFGuiDefinitionから取得し、
 *     GUIの描画はMFGuiRendererに委譲する。
 * </p>
 *
 * <p>
 *     スロットやアイテムの描画、クリック処理などは
 *     Minecraft標準のコンテナ画面機能を利用する。
 * </p>
 *
 * @param <T> 使用するコンテナメニューの型
 */
public abstract class MFAbstractContainerScreen<T extends AbstractContainerMenu>
        extends AbstractContainerScreen<T> {

    /**
     * GUI定義。
     */
    protected final MFGuiDefinition guiDefinition;

    /**
     * GUI描画管理クラス。
     */
    protected final MFGuiRenderer guiRenderer;

    /**
     * GUiイベント管理クラス。
     */
    protected final MFGuiEventHandler handler;

    /**
     * GUI設定と描画管理クラスを指定して画面を生成する。
     *
     * @param menu コンテナメニュー
     * @param playerInv プレイヤーインベントリ
     * @param title 画面タイトル
     * @param definition GUI定義
     */
    protected MFAbstractContainerScreen(
            T menu,
            Inventory playerInv,
            Component title,
            MFGuiDefinition definition
    ) {
        super(menu, playerInv, title);
        this.guiDefinition = Objects.requireNonNull(
                definition,
                "GUI definition cannot be null."
        );

        this.guiRenderer = new MFGuiRenderer();
        this.handler = new MFGuiEventHandler();

        // GUI定義に基づいて画面サイズを設定する。
        this.imageWidth = guiDefinition.getWidth();
        this.imageHeight = guiDefinition.getHeight();
    }

    /**
     * GUI背景とGUIコンポーネントを描画する。
     *
     * <p>
     *     画面中央にGUIを配置し、その領域を描画コンテキストとして
     *     MFGuiRendererに渡す。
     * </p>
     *
     * @param graphics Minecraftの描画コンテキスト
     * @param partialTick 部分tick値
     * @param mouseX マウスのX座標
     * @param mouseY マウスのY座標
     */
    @Override
    protected void renderBg(
            GuiGraphics graphics,
            float partialTick,
            int mouseX,
            int mouseY
    ) {
        guiRenderer.render(
                guiDefinition,
                createGuiContext(
                        graphics,
                        mouseX,
                        mouseY,
                        partialTick
                )
        );
    }

    /**
     * GUI全体を描画する。
     *
     * <p>
     *     基底クラスによる通常の画面描画を実行した後、
     *     GUIコンポーネントのツールチップを描画する。
     * </p>
     *
     * @param guiGraphics 描画コンテキスト
     * @param mouseX マウスのX座標
     * @param mouseY マウスのY座標
     * @param partialTick Tick間の補間値
     */
    @Override
    public void render(
            GuiGraphics guiGraphics,
            int mouseX,
            int mouseY,
            float partialTick
    ) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);

        handler.getTooltipManager().getVisibleTooltip()
                .ifPresent(tooltip -> guiGraphics
                        .renderComponentTooltip(
                                Minecraft.getInstance().font,
                                tooltip.lines(),
                                mouseX,
                                mouseY
                        )
                );
    }

    /**
     * GUIコンポーネントの更新処理を実行する。
     * Minecraftの画面更新処理から呼び出され、
     * 表示中のGUIコンポーネントへ更新処理を伝える。
     */
    @Override
    protected void containerTick() {
        super.containerTick();

        for (var component : guiDefinition.getComponents()) {
            if (!component.isVisible()) continue;
            component.tick(1.0F);
        }

        handler.getTooltipManager().tick();
    }

    /**
     * マウスクリックイベントを処理する。
     *
     * <p>
     *     MOD独自のGUIコンポーネントがイベントを処理しなかった場合は、
     *     Minecraft標準のコンテナ画面に処理を引き継ぐ。
     * </p>
     * @param mouseX マウスのX座標
     * @param mouseY マウスのY座標
     * @param button マウスボタン番号
     * @return イベントが処理された場合true
     */
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        MFGuiEvent event = MFGuiEvent.mouseClicked(
                mouseX,
                mouseY,
                button,
                0
        );

        if (handler.handle(
                guiDefinition,
                createGuiContext(null, mouseX, mouseY, 0.0F),
                event
        )) {
            return true;
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    /**
     * マウス解放イベントを処理する。
     *
     * @param mouseX マウスのX座標
     * @param mouseY マウスのY座標
     * @param button マウスボタン番号
     * @return イベントが処理された場合true
     */
    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        MFGuiEvent event = MFGuiEvent.mouseReleased(
                mouseX,
                mouseY,
                button,
                0
        );

        if (handler.handle(
                guiDefinition,
                createGuiContext(null, mouseX, mouseY, 0.0F),
                event
        )) return true;

        return super.mouseReleased(mouseX, mouseY, button);
    }

    /**
     * マウス移動イベントを処理する。
     *
     * @param mouseX マウスのX座標
     * @param mouseY マウスのY座標
     */
    @Override
    public void mouseMoved(double mouseX, double mouseY) {
        MFGuiEvent event = MFGuiEvent.mouseMoved(
                mouseX,
                mouseY
        );

        handler.handle(
                guiDefinition,
                createGuiContext(null, mouseX, mouseY, 0.0F),
                event
        );

        super.mouseMoved(mouseX, mouseY);
    }

    /**
     * マウスホイールのスクロールイベントを処理する。
     *
     * @param mouseX マウスのX座標
     * @param mouseY マウスのY座標
     * @param delta スクロール量
     * @return イベントが処理された場合はtrue
     */
    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double delta) {
        MFGuiEvent event = MFGuiEvent.mouseScrolled(
                mouseX,
                mouseY,
                0.0,
                delta
        );

        MFGuiContext context = createGuiContext(null, mouseX, mouseY, 0.0F);
        if (handler.handle(guiDefinition, context, event)) return true;


        return super.mouseScrolled(mouseX, mouseY, delta);
    }

    /**
     * キー押下イベントを処理する。
     *
     * @param keyCode キーコード
     * @param scanCode スキャンコード
     * @param modifiers 修飾キー情報
     * @return イベントが処理された場合true
     */
    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        MFGuiEvent event = MFGuiEvent.keyPressed(
                keyCode,
                scanCode,
                modifiers
        );

        if (handler.handle(
                guiDefinition,
                createGuiContext(null, 0.0, 0.0, 0.0F),
                event
        )) return true;

        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    /**
     * キー解放イベントを処理する。
     *
     * @param keyCode キーコード
     * @param scanCode スキャンコード
     * @param modifiers 修飾キー情報
     * @return イベントが処理された場合はtrue
     */
    @Override
    public boolean keyReleased(int keyCode, int scanCode, int modifiers) {
        MFGuiEvent event = MFGuiEvent.keyReleased(
                keyCode,
                scanCode,
                modifiers
        );

        MFGuiContext context = createGuiContext(null, 0.0, 0.0, 0.0F);
        if (handler.handle(guiDefinition, context, event)) return true;

        return super.keyReleased(keyCode, scanCode, modifiers);
    }

    /**
     * 文字入力イベントを処理する。
     *
     * @param codePoint 入力された文字
     * @param modifiers 修飾キー情報
     * @return イベントが処理された場合はtrue
     */
    @Override
    public boolean charTyped(char codePoint, int modifiers) {
        MFGuiEvent event = MFGuiEvent.charTyped(
                codePoint,
                modifiers
        );

        MFGuiContext context = createGuiContext(null, 0.0, 0.0, 0.0F);
        if (handler.handle(guiDefinition, context, event)) return true;

        return super.charTyped(codePoint, modifiers);
    }

    /**
     * GUI定義を取得する。
     *
     * @return GUI定義
     */
    public MFGuiDefinition getGuiDefinition() {
        return guiDefinition;
    }

    /**
     * GUI描画管理クラスを取得する。
     *
     * @return GUI描画管理クラス
     */
    protected MFGuiRenderer getGuiRenderer() {
        return guiRenderer;
    }

    /**
     * GUIイベント管理クラスを取得する。
     *
     * @return GUiイベント管理クラス
     */
    protected MFGuiEventHandler getGuiEventHandler() {
        return handler;
    }

    /**
     * GUI描画・入力用のコンテキストを生成する。
     *
     * <p>
     *     graphicsがnullの場合は入力処理用コンテキストとして扱う。
     *     入力処理ではコンポーネント側から描画APIを呼び出さないこと。
     * </p>
     *
     * @param graphics Minecraftの描画コンテキスト
     * @param mouseX マウスのX座標
     * @param mouseY マウスのY座標
     * @param partialTick 部分tick値
     * @return GUIコンテキスト
     */
    private MFGuiContext createGuiContext(
            GuiGraphics graphics,
            double mouseX,
            double mouseY,
            float partialTick
    ) {
        return new MFGuiContext(
                graphics,
                mouseX,
                mouseY,
                partialTick,
                new MFGuiContext.Bounds(
                        leftPos,
                        topPos,
                        imageWidth,
                        imageHeight
                )
        );
    }
}

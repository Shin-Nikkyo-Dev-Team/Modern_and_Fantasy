package aaaminecraft.modern_fantasy.screen.core;

import aaaminecraft.modern_fantasy.screen.layout.MFGuiContext;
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
        MFGuiContext context = new MFGuiContext(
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

        guiRenderer.render(guiDefinition, context);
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
}

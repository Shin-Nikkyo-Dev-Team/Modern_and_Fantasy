package aaaminecraft.modern_fantasy.libs.gui_framework.core;

import aaaminecraft.modern_fantasy.libs.gui_framework.component.MFGuiComponent;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiContext;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiLayout;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import java.util.Comparator;
import java.util.Objects;

/**
 * GUI定義に基づいてGUI全体の描画を管理するクラス。
 *
 * <p>
 *     GUi背景の描画、コンポーネントの配置解決、
 *     描画順序の管理を担当する。
 * </p>
 *
 * <p>
 *     GUIコンポーネントの内部描画処理や
 *     機械データ・ゲームロジックの管理は行わない。
 * </p>
 *
 * <p>
 *     描画順序はコンポーネントのlayer値によって決定する。
 *     layer値が小さいコンポーネントから先に描画される。
 * </p>
 */
public final class MFGuiRenderer {

    /**
     * GUI定義に従ってGUIを描画する。
     *
     * <p>
     * 描画処理は以下の順序で実行される。
     * </p>
     *
     * <ol>
     *     <li>GUI背景の描画</li>
     *     <li>コンポーネントの描画順序の決定</li>
     *     <li>コンポーネントごとの配置領域の解決</li>
     *     <li>各コンポーネントの描画</li>
     * </ol>
     *
     * @param definition GUI定義
     * @param context 描画コンテキスト
     */
    public void render(
            MFGuiDefinition definition,
            MFGuiContext context
    ) {
        Objects.requireNonNull(definition, "Definition cannot be null.");
        Objects.requireNonNull(context, "Context cannot be null.");

        // GUI全体の描画領域を取得する。
        MFGuiContext.Bounds parentBounds = context.parentBounds();

        // GUI背景を描画する。
        renderBackground(definition, context.graphics(), parentBounds);

        // layer順にコンポーネントを描画する。
        definition.getComponents().stream()
                .filter(MFGuiComponent::isVisible)
                .sorted(Comparator.comparingInt(MFGuiComponent::getLayer))
                .forEach(component -> renderComponent(
                        component,
                        context,
                        parentBounds
                ));
    }

    /**
     * GUI背景テクスチャを描画する。
     *
     * <p>
     * 背景テクスチャが設定されていない場合は何も描画しない。
     * </p>
     *
     * @param definition GUI定義
     * @param graphics Minecraftの描画コンテキスト
     * @param bounds GUI全体の描画領域
     */
    private void renderBackground(
            MFGuiDefinition definition,
            GuiGraphics graphics,
            MFGuiContext.Bounds bounds
    ) {
        ResourceLocation background = definition.getBackground();
        if (background == null) return;

        int x = Mth.floor(bounds.x());
        int y = Mth.floor(bounds.y());
        int width = Mth.ceil(bounds.width());
        int height = Mth.ceil(bounds.height());

        if (width <= 0 || height <= 0) return;

        graphics.blit(background, x, y, 0.0F, 0.0F,
                width, height, definition.getWidth(), definition.getHeight()
        );
    }

    /**
     * GUIコンポーネントを描画する。
     *
     * <p>
     * コンポーネントの配置情報をGUI全体の領域を基準に解決し、
     * 解決済みの領域を持つ描画コンテキストを生成する。
     * </p>
     *
     * @param component 描画対象コンポーネント
     * @param context 元の描画コンテキスト
     * @param parentBounds GUI全体の描画領域
     */
    private void renderComponent(
            MFGuiComponent component,
            MFGuiContext context,
            MFGuiContext.Bounds parentBounds
    ) {
        MFGuiLayout.ResolvedLayout resolved =
                component.getLayout().resolved(
                        parentBounds.x(),
                        parentBounds.y(),
                        parentBounds.width(),
                        parentBounds.height()
                );

        // 解決済み配置をコンポーネント用コンテキストに反映する。
        MFGuiContext componentContext = context.withParentBounds(
                new MFGuiContext.Bounds(
                        resolved.x(),
                        resolved.y(),
                        resolved.width(),
                        resolved.height()
                )
        );

        component.render(componentContext);
    }
}

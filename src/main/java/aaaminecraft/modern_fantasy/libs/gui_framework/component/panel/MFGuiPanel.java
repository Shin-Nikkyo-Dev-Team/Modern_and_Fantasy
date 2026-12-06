package aaaminecraft.modern_fantasy.libs.gui_framework.component.panel;

import aaaminecraft.modern_fantasy.libs.gui_framework.component.MFGuiComponent;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiContext;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiLayout;

import java.util.Objects;

/**
 * GUI上に背景パネルを描画するコンポーネント。
 *
 * <p>背景色と枠線を設定でき、GUIの区画や装飾領域として使用する。</p>
 * <p>このクラスは描画のみを担当し、子コンポーネントの管理は行わない。</p>
 */
public class MFGuiPanel extends MFGuiComponent {

    /**
     * パネルの背景色(ARGB形式)
     */
    private int backgroundColor;

    /**
     * パネルの枠線色(ARGB形式)
     */
    private int borderColor;

    /**
     * 枠線の太さ(ピクセル)
     */
    private int borderThickness;

    /**
     * パネルを生成する。
     *
     * @param id コンポーネントID
     * @param layout パネルのレイアウト
     * @param backgroundColor 背景色(ARGB形式)
     */
    public MFGuiPanel(
            String id,
            MFGuiLayout layout,
            int backgroundColor
    ) {
        this(id, layout, backgroundColor, 0xFF000000, 0);
    }

    /**
     * パネルを生成する。
     *
     * @param id コンポーネントID
     * @param layout パネルのレイアウト
     * @param backgroundColor 背景色(ARGB形式)
     * @param borderColor 枠線色(ARGB形式)
     * @param borderThickness 枠線の大きさ
     */
    public MFGuiPanel(
            String id,
            MFGuiLayout layout,
            int backgroundColor,
            int borderColor,
            int borderThickness
    ) {
        super(id, Objects.requireNonNull(layout, "layout must not be null."));

        if (borderThickness < 0)
            throw new IllegalArgumentException("Border thickness must not be negative.");

        this.backgroundColor = backgroundColor;
        this.borderColor = borderColor;
        this.borderThickness = borderThickness;
    }

    /**
     * パネルを描画する。
     *
     * @param context 描画コンテキスト
     */
    @Override
    public void render(MFGuiContext context) {
        Objects.requireNonNull(context, "context must not be null.");
        if (context.graphics() == null) return;

        MFGuiContext.Bounds parent = context.parentBounds();

        MFGuiLayout.ResolvedLayout bounds = getLayout().resolved(
                parent.x(),
                parent.y(),
                parent.width(),
                parent.height()
        );

        int x = (int) Math.floor(bounds.x());
        int y = (int) Math.floor(bounds.y());
        int width = (int) Math.floor(bounds.width());
        int height = (int) Math.floor(bounds.height());

        if (width <= 0 || height <= 0) return;

        // 背景を描画する。
        context.graphics().fill(
                x,
                y,
                x + width,
                y + height,
                backgroundColor
        );

        // 枠線を描画する。
        if (borderThickness > 0){
            int thickness = Math.min(
                    borderThickness,
                    Math.min(width, height)
            );

            // 上辺
            context.graphics().fill(
                    x,
                    y,
                    x + width,
                    y + thickness,
                    borderColor
            );

            // 下辺
            context.graphics().fill(
                    x,
                    y + height - thickness,
                    x + width,
                    y + height,
                    borderColor
            );

            // 左辺
            context.graphics().fill(
                    x,
                    y + thickness,
                    x + thickness,
                    y + height - thickness,
                    borderColor
            );

            // 右辺
            context.graphics().fill(
                    x + width - thickness,
                    y + thickness,
                    x + width,
                    y + height - thickness,
                    borderColor
            );
        }
    }
}

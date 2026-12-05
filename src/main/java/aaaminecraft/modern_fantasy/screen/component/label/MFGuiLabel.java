package aaaminecraft.modern_fantasy.screen.component.label;

import aaaminecraft.modern_fantasy.screen.component.MFGuiComponent;
import aaaminecraft.modern_fantasy.screen.layout.MFGuiContext;
import aaaminecraft.modern_fantasy.screen.layout.MFGuiLayout;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.Font;

import java.util.Objects;

/**
 * GUi上に文字列を表示するコンポーネント。
 *
 * <p>
 *     MinecraftのComponentを利用することで、通常の文字列だけでなく、
 *     翻訳キーや装飾付きコンテキストにも対応。
 * </p>
 *
 * <p>文字の配置はコンポーネント領域を基準に計算する。</p>
 */
public class MFGuiLabel extends MFGuiComponent {

    /**
     * 表示するテキスト。
     */
    private Component text;

    /**
     * 文字色(ARGB形式)
     */
    private int color;

    /**
     * 水平方向の文字配列
     */
    private Alignment alignment;

    /**
     * 文字の影を有効にするか
     */
    private boolean shadow;

    /**
     * 文字配列方式
     */
    public enum Alignment {
        LEFT,
        CENTER,
        RIGHT
    }

    /**
     * ラベルを生成する。
     *
     * @param id コンポーネントID
     * @param layout Layout
     * @param text 表示テキスト
     */
    public MFGuiLabel(
            String id,
            MFGuiLayout layout,
            Component text
    ) {
        this(id, layout, text, 0xFFFFFFFF, Alignment.LEFT, false);
    }

    /**
     * ラベルを生成する。
     *
     * @param id コンポーネントID
     * @param layout レイアウト
     * @param text 表示テキスト
     * @param color 文字色(ARGB形式)
     * @param alignment 水平方向の配置
     * @param shadow 文字の影を有効にするか
     */
    public MFGuiLabel(
            String id,
            MFGuiLayout layout,
            Component text,
            int color,
            Alignment alignment,
            boolean shadow
    ) {
        super(id, Objects.requireNonNull(layout, "layout must not be null."));

        this.text = Objects.requireNonNull(text, "text must not be null.");
        this.color = color;
        this.alignment = Objects.requireNonNull(alignment, "alignment must not be null.");
        this.shadow = shadow;
    }

    /**
     * ラベルを描画する。
     *
     * @param context 描画コンテキスト
     */
    @Override
    public void render(MFGuiContext context) {
        Objects.requireNonNull(context, "context must not be null.");

        if (context.graphics() == null) return;

        Font font = Minecraft.getInstance().font;
        MFGuiContext.Bounds parent = context.parentBounds();

        MFGuiLayout.ResolvedLayout bounds = getLayout().resolved(
                parent.x(),
                parent.y(),
                parent.width(),
                parent.height()
        );

        int textWidth = font.width(text);

        double drawX = switch (alignment) {
            case LEFT -> bounds.x();
            case CENTER -> bounds.x() + (bounds.width() - textWidth) / 2.0;
            case RIGHT -> bounds.x() + bounds.width() - textWidth;
        };

        double drawY = bounds.y() + (bounds.height() - font.lineHeight) / 2.0;

        context.graphics().drawString(
                font,
                text,
                (int) Math.round(drawX),
                (int) Math.round(drawY),
                color,
                shadow
        );
    }

    public Component getText() {
        return text;
    }

    public void setText(Component text) {
        this.text = Objects.requireNonNull(text, "Text must not be null.");
    }

    public int getColor() {
        return color;
    }

    public void setColor(int color) {
        this.color = color;
    }

    public Alignment getAlignment() {
        return alignment;
    }

    public void setAlignment(Alignment alignment) {
        this.alignment = Objects.requireNonNull(alignment, "Alignment must not be null.");
    }

    public boolean hasShadow() {
        return shadow;
    }

    public void setShadow(boolean shadow) {
        this.shadow = shadow;
    }
}

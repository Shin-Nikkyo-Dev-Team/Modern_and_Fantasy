package aaaminecraft.modern_fantasy.libs.gui_framework.component.label;

import aaaminecraft.modern_fantasy.libs.gui_framework.component.MFGuiComponent;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiContext;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiLayout;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;

import java.util.Objects;
import java.util.function.Supplier;

/**
 * 動的な文字列を表示するGUIコンポーネント。
 *
 * <p>
 *     スポイラーから描画時にテキストを取得する。
 *     機械状態や処理状態など、更新される値の表示に使用する。
 * </p>
 */
public class MFGuiDynamicLabel extends MFGuiComponent {

    private final Supplier<Component> textSupplier;

    private int color;
    private MFGuiLabel.Alignment alignment;
    private boolean shadow;

    public MFGuiDynamicLabel(
            String id,
            MFGuiLayout layout,
            Supplier<Component> textSupplier
    ) {
        this(id, layout, textSupplier, 0xFFFFFFFF, MFGuiLabel.Alignment.LEFT, false);
    }

    public MFGuiDynamicLabel(
            String id,
            MFGuiLayout layout,
            Supplier<Component> textSupplier,
            int color,
            MFGuiLabel.Alignment alignment,
            boolean shadow
    ) {
        super(id, Objects.requireNonNull(layout, "Layout must not be null."));

        this.textSupplier = Objects.requireNonNull(textSupplier, "TextSupplier must not be null.");
        this.color = color;
        this.alignment = Objects.requireNonNull(alignment, "Alignment must not be null.");
        this.shadow = shadow;
    }

    @Override
    public void render(MFGuiContext context) {
        Component text = Objects.requireNonNull(textSupplier.get(), "Text supplier returned null.");
        MFGuiContext.Bounds bounds = context.parentBounds();

        int x = (int) bounds.x();
        int y = (int) bounds.y();
        int width = (int) bounds.width();

        Font font = Minecraft.getInstance().font;
        int textWidth = font.width(text);

        int drawX = switch (alignment) {
            case LEFT -> x;
            case CENTER -> x + (width - textWidth) / 2;
            case RIGHT -> x + width -textWidth;
        };

        context.graphics().drawString(
                font,
                text,
                drawX,
                y,
                color,
                shadow
        );
    }

    public int getColor(){
        return color;
    }

    public void setColor(int color) {
        this.color = color;
    }

    public MFGuiLabel.Alignment getAlignment() {
        return alignment;
    }

    public void setAlignment(MFGuiLabel.Alignment alignment) {
        this.alignment = Objects.requireNonNull(alignment, "alignment must not be null.");
    }

    public boolean hasShadow() {
        return shadow;
    }

    public void setShadow(boolean shadow) {
        this.shadow = shadow;
    }
}

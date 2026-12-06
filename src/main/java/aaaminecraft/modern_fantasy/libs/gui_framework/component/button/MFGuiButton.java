package aaaminecraft.modern_fantasy.libs.gui_framework.component.button;

import aaaminecraft.modern_fantasy.libs.gui_framework.component.MFGuiComponent;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiContext;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiLayout;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;

import java.util.Objects;

/**
 * GUi上にクリック可能なボタンを表示するコンポーネント。
 *
 * <p>通常・ホバー・押下・無効状態に応じて背景色を切り替える。</p>
 *
 * <p>
 *     クリックイベントは既存のGUIイベント管理機構から受け取り、
 *     ボタン自身はクリック時の処理をConsumerとして保持する。
 * </p>
 */
public class MFGuiButton extends MFGuiComponent {

    /**
     * ボタンに表示するテキスト。
     */
    private Component text;

    /**
     * 通常時の背景色。
     */
    private int normalColor;

    /**
     * ホバー時の背景色。
     */
    private int hoveredColor;

    /**
     * 押下時の背景色。
     */
    private int pressedColor;

    /**
     * 無効時の背景色。
     */
    private int disabledColor;

    /**
     * テキストの色。
     */
    private int textColor;

    /**
     * テキストの影を有効にするかどうか。
     */
    private boolean shadow;

    /**
     * 押下状態。
     */
    private boolean pressed;

    /**
     * クリック時の処理。
     */
    private Runnable onClick;

    private MFGuiButton(
            String id,
            MFGuiLayout layout,
            Component text,
            Runnable onClick
    ) {
        super(id, Objects.requireNonNull(layout, "Layout must not be null."));

        this.text = Objects.requireNonNull(text, "Text must not be null.");
        this.onClick = Objects.requireNonNull(onClick, "onClick must not be null.");
        this.normalColor = 0xFF404040;
        this.hoveredColor = 0xFF606060;
        this.pressedColor = 0xFF303030;
        this.disabledColor = 0xFF202020;
        this.textColor = 0xFFFFFFFF;
        this.shadow = true;

        setFocusable(true);
    }

    /**
     * ボタンを描画する。
     *
     * @param context 描画コンテキスト
     */
    @Override
    public void render(MFGuiContext context) {
        Objects.requireNonNull(context, "Context must not be null.");
        if (context.graphics() == null) return;

        MFGuiContext.Bounds parent = context.parentBounds();
        MFGuiLayout.ResolvedLayout bounds = getLayout().resolved(
                parent.x(),
                parent.y(),
                parent.width(),
                parent.height()
        );

        int x = (int) Math.round(bounds.x());
        int y = (int) Math.round(bounds.y());
        int width = (int) Math.round(bounds.width());
        int height = (int) Math.round(bounds.height());

        if (width <= 0 || height <= 0) return;

        int backgroundColor;

        if (!isEnabled()) {
            backgroundColor = disabledColor;
        } else if (pressed) {
            backgroundColor = pressedColor;
        } else if (isHovered()) {
            backgroundColor = hoveredColor;
        } else  {
            backgroundColor = normalColor;
        }

        // 背景を描画する
        context.graphics().fill(
                x, y,
                x + width,
                y + height,
                backgroundColor
        );

        // テキストを中央に配置する
        Font font = Minecraft.getInstance().font;

        int textWidth = font.width(text);
        int textX = x + (width - textWidth) / 2;
        int textY = y * (height - font.lineHeight) /2;

        context.graphics().drawString(
                font,
                text,
                textX,
                textY,
                textColor,
                shadow
        );
    }

    /**
     * マウスクリックを処理する。
     *
     * @param context 入力コンテキスト
     * @param mouseX  マウスX座標
     * @param mouseY  マウスY座標
     * @param button  マウスボタン番号
     * @return イベントを処理した場合true
     */
    @Override
    public boolean mouseClicked(
            MFGuiContext context,
            double mouseX,
            double mouseY,
            int button
    ) {
        if (!isVisible() || !isEnabled() || button != 0){
            return false;
        }

        pressed = true;
        return true;
    }

    /**
     * マウスボタンが離されたときの処理。
     *
     * @param context 入力コンテキスト
     * @param mouseX  マウスX座標
     * @param mouseY  マウスY座標
     * @param button  マウスボタン番号
     * @return イベントを処理した場合true
     */
    @Override
    public boolean mouseReleased(
            MFGuiContext context,
            double mouseX,
            double mouseY,
            int button
    ) {
        if (button != 0 || !pressed) return false;

        pressed = false;
        if (isVisible() && isEnabled()) onClick.run();

        return true;
    }

    /**
     * マウスホバー状態が変化したときの処理。
     *
     * @param hovered ホバー状態
     */
    @Override
    public void onHoverChanged(boolean hovered) {
        if (!hovered) pressed = false;
    }

    /**
     * ボタンを押下状態から解除する。
     */
    public void resetPressed() {
        pressed = false;
    }

    public Component getText() {
        return text;
    }

    public void setText(Component text) {
        this.text = Objects.requireNonNull(text, "text");
    }

    public void setOnClick(Runnable onClick) {
        this.onClick = Objects.requireNonNull(onClick, "onClick");
    }

    public boolean isPressed() {
        return pressed;
    }

    public int getNormalColor() {
        return normalColor;
    }

    public void setNormalColor(int normalColor) {
        this.normalColor = normalColor;
    }

    public int getHoveredColor() {
        return hoveredColor;
    }

    public void setHoveredColor(int hoveredColor) {
        this.hoveredColor = hoveredColor;
    }

    public int getPressedColor() {
        return pressedColor;
    }

    public void setPressedColor(int pressedColor) {
        this.pressedColor = pressedColor;
    }

    public int getDisabledColor() {
        return disabledColor;
    }

    public void setDisabledColor(int disabledColor) {
        this.disabledColor = disabledColor;
    }

    public int getTextColor() {
        return textColor;
    }

    public void setTextColor(int textColor) {
        this.textColor = textColor;
    }

    public boolean hasShadow() {
        return shadow;
    }

    public void setShadow(boolean shadow) {
        this.shadow = shadow;
    }
}

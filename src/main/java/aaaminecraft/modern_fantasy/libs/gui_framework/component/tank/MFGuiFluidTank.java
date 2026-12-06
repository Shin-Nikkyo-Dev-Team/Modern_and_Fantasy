package aaaminecraft.modern_fantasy.libs.gui_framework.component.tank;

import aaaminecraft.modern_fantasy.libs.gui_framework.component.MFGuiComponent;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiContext;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiLayout;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.Locale;
import java.util.Objects;

/**
 * 液体をテクスチャで表示するGUIタンクコンポーネント。
 *
 * <p>液体テクスチャの一部を重点律に応じて切り取って描画する。</p>
 * <p>縦型では下から上へ、横型では左から右へ液体が重点される。</p>
 * <p>このクラスは表示専用であり、液体の保持・転送は行わない。</p>
 */
public class MFGuiFluidTank extends MFGuiComponent {

    /**
     * タンクの表示方式。
     */
    public enum Direction {
        /** 縦 */
        VERTICAL,
        /** 横 */
        HORIZONTAL
    }

    /**
     * 液体テクスチャ
     */
    private ResourceLocation texture;

    /**
     * テクスチャの横幅
     */
    private final int textureWidth;

    /**
     *  テクスチャの縦幅
     */
    private final int textureHeight;

    /**
     *  タンクの表示方向
     */
    private Direction direction;

    /**
     *  現在の液体量
     */
    private double amount;

    /**
     *  液体容量
     */
    private double capacity;

    /**
     *  背景色
     */
    private int backgroundColor = 0xFF202020;

    /**
     *  枠線色
     */
    private int borderColor = 0xFF808080;

    /**
     *  枠線の太さ
     */
    private int borderThickness = 1;

    /**
     *  数値表示の有効状態
     */
    private boolean showAmount = true;

    /**
     *  数値表示色
     */
    private int textColor = 0xFFFFFFFF;

    /**
     *  液体量の表示単位
     */
    private String unit = "mL";

    /**
     * 液体タンクを生成する。
     *
     * @param id コンポーネントID
     * @param layout GUIレイアウト
     * @param texture 液体テクスチャ
     * @param textureWidth テクスチャ横幅
     * @param textureHeight テクスチャ縦幅
     * @param direction 表示方向
     * @param capacity 最大容量
     */
    public MFGuiFluidTank(
            String id,
            MFGuiLayout layout,
            ResourceLocation texture,
            int textureWidth,
            int textureHeight,
            Direction direction,
            double capacity
    ) {
        super(id, Objects.requireNonNull(layout, "Layout must not be null"));
        this.texture = Objects.requireNonNull(texture, "Texture must not be null.");

        if (textureWidth <= 0 || textureHeight <= 0)
            throw new IllegalArgumentException("Texture dimension must not be negative.");
        if (!Double.isFinite(capacity) || capacity <= 0)
            throw new IllegalArgumentException("Capacity must be finite and greater than zero.");

        this.textureWidth = textureWidth;
        this.textureHeight = textureHeight;
        this.direction = Objects.requireNonNull(direction, "Direction must not be null.");
        this.capacity = capacity;
        this.amount = 0;
    }

    /**
     * タンクを描画する。
     *
     * @param context 描画コンテキスト
     */
    @Override
    public void render(MFGuiContext context) {
        Objects.requireNonNull(context, "Context must not be null.");
        if (context.graphics() == null) return;

        MFGuiContext.Bounds bounds = context.parentBounds();

        int x = (int) Math.round(bounds.x());
        int y = (int) Math.round(bounds.y());
        int width = Math.max(1, (int) Math.round(bounds.width()));
        int height = Math.max(1, (int) Math.round(bounds.height()));

        // タンク背景
        context.graphics().fill(
                x,
                y,
                x + width,
                y + height,
                backgroundColor
        );

        // 液体テクスチャ
        renderFluid(
                context.graphics(),
                x,
                y,
                width,
                height
        );

        // 枠線
        renderBorder(
                context.graphics(),
                x,
                y,
                width,
                height
        );

        // 液体量
        if (showAmount) {
            renderAmount(
                    context.graphics(),
                    x,
                    y,
                    width,
                    height
            );
        }
    }

    /**
     * 液体テクスチャを充填率に応じて描画する。
     *
     * @param graphics GUI描画処理
     * @param x 描画開始X座標
     * @param y 描画開始Y座標
     * @param width 描画幅
     * @param height 描画高さ
     */
    private void renderFluid(
            GuiGraphics graphics,
            int x,
            int y,
            int width,
            int height
    ) {
        double fillRatio = getFillRatio();
        if (fillRatio <= 0.0) return;

        if (direction == Direction.VERTICAL) {
            int fillHeight = (int) Math.round(height * fillRatio);
            if (fillHeight <= 0) return;

            int sourceHeight = Math.max(
                    1,
                    (int) Math.round(textureHeight * fillRatio)
            );

            int sourceY = textureHeight - sourceHeight;
            int destinationY = y + height -fillHeight;

            graphics.blit(
                    texture,
                    x,
                    destinationY,
                    width,
                    fillHeight,
                    0.0F,
                    sourceY,
                    textureWidth,
                    sourceHeight,
                    textureWidth,
                    textureHeight
            );

        } else {
            int fillWidth = (int) Math.round(width * fillRatio);
            if (fillWidth <= 0) return;

            int sourceWidth = Math.max(
                    1,
                    (int) Math.round(textureWidth * fillRatio)
            );

            graphics.blit(
                    texture,
                    x,
                    y,
                    fillWidth,
                    height,
                    0.0F,
                    0.0F,
                    sourceWidth,
                    textureHeight,
                    textureWidth,
                    textureHeight
            );
        }
    }

    /**
     *タンクの枠線を描画する。
     *
     * @param graphics GUI描画処理
     * @param x 描画開始X座標
     * @param y 描画開始Y座標
     * @param width 描画幅
     * @param height 描画高さ
     */
    private void renderBorder(
            GuiGraphics graphics,
            int x,
            int y,
            int width,
            int height
    ) {
        if (borderThickness <= 0) return;

        int thickness = Math.min(
                borderThickness,
                Math.min(width, height) / 2
        );
        if (thickness <= 0) return;

        // 上辺
        graphics.fill(
                x,
                y,
                x + width,
                y + thickness,
                borderColor
        );

        // 下辺
        graphics.fill(
                x,
                y + height - thickness,
                x + width,
                y + height,
                borderColor
        );

        // 左辺
        graphics.fill(
                x,
                y + thickness,
                x + thickness,
                y + height - thickness,
                borderColor
        );

        // 右辺
        graphics.fill(
                x + width - thickness,
                y + thickness,
                x + width,
                y + height - thickness,
                borderColor
        );
    }

    /**
     * 液体量を描画する。
     *
     * @param graphics GUI描画処理
     * @param x 描画開始X座標
     * @param y 描画開始Y座標
     * @param width 描画幅
     * @param height 描画高さ
     */
    private void renderAmount(
            GuiGraphics graphics,
            int x,
            int y,
            int width,
            int height
    ) {
        String displayText = String.format(
                Locale.ROOT,
                "%.0f%s",
                amount,
                unit
        );

        Component text = Component.literal(displayText);

        graphics.drawCenteredString(
                Minecraft.getInstance().font,
                text,
                x + width / 2,
                y + height / 2 - 4,
                textColor
        );
    }

    public double getFillRatio() {
        return amount / capacity;
    }

    public void setAmount(double amount) {
        validateAmount(amount);
        this.amount = Math.min(amount, capacity);
    }

    public double getCapacity() {
        return capacity;
    }

    public void setCapacity(double capacity) {
        if (!Double.isFinite(capacity) || capacity <= 0)
            throw new IllegalArgumentException("Capacity must be finite and greater than zero.");

        this.capacity = capacity;
        this.amount = Math.min(amount, capacity);
    }

    public ResourceLocation getTexture() {
        return texture;
    }

    public void setTexture(ResourceLocation texture) {
        this.texture = Objects.requireNonNull(texture, "Texture must not be null.");
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = Objects.requireNonNull(direction, "Direction must not be null.");
    }

    public int getBackgroundColor() {
        return backgroundColor;
    }

    public void setBackgroundColor(int backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    public int getBorderColor() {
        return borderColor;
    }

    public void setBorderColor(int borderColor) {
        this.borderColor = borderColor;
    }

    public int getBorderThickness() {
        return borderThickness;
    }

    public void setBorderThickness(int borderThickness) {
        if (borderThickness < 0)
            throw new IllegalArgumentException("Border thickness must not be negative.");
        this.borderThickness = borderThickness;
    }

    public boolean isShowAmount() {
        return showAmount;
    }

    public void setShowAmount(boolean showAmount) {
        this.showAmount = showAmount;
    }

    public int getTextColor() {
        return textColor;
    }

    public void setTextColor(int textColor) {
        this.textColor = textColor;
    }

    public void setUnit (String unit) {
        this.unit = Objects.requireNonNull(unit, "Unit must not be null.");
    }

    private static void validateAmount(double amount) {
        if (!Double.isFinite(amount) || amount < 0.0)
            throw new IllegalArgumentException("Amount must be finite and non-negative.");
    }
}

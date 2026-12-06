package aaaminecraft.modern_fantasy.libs.gui_framework.component.meter;

import aaaminecraft.modern_fantasy.libs.gui_framework.component.MFGuiComponent;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiContext;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiLayout;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

import java.util.Locale;
import java.util.Objects;

/**
 * GUI上に数値計器を表示するコンポーネント。
 *
 * <p>水平・垂直・円形の3種類の表示形式に対応する。</p>
 *
 * <p>
 *     現在値と最大値から表示割合を計算し、
 *     計器の描画状態を更新する。
 * </p>
 *
 * <p>
 *     実際のエネルギーや機会状態との接続は行わず、
 *     表示用数値のみを管理する。
 * </p>
 */
public class MFGuiMeter  extends MFGuiComponent {

    /**
     * メーター表示形式。
     */
    public enum MeterType {
        HORIZONTAL,
        VERTICAL,
        CIRCULAR
    }

    /**
     * 計器の表示方式。
     */
    private MeterType meterType;

    /**
     *  現在値。
     */
    private double value;

    /**
     *  最小値。
     */
    private double min;

    /**
     * 最大値。
     */
    private double max;

    /**
     *  背景色。
     */
    private int backgroundColor;

    /**
     *  値表示部分の色。
     */
    private int meterColor;

    /**
     *  枠線色。
     */
    private int borderColor;

    /**
     *  枠線の太さ。
     */
    private int borderThickness;

    /**
     *  数値を表示するか。
     */
    private boolean showValue;

    /**
     *  数値の表示色。
     */
    private int textColor;

    /**
     *  単位表示。
     */
    private Component unit;

    public MFGuiMeter(
            String id,
            MFGuiLayout layout,
            MeterType type,
            double min,
            double max,
            double value
    ) {
        super(id, Objects.requireNonNull(layout, "Layout must not be null."));

        validateRange(min, max);

        this.meterType = Objects.requireNonNull(type, "Meter type must not be null.");
        this.min = min;
        this.max = max;
        this.value = clamp(value, min, max);
        this.backgroundColor = 0xFF303030;
        this.meterColor = 0xFF40A0E0;
        this.borderColor = 0xFF000000;
        this.borderThickness = 1;
        this.showValue = false;
        this.textColor = 0xFFFFFFFF;
        this.unit = Component.empty();
    }

    /**
     * メーターを描画する。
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

        GuiGraphics graphics = context.graphics();

        // 背景を描画する
        graphics.fill(
                x,
                y,
                x + width,
                y + height,
                backgroundColor
        );

        // 内側の描画範囲を計算する
        int thickness = Math.min(
                borderThickness,
                Math.min(width / 2, height / 2)
        );

        int innerX = x + thickness;
        int innerY = y + thickness;
        int innerWidth = width - thickness * 2;
        int innerHeight = height - thickness * 2;

        if (innerWidth > 0 && innerHeight > 0) {
            double progress = getProgress();

            switch (meterType) {
                case HORIZONTAL -> renderHorizonal(
                        graphics,
                        innerX,
                        innerY,
                        innerWidth,
                        innerHeight,
                        progress
                );

                case VERTICAL -> renderVertical(
                        graphics,
                        innerX,
                        innerY,
                        innerWidth,
                        innerHeight,
                        progress
                );

                case CIRCULAR -> renderCircular(
                        graphics,
                        innerX,
                        innerY,
                        innerWidth,
                        innerHeight,
                        progress
                );
            }
        }

        // 枠線を描画する。
        renderBorder(
                graphics,
                x, y,
                width,
                height,
                thickness
        );

        // 数値を表示する。
        if (showValue) {
            renderValue(
                    graphics,
                    x, y,
                    width,
                    height
            );
        }
    }

    /**
     *水平メーターを描画する。
     */
    private void renderHorizonal(
            GuiGraphics graphics,
            int x,
            int y,
            int width,
            int height,
            double progress
    ) {
        int fillWidth = (int) Math.round(width * progress);
        if (fillWidth <= 0) return;

        graphics.fill(
                x,
                y,
                x + fillWidth,
                y + height,
                meterColor
        );
    }

    /**
     * 垂直メーターを描画する。
     *
     * <p>値は下から上へ増加する。</p>
     */
    private void renderVertical(
            GuiGraphics graphics,
            int x,
            int y,
            int width,
            int height,
            double progress
    ) {
        int fillHeight = (int) Math.round(height * progress);

        if (fillHeight <= 0) {
            return;
        }

        graphics.fill(
                x,
                y + height - fillHeight,
                x + width,
                y + height,
                meterColor
        );
    }

    /**
     * 円形メーターを描画する。
     *
     * <p>現在の実装では円形の背景と進捗を
     * ドット状の円周表示で表現する。</p>
     */
    private void renderCircular(
            GuiGraphics graphics,
            int x,
            int y,
            int width,
            int height,
            double progress
    ) {
        int centerX = x + width / 2;
        int centerY = y + height / 2;

        int radius = Math.max(
                1,
                Math.min(width, height) / 2
        );

        int segments = 64;
        int activeSegments = (int)Math.round(segments * progress);

        int dotSize = Math.max(1, radius / 8);
        int dotRadius = Math.max(1, radius - dotSize);

        // 円周全体の背景を描画する。
        for (int i = 0; i < segments; i++) {
            drawCircleDot(
                    graphics,
                    centerX,
                    centerY,
                    dotRadius,
                    dotSize,
                    i,
                    segments,
                    backgroundColor
            );
        }

        // 進捗部分を描画する。
        for (int i = 0; i < activeSegments; i++) {
            drawCircleDot(
                    graphics,
                    centerX,
                    centerY,
                    dotRadius,
                    dotSize,
                    i,
                    segments,
                    meterColor
            );
        }
    }

    /**
     * 円周上に1つのドットを描画する。
     */
    private void drawCircleDot(
            GuiGraphics graphics,
            int centerX,
            int centerY,
            int radius,
            int dotSize,
            int index,
            int segments,
            int color
    ) {
        double angle =Math.PI * index / segments
                - Math.PI / 2.0;

        int dotX = centerX + (int) Math.round(Math.cos(angle) * radius);
        int dotY = centerY + (int) Math.round(Math.sin(angle) * radius);

        graphics.fill(
                dotX - dotSize / 2,
                dotY - dotSize / 2,
                dotX + dotSize / 2 + 1,
                dotY + dotSize / 2 + 1,
                color
        );
    }

    /**
     * 枠線を描画する。
     */
    private void renderBorder(
            GuiGraphics graphics,
            int x,
            int y,
            int width,
            int height,
            int thickness
    ) {
        if (thickness <= 0) {
            return;
        }

        graphics.fill(
                x,
                y,
                x + width,
                y + thickness,
                borderColor
        );

        graphics.fill(
                x,
                y + height - thickness,
                x + width,
                y + height,
                borderColor
        );

        graphics.fill(
                x,
                y + thickness,
                x + thickness,
                y + height - thickness,
                borderColor
        );

        graphics.fill(
                x + width - thickness,
                y + thickness,
                x + width,
                y + height - thickness,
                borderColor
        );
    }

    /**
     * 数値を描画する。
     */
    private void renderValue(
            GuiGraphics graphics,
            int x,
            int y,
            int width,
            int height
    ) {
        String displayValue = String.format(
                Locale.ROOT,
                "%.1f",
                value
        );

        Component displayText = Component.empty()
                .append(displayValue)
                .append(unit);

        int textWidth = net.minecraft.client.Minecraft
                .getInstance().font.width(displayText);
        int textHeight = net.minecraft.client.Minecraft
                .getInstance().font.lineHeight;

        int textX = x + (width - textWidth) / 2;
        int textY = y + (height - textHeight) / 2;

        graphics.drawString(
                net.minecraft.client.Minecraft.getInstance().font,
                displayText,
                textX,
                textY,
                textColor,
                true
        );
    }

    /**
     * 進捗率を取得する。
     *
     * @return 0.0～1.0
     */
    public double getProgress() {
        return (value - min) / (max - min);
    }

    /**
     * 値を設定する。
     */
    public void setValue(double value) {
        this.value = clamp(value, min, max);
    }

    /**
     * 数値範囲を変更する。
     */
    public void setRange(double min, double max) {
        validateRange(min, max);

        this.min = min;
        this.max = max;
        this.value = clamp(value, min, max);
    }

    /**
     * 数値範囲を検証する。
     */
    private void validateRange(double min, double max) {
        if (!Double.isFinite(min)
                || !Double.isFinite(max)
                || max <= min)
            throw new IllegalArgumentException("Maximum must be finite and greater than minimum.");
    }

    /**
     * 値を範囲内に補正する。
     */
    private static double clamp(
            double value,
            double min,
            double max
    ) {
        if (!Double.isFinite(value))
            throw new IllegalArgumentException("Meter value must be finite.");

        return Mth.clamp(value, min, max);
    }

    public MeterType getMeterType() {
        return meterType;
    }

    public void setMeterType(MeterType meterType) {
        this.meterType = Objects.requireNonNull(meterType, "Meter type must not be null.");
    }

    public double getValue() {
        return value;
    }

    public double getMin() {
        return min;
    }

    public double getMax() {
        return max;
    }

    public int getBackgroundColor() {
        return backgroundColor;
    }

    public void setBackgroundColor(int backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    public int getMeterColor() {
        return meterColor;
    }

    public void setMeterColor(int meterColor) {
        this.meterColor = meterColor;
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

    public boolean isShowValue() {
        return showValue;
    }

    public void setShowValue(boolean showValue) {
        this.showValue = showValue;
    }

    public int getTextColor() {
        return textColor;
    }

    public void setTextColor(int textColor) {
        this.textColor = textColor;
    }

    public Component getUnit() {
        return unit;
    }

    public void setUnit(Component unit) {
        this.unit = Objects.requireNonNull(unit, "Unit must not be null.");
    }
}

package aaaminecraft.modern_fantasy.libs.gui_framework.component.progress;

import aaaminecraft.modern_fantasy.libs.gui_framework.component.MFGuiComponent;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiContext;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiLayout;

import java.util.Objects;
import java.util.function.DoubleSupplier;

/**
 * GUI上に進捗状況を表示するコンポーネント。
 *
 * <p>指定された数値範囲に対する現在値の割合を描画する。</p>
 * <p>水平・垂直の描画方向に対応する。</p>
 */
public class MFGuiProgressBar extends MFGuiComponent {

    /**
     * 進捗バーの描画方向。
     */
    public enum Orientation {
        HORIZONTAL,
        VERTICAL
    }

    /**
     * 進捗の最小値。
     */
    private double min;

    /**
     * 進捗の最大値。
     */
    private double max;

    /**
     * 現在の進捗値。
     */
    private double value;

    /**
     * 進捗バーの描画方向。
     */
    private Orientation orientation;

    /**
     * 背景色（ARGB形式）。
     */
    private int backgroundColor;

    /**
     * 進捗部分の色（ARGB形式）。
     */
    private int progressColor;

    /**
     * 枠線の色（ARGB形式）。
     */
    private int borderColor;

    /**
     * 枠線の太さ。
     */
    private int borderThickness;

    /**
     * 動的な進捗値を取得するSupplier。
     *
     * <p>nullの場合は従来のvalueを使用する。</p>
     */
    private DoubleSupplier valueSupplier;

    /**
     * 進捗バーを生成する。
     *
     * @param id コンポーネントID
     * @param layout レイアウト
     */
    public MFGuiProgressBar(
            String id,
            MFGuiLayout layout
    ) {
        this(
                id,
                layout,
                0.0,
                100.0,
                0.0,
                Orientation.HORIZONTAL
        );
    }

    /**
     * 進捗バー
     *
     * @param id コンポーネントID
     * @param layout レイアウト
     * @param min 最小値
     * @param max 最大値
     * @param value 現在地
     * @param orientation 描画方向
     */
    public MFGuiProgressBar(
            String id,
            MFGuiLayout layout,
            double min,
            double max,
            double value,
            Orientation orientation
    ) {
        super(id, Objects.requireNonNull(layout, "Layout must not be null."));

        validateRange(min, max);

        this.min = min;
        this.max = max;
        this.value = value;
        this.orientation = Objects.requireNonNull(orientation, "Orientation must not be null.");
        this.backgroundColor = 0xFF303030;
        this.progressColor = 0xFF40A0E0;
        this.borderColor = 0xFF000000;
        this.borderThickness = 1;
    }

    /**
     * 進捗バーを描画する。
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

        // 背景を描画する
        context.graphics().fill(
                x, y,
                x + width,
                y + height,
                backgroundColor
        );

        // 枠線の太さを描画領域に合わせて制限する。
        int thickness = Math.min(
                borderThickness,
                Math.min(width / 2, height / 2)
        );

        int innerX = x + thickness;
        int innerY = y + thickness;
        int innerWidth = width - thickness * 2;
        int innerHeight = height - thickness * 2;

        // 進捗部分を描画する。
        if (innerWidth > 0 &&  innerHeight > 0) {
            double progress = getProgress();

            if (orientation == Orientation.HORIZONTAL) {
                int progressWidth = (int) Math.round(innerWidth * progress);

                if (progressWidth > 0) {
                    context.graphics().fill(
                            innerX,
                            innerY,
                            innerX + progressWidth,
                            innerY + innerHeight,
                            progressColor
                    );
                }
            } else  {
                int progressHeight = (int) Math.round(innerHeight * progress);

                if (progressHeight > 0) {
                    // 垂直方向は下から上
                    context.graphics().fill(
                            innerX,
                            innerY + innerHeight - progressHeight,
                            innerX + innerWidth,
                            innerY + innerHeight,
                            progressColor
                    );
                }
            }
        }

        if (thickness > 0) {
            context.graphics().fill(
                    x, y,
                    x + width,
                    y + thickness,
                    borderColor
            );

            context.graphics().fill(
                    x,
                    y + height - thickness,
                    x + width,
                    y + height,
                    borderColor
            );

            context.graphics().fill(
                    x + width - thickness,
                    y + thickness,
                    x + width,
                    y + height - thickness,
                    borderColor
            );
        }
    }

    /**
     * 進捗率を取得する。
     *
     * @return 0.0～1.0の進捗率
     */
    public double getProgress() {
        double currentValue = valueSupplier != null
                ? valueSupplier.getAsDouble()
                : value;

        if (!Double.isFinite(currentValue))
            return 0.0;

        double progress = (currentValue - min) / (max - min);

        return Math.max(0.0, Math.min(1.0, progress));
    }

    /**
     * 動的な進捗値を設定する。
     *
     * @param supplier 進捗値を取得するSupplier
     */
    public void setValueSupplier(
            java.util.function.DoubleSupplier supplier
    ) {
        this.valueSupplier = Objects.requireNonNull(
                supplier,
                "Supplier must not be null."
        );
    }

    /**
     * 動的な進捗値の取得を解除する。
     */
    public void clearValueSupplier() {
        this.valueSupplier = null;
    }

    /**
     * 進捗値を設定する。
     *
     * @param value 新しい進捗値
     */
    public void setValue(double value) {
        this.value = clamp(value, min, max);
    }

    /**
     * 最小値と最大値を設定する。
     *
     * <p>現在値が新しい範囲外になる場合は自動的に補正する。</p>
     *
     * @param min 新しい最小値
     * @param max 新しい最大値
     */
    public void setRange(double min, double max) {
        validateRange(min, max);

        this.min = min;
        this.max = max;
        this.value = clamp(value, min, max);
    }

    /**
     * 数値範囲が正しいか検証する。
     */
    private static void validateRange(double min, double max) {
        if (!Double.isFinite(min)
                || !Double.isFinite(max)
                || max <= min)
            throw new IllegalArgumentException("Maximum must be finite and greater than minimum.");
    }

    /**
     * 値を指定範囲内に補正する。
     */
    private static double clamp(
            double value,
            double min,
            double max
    ) {
        if (!Double.isFinite(value))
            throw new IllegalArgumentException("Progress value must be finite.");

        return Math.max(min, Math.min(max, value));
    }

    public double getMin() {
        return min;
    }

    public double getMax() {
        return max;
    }

    public double getValue() {
        return value;
    }

    public Orientation getOrientation() {
        return orientation;
    }

    public void setOrientation(Orientation orientation) {
        this.orientation = Objects.requireNonNull(orientation, "Orientation must not be null.");
    }

    public int getBackgroundColor() {
        return backgroundColor;
    }

    public void setBackgroundColor(int backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    public int getProgressColor() {
        return progressColor;
    }

    public void setProgressColor(int progressColor) {
        this.progressColor = progressColor;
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
}

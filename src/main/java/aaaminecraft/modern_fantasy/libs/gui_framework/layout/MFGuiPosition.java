package aaaminecraft.modern_fantasy.libs.gui_framework.layout;

import java.util.Objects;

/**
 * <h1>GuiPositionクラス</h1>
 *
 * GUIコンポーネントの位置を定義するクラス。
 *
 * <p>
 *     GUI左上を原点とし、固定座標・相対座標・アンカー配置を扱う。
 * </p>
 *
 * <p>
 *     相対座標及びアンカー配置の基準となる親領域は
 *     呼び出し側から指定する。
 * </p>
 */
public final class MFGuiPosition {

    // 配置方式
    public enum PositionType {
        /** GUI左上を基準とする固定座標。 */
        ABSOLUTE,

        /** 親領域の左上を基準とする相対座標。 */
        RELATIVE,

        /** 親領域の端や中央を基準とする配置。 */
        ANCHORED
    }

    /**
     * アンカー位置。
     */
    public enum Anchor {
        TOP_LEFT,
        TOP_CENTER,
        TOP_RIGHT,

        CENTER_LEFT,
        CENTER,
        CENTER_RIGHT,

        BOTTOM_LEFT,
        BOTTOM_CENTER,
        BOTTOM_RIGHT
    }

    private final PositionType type;
    private final double x;
    private final double y;
    private final Anchor anchor;

    private MFGuiPosition(
            PositionType type,
            double x,
            double y,
            Anchor anchor
    ) {
        this.type = Objects.requireNonNull(type, "type must not be null.");
        this.anchor = anchor;

        if (!Double.isFinite(x) || !Double.isFinite(y))
            throw new IllegalArgumentException("Position coordinates must be finite.");
        this.x = x;
        this.y = y;

        if (type == PositionType.ANCHORED && anchor == null)
            throw new IllegalArgumentException("Anchor must not be null for anchored positioning.");
        if (type != PositionType.ANCHORED && anchor != null)
            throw new IllegalArgumentException("Anchor can only be specified for anchored positioning.");
    }

    /**
     * GUI左上を基準とした固定座標を生成する。
     *
     * @param x X座標
     * @param y Y座標
     * @return 固定座標
     */
    public static MFGuiPosition absolute(double x, double y) {
        return new MFGuiPosition(PositionType.ABSOLUTE, x, y, null);
    }

    /**
     * 親領域の左上を基準とした相対座標を生成する。
     *
     * @param x 親領域からのXオフセット
     * @param y 親領域からのYオフセット
     * @return 相対座標
     */
    public static MFGuiPosition relative(double x, double y) {
        return new MFGuiPosition(PositionType.RELATIVE, x, y, null);
    }

    /**
     * 親領域のアンカーを基準とした配置を生成する。
     *
     * <p>
     *     指定座標はアンカー位置からのオフセットとして扱う。
     * </p>
     *
     * @param anchor 基準となるアンカー
     * @param x X方向のオフセット
     * @param y Y方向のオフセット
     * @return アンカー配置
     */
    public static MFGuiPosition anchored(Anchor anchor, double x, double y) {
        return new MFGuiPosition(
                PositionType.ANCHORED,
                x,
                y,
                Objects.requireNonNull(anchor, "anchor must not be null.")
        );
    }

    public PositionType getType() {
        return type;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public Anchor getAnchor() {
        return anchor;
    }

    /**
     * 親領域を基準にしたX座標を解決する。
     *
     * @param parentX 親領域のX座標
     * @param parentWidth 親領域の幅
     * @param componentWidth コンポーネントの幅
     * @return 解決済みX座標
     */
    public double resolveX(
            double parentX,
            double parentWidth,
            double componentWidth
    ) {
        return switch (type) {
            case ABSOLUTE -> x;
            case RELATIVE -> parentX + x;
            case ANCHORED -> resolveAnchorX(
                    parentX,
                    parentWidth,
                    componentWidth
            ) + x;
        };
    }

    /**
     * 親領域を基準にしたY座標を解決する。
     *
     * @param parentY 親領域のY座標
     * @param parentHeight 親領域の高さ
     * @param componentHeight コンポーネントの高さ
     * @return 解決済みY座標
     */
    public double resolveY(
            double parentY,
            double parentHeight,
            double componentHeight
    ) {
        return switch (type) {
            case ABSOLUTE -> y;
            case RELATIVE -> parentY + y;
            case ANCHORED -> resolveAnchorY(
                    parentY,
                    parentHeight,
                    componentHeight
            ) + y;
        };
    }

    private double resolveAnchorX(
            double parentX,
            double parentWidth,
            double componentWidth
    ) {
        return switch (anchor) {
            case TOP_LEFT, CENTER_LEFT, BOTTOM_LEFT -> parentX;
            case TOP_CENTER, CENTER, BOTTOM_CENTER -> parentX + (parentWidth - componentWidth) / 2.0;
            case TOP_RIGHT, CENTER_RIGHT, BOTTOM_RIGHT -> parentX + parentWidth - componentWidth;
        };
    }

    private double resolveAnchorY(
            double parentY,
            double parentHeight,
            double componentHeight
    ) {
        return switch (anchor) {
            case TOP_LEFT, TOP_CENTER, TOP_RIGHT -> parentY;
            case CENTER_LEFT, CENTER, CENTER_RIGHT -> parentY + (parentHeight - componentHeight) / 2.0;
            case BOTTOM_LEFT, BOTTOM_CENTER, BOTTOM_RIGHT -> parentY + parentHeight - componentHeight;
        };
    }

}

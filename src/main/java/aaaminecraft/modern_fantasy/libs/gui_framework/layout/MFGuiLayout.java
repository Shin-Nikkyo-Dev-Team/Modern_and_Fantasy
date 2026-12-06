package aaaminecraft.modern_fantasy.libs.gui_framework.layout;

import java.util.Objects;

/**
 * GUIコンポーネントの配置情報を管理するクラス。
 *
 * <p>
 * 位置とサイズを統合し、親領域を基準として
 * コンポーネントの最終的な描画領域を解決する。
 * </p>
 *
 * <p>
 * 位置はMFGuiPosition、サイズはMFGuiSizeによって定義する。
 * </p>
 */
public record MFGuiLayout(MFGuiPosition position, MFGuiSize size) {

    public MFGuiLayout(
            MFGuiPosition position,
            MFGuiSize size
    ) {
        this.position = Objects.requireNonNull(position, "Position cannot be null.");
        this.size = Objects.requireNonNull(size, "Size cannot be null.");
    }

    /**
     * 固定座標・固定サイズによる配置を生成する。
     *
     * @param x      X座標
     * @param y      Y座標
     * @param width  幅
     * @param height 高さ
     * @return GUI配置情報
     */
    public static MFGuiLayout fixed(
            double x,
            double y,
            double width,
            double height
    ) {
        return new MFGuiLayout(
                MFGuiPosition.absolute(x, y),
                MFGuiSize.fixed(width, height)
        );
    }

    /**
     * 親領域に対する相対座標・固定サイズによる配置を生成する。
     *
     * @param x      親領域からのXオフセット
     * @param y      親領域からのYオフセット
     * @param width  幅
     * @param height 高さ
     * @return GUI配置情報
     */
    public static MFGuiLayout relative(
            double x,
            double y,
            double width,
            double height
    ) {
        return new MFGuiLayout(
                MFGuiPosition.relative(x, y),
                MFGuiSize.fixed(width, height)
        );
    }

    /**
     * アンカー配置・固定サイズによる配置を生成する。
     *
     * @param anchor  基準アンカー
     * @param offsetX X方向のオフセット
     * @param offsetY Y方向のオフセット
     * @param width   幅
     * @param height  高さ
     * @return GUI配置情報
     */
    public static MFGuiLayout anchored(
            MFGuiPosition.Anchor anchor,
            double offsetX,
            double offsetY,
            double width,
            double height
    ) {
        return new MFGuiLayout(
                MFGuiPosition.anchored(
                        anchor,
                        offsetX,
                        offsetY
                ),
                MFGuiSize.fixed(width, height)
        );
    }

    /**
     * 親領域を基準として配置を解決する。
     *
     * @param parentX      親領域のX座標
     * @param parentY      親領域のY座標
     * @param parentWidth  親領域の幅
     * @param parentHeight 親領域の高さ
     * @return 解決済み配置情報
     */
    public ResolvedLayout resolved(
            double parentX,
            double parentY,
            double parentWidth,
            double parentHeight
    ) {
        MFGuiSize.ResolvedSize resolvedSize = size.resolve(
                parentWidth, parentHeight
        );

        double resolvedX = position.resolveX(
                parentX,
                parentWidth,
                resolvedSize.width()
        );

        double resolvedY = position.resolveY(
                parentY,
                parentHeight,
                resolvedSize.height()
        );

        return new ResolvedLayout(
                resolvedX,
                resolvedY,
                resolvedSize.width(),
                resolvedSize.height()
        );
    }

    public record ResolvedLayout(
            double x,
            double y,
            double width,
            double height
    ) {
        public ResolvedLayout {
            validate(x, "x");
            validate(y, "y");
            validate(width, "width");
            validate(height, "height");
        }

        /**
         * 指定座標が配置領域内にあるか判定する。
         *
         * @param px 判定対象X座標
         * @param py 判定対象Y座標
         * @return 領域内ならtrue
         */
        public boolean contains(double px, double py) {
            return px >= x
                    && px < x + width
                    && py >= y
                    && py < y + height;
        }

        private static void validate(double value, String name) {
            if (!Double.isFinite(value))
                throw new IllegalArgumentException(name + " must be finite.");
        }
    }
}

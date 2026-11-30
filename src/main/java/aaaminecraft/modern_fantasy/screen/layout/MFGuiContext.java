package aaaminecraft.modern_fantasy.screen.layout;

import net.minecraft.client.gui.GuiGraphics;

import java.util.Objects;

/**
 * GUIコンポーネントに渡す描画・入力環境情報。
 *
 * <p>
 *     描画コンテキスト、マウス位置、描画フレーム情報、
 *     親コンポーネントの領域を保持する。
 * </p>
 *
 * <p>
 *     GUIコンポーネントはこのクラスを通じて、
 *     描画環境や入力状態にアクセスする。
 * </p>
 * @param graphics MinecraftのGUI描画コンテキスト
 * @param mouseX マウスのX座標
 * @param mouseY マウスのY座標
 * @param partialTick 描画フレームの部分tick値
 * @param parentBounds 親コンポーネントの領域
 */
public record MFGuiContext(
        GuiGraphics graphics,
        double mouseX,
        double mouseY,
        float partialTick,
        Bounds parentBounds
) {

    /**
     * コンテキスト生成時の値を検証する。
     */
    public MFGuiContext {
        Objects.requireNonNull(graphics, "Graphics must not be null.");
        Objects.requireNonNull(parentBounds, "ParentBounds must not be null.");

        if (!Double.isFinite(mouseX) || !Double.isFinite(mouseY))
            throw new IllegalArgumentException("Mouse coordinates must be finite.");

        if (!Float.isFinite(partialTick))
            throw new IllegalArgumentException("Partial tick must be finite.");
    }

    /**
     * 指定した配置情報を親領域とする子コンテキストを生成する。
     *
     * @param bounds 子コンポーネントの領域
     * @return 新しい描画コンテキスト
     */
    public MFGuiContext withParentBounds(Bounds bounds) {
        return new MFGuiContext(
                graphics,
                mouseX,
                mouseY,
                partialTick,
                bounds
        );
    }

    /**
     * マウスカーソルが指定領域内にあるか判定する。
     *
     * @param bounds 判定対象領域
     * @return 領域内ならtrue
     */
    public boolean isMouseOver(Bounds bounds) {
        Objects.requireNonNull(bounds, "Bounds must not be null.");
        return bounds.contains(mouseX, mouseY);
    }

    /**
     * マウスカーソルが現在の親領域内にあるか判定する。
     *
     * @return 親領域内ならtrue
     */
    public boolean isMouseOverParent() {
        return isMouseOver(parentBounds);
    }

    /**
     * GUI上の短径領域を表す不変データ。
     *
     * @param x X座標
     * @param y Y座標
     * @param width 幅
     * @param height 高さ
     */
    public record Bounds(
        double x,
        double y,
        double width,
        double height
    ) {

        public Bounds {
            if (!Double.isFinite(x)
                    || !Double.isFinite(y)
                    || !Double.isFinite(width)
                    || !Double.isFinite(height)) {
                throw new IllegalArgumentException("Bounds values must be finite.");
            }

            if (width < 0.0 ||  height < 0.0)
                throw new IllegalArgumentException("Bounds dimensions must be non-negative.");
        }

        /**
         * 指定座標が領域内にあるか判定する。
         *
         * @param pointX 判定対象X座標
         * @param pointY 判定対象Y座標
         * @return 領域内ならtrue
         */
        public boolean contains(double pointX, double pointY) {
            return pointX >= x
                    && pointX < x + width
                    && pointY >= y
                    && pointY < y + height;
        }
    }
}

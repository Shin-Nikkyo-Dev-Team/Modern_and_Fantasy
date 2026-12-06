package aaaminecraft.modern_fantasy.libs.gui_framework.layout;

/**
 * GUIコンポーネントのサイズを定義するクラス。
 *
 * <p>
 *     固定サイズと親領域に対する割合サイズをサポートする。
 * </p>
 *
 * <p>
 *     割合は0.0から1.0までの値で指定する。
 *     例えば0.5は親領域の50%を意味する。
 * </p>
 */
public final class MFGuiSize {

    // サイズ指定方式
    public enum SizeType {
        /** 論理ピクセルによる固定サイズ。 */
        FIXED,
        /** 親領域に対する割合サイズ。 */
        PERCENTAGE
    }

    private final SizeType type;
    private final double width;
    private final double height;

    private MFGuiSize(
            SizeType type,
            double width,
            double height
    ) {
        if (type == null)
            throw new IllegalArgumentException("Size type muse not be null.");

        validateDimension(width, "width");
        validateDimension(height, "height");

        if (type == SizeType.PERCENTAGE
        && (width > 1.0 || height > 1.0)
        ) throw new IllegalArgumentException("Percentage values must be between 0.0 and 1.0.");

        this.type = type;
        this.width = width;
        this.height = height;
    }

    /**
     * 固定サイズを生成する。
     *
     * @param width 幅
     * @param height 高さ
     * @return 固定サイズ
     */
    public static MFGuiSize fixed(double width, double height) {
        return new MFGuiSize(SizeType.FIXED, width, height);
    }

    /**
     * 親領域に対する割合サイズを生成する。
     *
     * @param width 幅の割合
     * @param height 高さの割合
     * @return 割合サイズ
     */
    public static MFGuiSize percentage(double width, double height) {
        return new MFGuiSize(SizeType.PERCENTAGE, width, height);
    }

    /**
     * サイズを親領域に基づいて解決する。
     *
     * @param parentWidth 親領域の幅
     * @param parentHeight 親領域の高さ
     * @return 解決済みサイズ
     */
    public ResolvedSize resolve(
            double parentWidth,
            double parentHeight
    ) {
        validateDimension(parentWidth, "parentWidth");
        validateDimension(parentHeight, "parentHeight");

        return switch (type) {
            case FIXED -> new ResolvedSize(width, height);

            case PERCENTAGE -> new ResolvedSize(
                    parentWidth * width,
                    parentHeight * height
            );
        };
    }

    public SizeType getType() {
        return type;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    /**
     * サイズ解決後の値を保持するレコード。
     *
     * @param width 解決済み幅
     * @param height 解決済み高さ
     */
    public record ResolvedSize(
            double width,
            double height
    ) {
        public ResolvedSize {
            validateDimension(width, "width");
            validateDimension(height, "height");
        }
    }

    /**
     * サイズ値が有限かつ0以上であることを検証する。
     */
    private static void validateDimension(
            double value,
            String name
    ) {
        if (!Double.isFinite(value) || value < 0.0) {
            throw new IllegalArgumentException(name + " must be finite and non-negative.");
        }
    }

}

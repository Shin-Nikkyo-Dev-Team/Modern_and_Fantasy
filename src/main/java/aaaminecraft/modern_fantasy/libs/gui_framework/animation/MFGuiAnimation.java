package aaaminecraft.modern_fantasy.libs.gui_framework.animation;

import java.util.Objects;

/**
 * GUIコンポーネントの数値アニメーションを管理する。
 *
 * <p>開始値から終了値までを指定時間で補間する。</p>
 * <p>位置・サイズ・透明度などの数値プロパティに対応する。</p>
 */
public class MFGuiAnimation {

    /**
     * アニメーション対象のプロパティ。
     */
    public enum Property {
        POSITION_X,
        POSITION_Y,
        WIDTH,
        HEIGHT,
        OPACITY
    }

    /**
     * アニメーションの補間方式。
     */
    public enum Easing {
        /** 一定速度 */
        LINEAR,

        /** 徐々に加速 */
        EASE_IN,

        /** 徐々に減速 */
        EASE_OUT,

        /** 徐々に加速して減速 */
        EASE_IN_OUT
    }

    /**
     * アニメーション対象
     */
    private final Property property;

    /**
     *  開始値
     */
    private final double startValue;

    /**
     *  終了値
     */
    private final double endValue;

    /**
     *  再生時間（Tick）
     */
    private final double durationTicks;

    /**
     *  補間方式
     */
    private final Easing easing;

    /**
     *  経過時間
     */
    private double elapsedTicks;

    /**
     *  再生状態
     */
    private boolean playing;

    /**
     *  完了状態
     */
    private boolean finished;

    public MFGuiAnimation(
            Property property,
            double startValue,
            double endValue,
            double durationTicks,
            Easing easing
    ) {
        this.property = Objects.requireNonNull(property, "Property must not be null.");
        this.easing = Objects.requireNonNull(easing, "Easing must not be null.");

        if (!Double.isFinite(startValue) || !Double.isFinite(endValue))
            throw new IllegalArgumentException("Animation values must be finite.");

        if (!Double.isFinite(durationTicks) || durationTicks <= 0)
            throw new IllegalArgumentException("Duration must be finite and greater than zero.");

        validateValue(property, startValue);
        validateValue(property, endValue);

        this.startValue = startValue;
        this.endValue = endValue;
        this.durationTicks = durationTicks;

        this.elapsedTicks = 0.0;
        this.playing = true;
        this.finished = false;
    }

    /**
     * アニメーションを更新する。
     *
     * @param deltaTicks 経過Tick数
     */
    public void tick(float deltaTicks) {
        if (!Float.isFinite(deltaTicks) || deltaTicks < 0)
            throw new IllegalArgumentException("Delta ticks must be finite and non-negative.");

        if (!playing || finished) return;

        elapsedTicks = Math.min(
                elapsedTicks + deltaTicks,
                durationTicks
        );

        if (elapsedTicks >= durationTicks) {
            elapsedTicks = durationTicks;
            playing = false;
            finished = true;
        }
    }

    /**
     * 現在のアニメーション値を取得する。
     *
     * @return 補間後の数値
     */
    public double getValue() {
        double progress = getProgress();
        double easedProgress = applyEasing(progress);

        return startValue + (endValue - startValue) * easedProgress;
    }

    /**
     * アニメーションの進行率を取得する。
     *
     * @return 0.0～1.0
     */
    public double getProgress() {
        return Math.min(1.0, elapsedTicks / durationTicks);
    }

    /**
     * 補間方式を適用する。
     */
    private double applyEasing(double progress) {
        return switch (easing) {
            case LINEAR -> progress;
            case EASE_IN -> progress * progress;
            case EASE_OUT -> 1.0 - (1.0 - progress) * (1.0 - progress);
            case EASE_IN_OUT -> {
                if (progress < 0.5) yield 2.0 * progress * progress;
                yield 1.0 - Math.pow(-2.0 * progress + 2.0, 2.0) / 2.0;
            }
        };
    }

    /**
     * アニメーションを停止する。
     */
    public void stop() {
        playing = false;
    }

    /**
     * アニメーションを最初から再生する。
     */
    public void play() {
        elapsedTicks = 0.0;
        playing = true;
        finished = false;
    }

    /**
     * プロパティに応じた数値範囲を検証する。
     */
    private static void validateValue(Property property, double value) {
        if ((property == Property.WIDTH || property == Property.HEIGHT) && value < 0)
            throw new IllegalArgumentException("Size must not be negative.");

        if (property == Property.OPACITY && (value < 0.0 || value > 1.0))
            throw new IllegalArgumentException("Opacity must be between 0.0 and 1.0.");
    }

    public Property getProperty() {
        return property;
    }

    public double getStartValue() {
        return startValue;
    }

    public double getEndValue() {
        return endValue;
    }

    public double getDurationTicks() {
        return durationTicks;
    }

    public Easing getEasing() {
        return easing;
    }

    public boolean isPlaying() {
        return playing;
    }

    public boolean isFinished() {
        return finished;
    }
}

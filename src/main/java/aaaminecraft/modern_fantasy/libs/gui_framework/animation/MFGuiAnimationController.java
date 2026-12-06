package aaaminecraft.modern_fantasy.libs.gui_framework.animation;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * GUIアニメーションの再生管理を行う。
 *
 * <p>複数のプロパティに対するアニメーションを同時に管理する。</p>
 * <p>同じプロパティに新しいアニメーションを登録した場合、
 * 既存のアニメーションを置き換える。</p>
 */
public class MFGuiAnimationController {

    /** プロパティごとのアニメーション */
    private final Map<MFGuiAnimation.Property, MFGuiAnimation> animations =
            new EnumMap<>(MFGuiAnimation.Property.class);

    /**
     * アニメーションを登録する。
     *
     * @param animation 登録するアニメーション
     */
    public void play(MFGuiAnimation animation) {
        Objects.requireNonNull(animation, "Animation must not be null.");

        animation.play();
        animations.put(animation.getProperty(), animation);
    }

    /**
     * 登録されているアニメーションを更新する。
     *
     * @param deltaTicks 経過Tick数
     */
    public void tick(float deltaTicks) {
        for (MFGuiAnimation animation : animations.values()) {
            animation.tick(deltaTicks);
        }
    }

    /**
     * プロパティの現在値を取得する。
     *
     * <p>アニメーションが登録されていない場合は既定値を返す。</p>
     *
     * @param property 対象プロパティ
     * @param defaultValue 既定値
     * @return 現在値
     */
    public double getValue(
            MFGuiAnimation.Property property,
            double defaultValue
    ) {
        Objects.requireNonNull(property, "Property must not be null.");

        MFGuiAnimation animation = animations.get(property);

        if (animation == null) return defaultValue;
        return animation.getValue();
    }

    /**
     * 指定したプロパティのアニメーションを停止する。
     *
     * @param property 対象プロパティ
     */
    public void stop(MFGuiAnimation.Property property) {
        MFGuiAnimation animation = animations.get(property);

        if (animation != null) {
            animation.stop();
        }
    }

    /**
     * 指定したプロパティのアニメーションを削除する。
     *
     * @param property 対象プロパティ
     */
    public void remove(MFGuiAnimation.Property property) {
        animations.remove(property);
    }

    /**
     * すべてのアニメーションを削除する。
     */
    public void clear() {
        animations.clear();
    }

    /**
     * 指定したプロパティのアニメーションを取得する。
     *
     * @param property 対象プロパティ
     * @return アニメーション。未登録の場合は空
     */
    public Optional<MFGuiAnimation> getAnimation(
            MFGuiAnimation.Property property
    ) {
        Objects.requireNonNull(property, "Property must not be null.");
        return Optional.ofNullable(animations.get(property));
    }

    /**
     * アニメーションが再生中か確認する。
     *
     * @param property 対象プロパティ
     * @return 再生中の場合true
     */
    public boolean isAnimating(MFGuiAnimation.Property property) {
        MFGuiAnimation animation = animations.get(property);

        return animation != null && animation.isPlaying();
    }

    /**
     * 管理中のアニメーション数を取得する。
     *
     * @return アニメーション数
     */
    public int getAnimationCount() {
        return animations.size();
    }
}

package aaaminecraft.modern_fantasy.libs.gui_framework.component;

import java.util.Optional;

/**
 * GUIツールチップの表示タイミングを管理するクラス。
 *
 * <p>
 *     コンポーネントのホバー状態に応じて系かTickを管理し、
 *     設置された待機時間を超えた場合にツールチップを表示可能とする。
 * </p>
 */
public final class MFGuiTooltipManager {

    /**
     * 現在ホバー中のコンテキスト。
     */
    private MFGuiComponent hoveredComponent;

    /**
     * ホバー開始時間からの経過Tick数。
     */
    private int elapsedTicks;

    /**
     * ホバー対象を更新する。
     *
     * <p>
     *     対象が変化した場合、経過Tick数をリセットする。
     * </p>
     *
     * @param hoveredComponent 新しいホバー対象。nullの場合は解除。
     */
    public void setHoveredComponent(MFGuiComponent hoveredComponent) {
        if (hoveredComponent == null) return;

        this.hoveredComponent = hoveredComponent;
        elapsedTicks = 0;
    }

    /**
     * ツールチップの待機時間を更新する。
     */
    public void tick() {
        if (hoveredComponent == null
                || hoveredComponent.getTooltip() == null) {
            elapsedTicks = 0;
            return;
        }

        if (elapsedTicks < Integer.MAX_VALUE) elapsedTicks++;
    }

    /**
     * 現在ツールチップを表示できるか判定する。
     *
     * @return 表示可能なツールチップ。表示できない場合は空
     */
    public Optional<MFGuiTooltip> getVisibleTooltip() {
        if (hoveredComponent == null
                || hoveredComponent.isVisible()
                || hoveredComponent.isEnabled()) {
            return Optional.empty();
        }

        MFGuiTooltip tooltip = hoveredComponent.getTooltip();
        if (tooltip == null || elapsedTicks < tooltip.delayTick()) {
            return Optional.empty();
        }

        return Optional.of(tooltip);
    }

    /**
     * 現在のホバー経過Tick数を取得する。
     *
     * @return 経過Tick数
     */
    public int getElapsedTicks() {
        return elapsedTicks;
    }

    /**
     * 現在のホバー対象を取得する。
     *
     * @return ホバー対象。存在しない場合はnull
     */
    public MFGuiComponent getHoveredComponent() {
        return hoveredComponent;
    }

    /**
     * 管理状態をリセットする。
     */
    public void reset() {
        hoveredComponent = null;
        elapsedTicks = 0;
    }
}

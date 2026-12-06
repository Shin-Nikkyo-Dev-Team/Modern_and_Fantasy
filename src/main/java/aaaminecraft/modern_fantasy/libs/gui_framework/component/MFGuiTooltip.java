package aaaminecraft.modern_fantasy.libs.gui_framework.component;

import net.minecraft.network.chat.Component;

import java.util.List;
import java.util.Objects;

/**
 * GUIコンポーネントに設定するツールチップの定義。
 *
 * <p>
 *     表示内容と表示開始までの待機Tick数を保持する。
 *     実際の描画処理はGUI側の管理クラスが担当する。
 * </p>
 *
 * @param lines ツールチップに表示する文章
 * @param delayTick 表示開始までの待機Tick数
 */
public record MFGuiTooltip(
        List<Component> lines,
        int delayTick
) {

    /**
     * ツールチップ定義を生成する。
     *
     * @param lines 表示する文章
     * @param delayTick 表示開始までの待機Tick数
     */
    public MFGuiTooltip {
        Objects.requireNonNull(lines, "Tooltip lines cannot be null.");

        if (lines.isEmpty())
            throw new IllegalArgumentException("Tooltip must contain at least one line.");
        if (delayTick < 0)
            throw new IllegalArgumentException("Tooltip delay cannot be negative.");

        lines = List.copyOf(lines);
        for (Component line : lines) {
            Objects.requireNonNull(line, "Tooltip line cannot be null.");
        }
    }

    /**
     * 即時表示するツールチップを生成する。
     *
     * @param lines 表示する文章
     * @return ツールチップ定義
     */
    public static MFGuiTooltip immediate(Component... lines) {
        return new MFGuiTooltip(List.of(lines), 0);
    }

    /**
     * 待機時間付きのツールチップを生成する。
     *
     * @param delayTicks 表示時間までの待機Tick数
     * @param lines 表示する文章
     * @return ツールチップ定義
     */
    public static MFGuiTooltip delayed(
            int delayTicks,
            Component... lines
    ) {
        return new MFGuiTooltip(List.of(lines), delayTicks);
    }
}

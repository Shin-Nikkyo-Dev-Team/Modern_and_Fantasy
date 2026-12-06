package aaaminecraft.modern_fantasy.libs.gui_framework.event;

import java.util.Objects;

/**
 * GUiフレームワークで発生したイベントを示す不変データ。
 *
 * <p>
 *     マウス操作、キーボード操作、文字入力などの情報を保持する。
 * </p>
 *
 * <p>
 *     イベントの種類に応じて必要な情報だけを使用する。
 *     例えば、マウスクリックでは座標とボタン番号を使用し、
 *     キー入力ではキーコードと修飾キー情報を使用する。
 * </p>
 *
 * @param type イベントの種類
 * @param mouseX マウスのX座標
 * @param mouseY マウスのY座標
 * @param button マウスボタン番号
 * @param keyCode キーコード
 * @param scanCode スキャンコード
 * @param modifiers 修飾キー情報
 * @param scrollDeltaX 水平方向のスクロール量
 * @param scrollDeltaY 垂直方向のスクロール量
 * @param character 入力文字
 */
public record MFGuiEvent(
        MFGuiEventType type,
        double mouseX,
        double mouseY,
        int button,
        int keyCode,
        int scanCode,
        int modifiers,
        double scrollDeltaX,
        double scrollDeltaY,
        char character
) {
    public MFGuiEvent {
        Objects.requireNonNull(type, "Event type cannot be null.");

        if (!Double.isFinite(mouseX)
                || !Double.isFinite(mouseY)
                || !Double.isFinite(scrollDeltaX)
                ||  !Double.isFinite(scrollDeltaY)) {
            throw new IllegalArgumentException(
                    "Event coordinates and scroll values must be finite."
            );
        }
    }

    /**
     * マウスクリックイベントを生成する。
     *
     * @param mouseX マウスのX座標
     * @param mouseY マウスのY座標
     * @param button マウスボタン番号
     * @param modifiers 修飾キー情報
     * @return マウスクリックイベント
     */
    public static MFGuiEvent mouseClicked(
            double mouseX,
            double mouseY,
            int button,
            int modifiers
    ) {
        return new MFGuiEvent(
                MFGuiEventType.MOUSE_CLICKED,
                mouseX,
                mouseY,
                button,
                -1, -1,
                modifiers,
                0.0, 0.0,
                '\0'
        );
    }

    /**
     * マウス解放イベントを生成する。
     *
     * @param mouseX マウスのX座標
     * @param mouseY マウスのY座標
     * @param button マウスボタン番号
     * @param modifiers 修飾キー情報
     * @return マウス解放イベント
     */
    public static MFGuiEvent mouseReleased(
            double mouseX,
            double mouseY,
            int button,
            int modifiers
    ) {
        return new MFGuiEvent(
                MFGuiEventType.MOUSE_RELEASED,
                mouseX,
                mouseY,
                button,
                -1, -1,
                modifiers,
                0.0, 0.0,
                '\0'
        );
    }

    /**
     * マウス移動イベントを生成する。
     *
     * @param mouseX マウスのX座標
     * @param mouseY マウスのY座標
     * @return マウス移動イベント
     */
    public static MFGuiEvent mouseMoved(
            double mouseX,
            double mouseY
    ) {
        return new MFGuiEvent(
                MFGuiEventType.MOUSE_MOVED,
                mouseX,
                mouseY,
                -1, -1, -1,
                0, 0.0, 0.0,
                '\0'
        );
    }

    /**
     * マウススクロールイベントを生成する。
     *
     * @param mouseX マウスのX座標
     * @param mouseY マウスのY座標
     * @param scrollDeltaX 水平方向のスクロール量
     * @param scrollDeltaY 垂直方向のスクロール量
     * @return マウススクロールイベント
     */
    public static MFGuiEvent mouseScrolled(
            double mouseX,
            double mouseY,
            double scrollDeltaX,
            double scrollDeltaY
    ) {
        return new MFGuiEvent(
                MFGuiEventType.MOUSE_SCROLLED,
                mouseX,
                mouseY,
                -1, -1, -1,
                0,
                scrollDeltaX,
                scrollDeltaY,
                '\0'
        );
    }

    /**
     * キー押下イベントを生成する。
     *
     * @param keyCode キーコード
     * @param scanCode スキャンコード
     * @param modifiers 修飾キー情報
     * @return キー押下イベント
     */
    public static MFGuiEvent keyPressed(
            int keyCode,
            int scanCode,
            int modifiers
    ) {
        return new MFGuiEvent(
                MFGuiEventType.KEY_PRESSED,
                0.0,0.0,-1,
                keyCode,
                scanCode,
                modifiers,
                0.0, 0.0,
                '\0'
        );
    }

    /**
     * キー解放イベントを生成する。
     *
     * @param keyCode キーコード
     * @param scanCode スキャンコード
     * @param modifiers 修飾キー情報
     * @return キー解放イベント
     */
    public static MFGuiEvent keyReleased(
            int keyCode,
            int scanCode,
            int modifiers
    ) {
        return new MFGuiEvent(
                MFGuiEventType.KEY_RELEASED,
                0.0, 0.0, -1,
                keyCode,
                scanCode,
                modifiers,
                0.0, 0.0,
                '\0'
        );
    }

    /**
     * 文字入力イベントを生成する。
     *
     * @param character 入力文字
     * @param modifiers 修飾キー情報
     * @return 文字入力イベント
     */
    public static MFGuiEvent charTyped(
            char character,
            int modifiers
    ) {
        return new MFGuiEvent(
                MFGuiEventType.CHAR_TYPED,
                0.0,0.0, -1, -1, -1,
                modifiers,
                0.0, 0.0,
                character
        );
    }

    /**
     * マウスイベントか判定する。
     *
     * @return マウスイベントならtrue
     */
    public boolean isMouseEvent() {
        return switch (type) {
            case MOUSE_CLICKED,
                 MOUSE_RELEASED,
                 MOUSE_MOVED,
                 MOUSE_SCROLLED -> true;
            default -> false;
        };
    }

    /**
     * キーボードイベントか判定する。
     *
     * @return キーボードイベントならtrue
     */
    public boolean isKeyboardEvent() {
        return switch (type) {
            case KEY_PRESSED,
                 KEY_RELEASED,
                 CHAR_TYPED -> true;
            default -> false;
        };
    }
}

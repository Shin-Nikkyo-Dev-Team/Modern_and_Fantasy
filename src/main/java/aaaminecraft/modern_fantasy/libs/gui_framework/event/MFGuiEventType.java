package aaaminecraft.modern_fantasy.libs.gui_framework.event;

/**
 * GUIフレームワークで使用するイベントの種類
 *
 * <p>
 *     GUiコンポーネントへの入力や操作を分類するために使用する。
 * </p>
 *
 * <p>
 *     イベントの具体的な情報はMFGuiEventで管理し、
 *     この列挙型ではイベントの種類のみを定義する。
 * </p>
 */
public enum MFGuiEventType {

    /**
     * マウスボタンが押された
     */
    MOUSE_CLICKED,

    /**
     * マウスボタンが離された
     */
    MOUSE_RELEASED,

    /**
     * マウスカーソルが移動した
     */
    MOUSE_MOVED,

    /**
     * マウスホイールが操作された
     */
    MOUSE_SCROLLED,

    /**
     * キーが押された
     */
    KEY_PRESSED,

    /**
     * キーが離された
     */
    KEY_RELEASED,

    /**
     * 文字が入力された
     */
    CHAR_TYPED
}

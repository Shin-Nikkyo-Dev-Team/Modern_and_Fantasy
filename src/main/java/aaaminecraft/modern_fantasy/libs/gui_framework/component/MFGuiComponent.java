package aaaminecraft.modern_fantasy.libs.gui_framework.component;

import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiContext;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiLayout;

import java.util.Objects;

/**
 * すべてのGUIコンポーネントの基底クラス。
 *
 * <p>
 *     位置、サイズ、表示状態、操作可能状態などの
 *     共通情報と基本処理を管理する。
 * </p>
 *
 * <p>
 *     各コンポーネントはこのクラスを継承し、
 *     描画処理や入力処理などの必要な機能を実装する。
 * </p>
 */
public abstract class MFGuiComponent {

    /**
     * コンポーネントの識別ID。
     */
    private final String id;

    /**
     * コンポーネントの配置情報。
     */
    private MFGuiLayout layout;

    /**
     * コンポーネントに設定されたツールチップ。
     */
    private MFGuiTooltip tooltip;

    /**
     * コンポーネントの表示状態。
     */
    private boolean visible = true;

    /**
     * コンポーネントの操作可能状態。
     */
    private boolean enabled = true;

    /**
     * フォーカスを受け取れるかどうか。
     */
    private boolean focused;

    /**
     * フォーカスを取得できるかどうか。
     */
    private boolean focusable;

    /**
     * マウスカーソルがコンポーネント上にあるかどうか。
     */
    private boolean hovered;

    /**
     * コンポーネントの描画レイヤー。
     */
    private int layer;

    /**
     * GUIコンポーネントを作成する。
     *
     * @param id コンポーネント識別ID
     * @param layout 配置情報
     */
    protected MFGuiComponent(String id,  MFGuiLayout layout) {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("Component ID must not be null or blank.");

        this.id = id;
        this.layout = Objects.requireNonNull(layout,  "layout must not be null.");
    }

    /**
     * コンポーネントを描画する。
     *
     * @param context 描画コンテキスト
     */
    public abstract void render(MFGuiContext context);

    /**
     * コンポーネントを更新する。
     *
     * <p>
     *     アニメーションや表示状態の更新などに使用する。
     * </p>
     *
     * @param partialTick 描画フレームの部分Tick値
     */
    public void tick(float partialTick) {}

    /**
     * フォーカスを取得した時に呼び出される。
     *
     * <p>
     *     コンポーネント側で必要な初期化処理を実装する。
     * </p>
     */
    public void onFocusGained() {}

    /**
     * フォーカスを失った時に呼び出される。
     *
     * <p>
     *     コンポーネント側で必要な終了処理を実装する。
     * </p>
     */
    public void onFocusLost() {}

    /**
     * ホバー状態が変化した時に呼び出される。
     *
     * @param hovered 新しいホバー状態
     */
    public void onHoverChanged(boolean hovered) {}

    /**
     * マウスクリックイベントを処理する。
     *
     * @param context 入力コンテキスト
     * @param mouseX  マウスX座標
     * @param mouseY  マウスY座標
     * @param button  マウスボタン番号
     * @return イベントを処理した場合true
     */
    public boolean mouseClicked(
            MFGuiContext context,
            double mouseX,
            double mouseY,
            int button
    ) {
        return false;
    }

    /**
     * マウスボタン解放イベントを処理する。
     *
     * @param context 入力コンテキスト
     * @param mouseX  マウスX座標
     * @param mouseY  マウスY座標
     * @param button  マウスボタン番号
     * @return イベントを処理した場合true
     */
    public boolean mouseReleased(
            MFGuiContext context,
            double mouseX,
            double mouseY,
            int button
    ) {
        return false;
    }

    /**
     * マウス移動イベントを処理する。
     *
     * @param context　入力コンテキスト
     * @param mouseX  マウスX座標
     * @param mouseY  マウスY座標
     */
    public void mouseMoved(
            MFGuiContext context,
            double mouseX,
            double mouseY
    ) {
        // 標準では処理しない。
    }

    /**
     * マウススクロールイベントを処理する。
     *
     * @param context 入力コンテキスト
     * @param mouseX マウスX座標
     * @param mouseY マウスY座標
     * @param scrollDeltaX 水平方向のスクロール量
     * @param scrollDeltaY 垂直方向のスクロール量
     * @return イベントを処理した場合true
     */
    public boolean mouseScrolled(
            MFGuiContext context,
            double mouseX,
            double mouseY,
            double scrollDeltaX,
            double scrollDeltaY
    ) {
        return false;
    }

    /**
     * キー押下イベントを処理する。
     *
     * @param context   入力コンテキスト
     * @param keyCode   キーコード
     * @param scanCode  スキャンコード
     * @param modifiers 修飾キー情報
     * @return イベントを処理した場合true
     */
    public boolean keyPressed(
            MFGuiContext context,
            int keyCode,
            int scanCode,
            int modifiers
    ) {
        return false;
    }

    /**
     * キー解放イベントを処理する。
     *
     * @param context 入力コンテキスト
     * @param keyCode キーコード
     * @param scanCode スキャンコード
     * @param modifiers 修飾キー情報
     * @return イベントを処理した場合true
     */
    public boolean keyReleased(
            MFGuiContext context,
            int keyCode,
            int scanCode,
            int modifiers
    ) {
        return false;
    }

    /**
     * 文字入力イベントを処理する。
     *
     * @param context 入力コンテキスト
     * @param character 入力文字
     * @param modifiers 修飾キー情報
     * @return イベントを処理した場合true
     */
    public boolean charTyped(
            MFGuiContext context,
            char character,
            int modifiers
    ) {
        return false;
    }

    /**
     * コンポーネントの識別IDを取得する。
     */
    public String getId() {
        return id;
    }

    /**
     * 設定されているツールチップを取得する。
     *
     * @return ツールチップ。未設定の場合はnull
     */
    public MFGuiTooltip getTooltip() {
        return tooltip;
    }

    /**
     * ツールチップを設定する。
     *
     * @param tooltip ツールチップ。nullの場合は解除する
     */
    public void setTooltip(MFGuiTooltip tooltip) {
        this.tooltip = tooltip;
    }

    /**
     * フォーカスを受け取れるか取得する。
     *
     * @return フォーカス可能ならtrue
     */
    public boolean isFocused() {
        return focused;
    }

    /**
     * フォーカス可能かどうかを設定する。
     *
     * @param focused フォーカス可能にする場合はtrue
     */
    public void setFocused(boolean focused) {
        this.focused = focused;
    }

    /**
     * フォーカスを取得できるか取得する。
     *
     * @return フォーカス可能ならtrue
     */
    public boolean isFocusable() {
        return focusable;
    }

    /**
     * フォーカス可能かどうかを設定する。
     *
     * @param focusable フォーカス可能にする場合はtrue
     */
    public void setFocusable(boolean focusable) {
        this.focusable = focusable;
    }

    /**
     * マウスカーソルがコンポーネント上にあるか取得する。
     *
     * @return ホバー上ならtrue
     */
    public boolean isHovered() {
        return hovered;
    }

    /**
     * ホバーの状態を更新する。
     * <p>
     *     状態が変化した場合のみ通知を実行する。
     * </p>
     *
     * @param hovered 新しいホバー状態
     */
    public void setHovered(boolean hovered) {
        if (this.hovered == hovered) return;

        this.hovered = hovered;
        onHoverChanged(hovered);
    }

    /**
     * 配置情報を取得する。
     */
    public MFGuiLayout getLayout() {
        return layout;
    }

    /**
     * 配置情報を変更する。
     */
    public void setLayout(MFGuiLayout layout) {
        this.layout = Objects.requireNonNull(
                layout,
                "layout must not be null."
        );
    }

    /**
     * 配置情報を変更する。
     */
    public boolean isVisible() {
        return visible;
    }

    /**
     * 表示状態を変更する。
     */
    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    /**
     * 操作可能状態を取得する。
     */
    public boolean isEnabled() {
        return enabled;
    }

    /**
     * 操作可能状態を変更する。
     */
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    /**
     * 描画レイヤーを取得する。
     */
    public int getLayer() {
        return layer;
    }

    /**
     * 描画レイヤーを変更する。
     *
     * <p>値が大きいほど前面に描画する。</p>
     */
    public void setLayer(int layer) {
        this.layer = layer;
    }
}

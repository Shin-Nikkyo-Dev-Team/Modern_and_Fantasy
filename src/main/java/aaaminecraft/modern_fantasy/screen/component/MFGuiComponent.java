package aaaminecraft.modern_fantasy.screen.component;

import aaaminecraft.modern_fantasy.screen.layout.MFGuiContext;
import aaaminecraft.modern_fantasy.screen.layout.MFGuiLayout;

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
     * コンポーネントの表示状態。
     */
    private boolean visible = true;

    /**
     * コンポーネントの操作可能状態。
     */
    private boolean enabled = true;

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
     *
     * <p>
     *     アニメーションや表示状態の更新などに使用する。
     * </p>
     *
     * @param partialTick 描画フレームの部分Tick値
     */
    public void tick(float partialTick) {}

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

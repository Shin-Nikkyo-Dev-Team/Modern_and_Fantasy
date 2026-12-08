package aaaminecraft.modern_fantasy.libs.gui_framework.event;

import aaaminecraft.modern_fantasy.libs.gui_framework.component.MFGuiComponent;
import aaaminecraft.modern_fantasy.libs.gui_framework.component.MFGuiTooltipManager;
import aaaminecraft.modern_fantasy.libs.gui_framework.core.MFGuiDefinition;
import aaaminecraft.modern_fantasy.libs.gui_framework.core.MFGuiFocusManager;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiContext;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiLayout;
import org.jetbrains.annotations.NotNull;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * GUIイベントの振り分けを行うクラス。
 *
 * <p>
 * GUI定義に登録されたコンポーネントを対象に、
 * マウス・キーボードイベントを適切な順序で配送する。
 * </p>
 *
 * <p>
 * イベント処理はLayer値の降順で行う。
 * これにより、画面上で手前に描画されるコンポーネントが
 * 優先して入力を受ける。
 * </p>
 *
 */
public final class MFGuiEventHandler {

    private final MFGuiTooltipManager  tooltipManager = new MFGuiTooltipManager();
    private final MFGuiFocusManager focusManager;
    private MFGuiComponent captureComponent;
    private int captureButton = -1;
    private MFGuiComponent hoveredComponent;

    /**
     * イベントハンドラを生成する。
     */
    public MFGuiEventHandler() {
        this.focusManager = new  MFGuiFocusManager();
    }

    /**
     * フォーカス管理クラスを取得する。
     *
     * @return フォーカス管理クラス
     */
    public MFGuiFocusManager focusManager() {
        return focusManager;
    }

    /**
     * GUIイベントを各コンポーネントへ配送する。
     *
     * <p>
     * キーイベントはフォーカス中のコンポーネントだけに送信する。
     * マウスイベントは通常のコンポーネント探索を行う。
     * </p>
     *
     * @param definition GUI定義
     * @param context    描画・入力コンテキスト
     * @param event      発生したイベント
     * @return いずれかのコンポーネントがイベントを処理した場合true
     */
    public boolean handle(
            MFGuiDefinition definition,
            MFGuiContext context,
            MFGuiEvent event
    ) {
        Objects.requireNonNull(definition, "Definition cannot be null.");
        Objects.requireNonNull(context, "Context cannot be null.");
        Objects.requireNonNull(event, "Event cannot be null.");

        focusManager.validateFocus();
        validateCapture(definition);

        // マウス移動時にホバー対象を更新する
        if (event.type() == MFGuiEventType.MOUSE_MOVED) {
            updateHover(definition, context, event);
        }

        // キーボードイベントはフォーカス対象だけに送信する
        if (event.isKeyboardEvent()) {
            MFGuiComponent focused = focusManager
                    .getFocusedComponent()
                    .orElse(null);

            if (focused == null) return false;
            if (!definition.getComponents().contains(focused)) {
                focusManager.clearFocus();
                return false;
            }

            return dispatchToComponent(focused, context, event);
        }

        // キャプチャ中のコンポーネントにはマウス移動を優先して送る
        if (event.type() == MFGuiEventType.MOUSE_MOVED
                && captureComponent != null) {
            dispatchToCaptureComponent(captureComponent, context, event);
            return false;
        }

        // キャプチャ中のコンポーネントには範囲外でも解放を送る
        if (event.type() == MFGuiEventType.MOUSE_RELEASED
                && captureComponent != null
                && event.button() == captureButton) {

            MFGuiComponent focused = captureComponent;

            try {
                return dispatchToCaptureComponent(focused, context, event);
            } finally {
                captureComponent = null;
                captureButton = -1;
            }
        }

        // マウスイベントは上位レイヤーから探索する
        List<MFGuiComponent> components = definition.getComponents()
                .stream()
                .filter(MFGuiComponent::isVisible)
                .filter(MFGuiComponent::isEnabled)
                .sorted(Comparator.comparingInt(
                        MFGuiComponent::getLayer
                ).reversed())
                .toList();

        // クリック位置に応じてフォーカスを設定
        if (event.type() == MFGuiEventType.MOUSE_CLICKED) {
            MFGuiComponent clickedComponent = null;

            for (MFGuiComponent component : components) {
                if (isMouseOverComponent(component, context, event)){
                    clickedComponent = component;
                    break;
                }
            }

            if (clickedComponent != null
                    && clickedComponent.isFocused()) {
                focusManager.setFocus(clickedComponent);
            } else  {
                focusManager.clearFocus();
            }
        }

        // マウスイベントを上位レイヤーから探索する。
        for (MFGuiComponent component : components) {
            if (dispatchToComponent(component, context, event)) {

                // クリックしを処理したコンポーネントをキャプチャする
                if (event.type() == MFGuiEventType.MOUSE_CLICKED) {
                    captureComponent = component;
                    captureButton = event.button();
                }

                return true;
            }
        }

        return false;
    }

    /**
     * マウス座標が指定コンポーネントの範囲内にあるか判定する
     *
     * @param component 判定対象
     * @param context GUiコンテキスト
     * @param event マウスイベント
     * @return 範囲内ならtrue
     */
    private boolean isMouseOverComponent(
            MFGuiComponent component,
            MFGuiContext context,
            MFGuiEvent event
    ) {
        MFGuiContext.Bounds parentBounds = context.parentBounds();

        MFGuiLayout.ResolvedLayout resolved =
                component.getLayout().resolved(
                        parentBounds.x(),
                        parentBounds.y(),
                        parentBounds.width(),
                        parentBounds.height()
                );

        return new MFGuiContext.Bounds(
                resolved.x(),
                resolved.y(),
                resolved.width(),
                resolved.height()
        ).contains(event.mouseX(), event.mouseY());
    }

    /**
     * マウス座標に応じてホバー対象を更新する。
     *
     * <p>
     *     同時にホバー状態になるコンポーネントは一つだけとする。
     * </p>
     *
     * @param definition GUI定義
     * @param context GUIコンテキスト
     * @param event マウスイベント
     */
    private void updateHover(
            MFGuiDefinition definition,
            MFGuiContext context,
            MFGuiEvent event
    ) {
        MFGuiComponent newHoveredComponent = definition.getComponents()
                .stream()
                .filter(MFGuiComponent::isVisible)
                .filter(MFGuiComponent::isEnabled)
                .filter(component ->
                        isMouseOverComponent(component, context, event)
                ).sorted(Comparator.comparingInt(
                        MFGuiComponent::getLayer
                ).reversed())
                .findFirst()
                .orElse(null);

        if (hoveredComponent == newHoveredComponent) return;
        if (hoveredComponent != null) {
            hoveredComponent.setHovered(false);
        }

        hoveredComponent = newHoveredComponent;

        if (hoveredComponent != null) {
            hoveredComponent.setHovered(true);
        }

        // ツールチップの待機時間をリセット
        tooltipManager.setHoveredComponent(hoveredComponent);
    }

    /**
     * 指定コンポーネントへイベントを配送する。
     *
     * @param component 対象コンポーネント
     * @param context   元のコンテキスト
     * @param event     発生イベント
     * @return イベントを処理した場合true
     */
    private boolean dispatchToComponent(
            MFGuiComponent component,
            MFGuiContext context,
            MFGuiEvent event
    ) {
        MFGuiContext.Bounds componentBounds = getComponentBounds(component, context);

        // マウスイベントはコンポーネントの領域内でのみ処理する。
        if (event.isMouseEvent()
                && !componentBounds.contains(event.mouseX(), event.mouseY())) return false;

        MFGuiContext componentContext = context.withParentBounds(componentBounds);

        return switch (event.type()) {
            case MOUSE_CLICKED -> component.mouseClicked(
                    componentContext,
                    event.mouseX(),
                    event.mouseY(),
                    event.button());

            case MOUSE_RELEASED -> component.mouseReleased(
                    componentContext,
                    event.mouseX(),
                    event.mouseY(),
                    event.button());

            case MOUSE_MOVED -> {
                component.mouseMoved(
                        componentContext,
                        event.mouseX(),
                        event.mouseY());
                yield false;
            }

            case MOUSE_SCROLLED -> component.mouseScrolled(
                    componentContext,
                    event.mouseX(),
                    event.mouseY(),
                    event.scrollDeltaX(),
                    event.scrollDeltaY()
            );

            case KEY_PRESSED -> component.keyPressed(
                    componentContext,
                    event.keyCode(),
                    event.scanCode(),
                    event.modifiers()
            );

            case KEY_RELEASED -> component.keyReleased(
                    componentContext,
                    event.keyCode(),
                    event.scanCode(),
                    event.modifiers()
            );

            case CHAR_TYPED -> component.charTyped(
                    componentContext,
                    event.character(),
                    event.modifiers()
            );
        };
    }

    /**
     * マウスキャプチャ中のコンポーネントへイベントを送信する。
     *
     * <p>
     *     通常のイベント配送とは異なり、マウス座標がコンポーネントの
     *     範囲外であってもイベントを送信する。
     * </p>
     *
     * @param component 送信先コンポーネント
     * @param context GUIコンテキスト
     * @param event GUIイベント
     * @return イベントが処理された場合はtrue
     */
    private boolean dispatchToCaptureComponent(
            MFGuiComponent component,
            MFGuiContext context,
            MFGuiEvent event
    ) {
        MFGuiContext.Bounds componentBounds = getComponentBounds(component, context);

        MFGuiContext componentContext = context.withParentBounds(componentBounds);

        return switch (event.type()) {
            case MOUSE_RELEASED ->  component.mouseReleased(
                    componentContext,
                    event.mouseX(),
                    event.mouseY(),
                    event.button()
            );

            case MOUSE_MOVED ->  {
                component.mouseMoved(
                    componentContext,
                    event.mouseX(),
                    event.mouseY()
                );
                yield false;
            }

            default -> false;
        };
    }

    /**
     * マウスキャプチャ状態が有効かどうか確認する。
     *
     * @param definition GUI定義
     */
    private void validateCapture(MFGuiDefinition definition) {
        if (captureComponent == null) return;

        if (!definition.getComponents().contains(captureComponent)
                || !captureComponent.isVisible()
                || !captureComponent.isEnabled()) {
            captureComponent = null;
            captureButton = -1;
        }
    }

    /**
     * ホバー状態が有効か確認する。
     *
     * <p>
     *     GUI定義から削除されたコンポーネントや、
     *     非表示・無効化されたコンポーネントのホバーを解除する。
     * </p>
     *
     * @param definition GUI定義
     */
    private void validateHover(MFGuiDefinition definition) {
        if (hoveredComponent == null) return;

        if (!definition.getComponents().contains(hoveredComponent)
                || !hoveredComponent.isVisible()
                || !hoveredComponent.isEnabled()) {
            hoveredComponent.setHovered(false);
            hoveredComponent = null;

            tooltipManager.setHoveredComponent(null);
        }
    }

    private static MFGuiContext.@NotNull Bounds getComponentBounds(MFGuiComponent component, MFGuiContext context) {
        MFGuiContext.Bounds parentBounds = context.parentBounds();
        MFGuiLayout.ResolvedLayout resolved =
                component.getLayout().resolved(
                        parentBounds.x(),
                        parentBounds.y(),
                        parentBounds.width(),
                        parentBounds.height()
                );

        return new MFGuiContext.Bounds(
                resolved.x(),
                resolved.y(),
                resolved.width(),
                resolved.height()
        );
    }

    /**
     * ツールチップ管理クラスのGetter
     * @return ツールチップ管理クラス
     */
    public MFGuiTooltipManager getTooltipManager() {
        return tooltipManager;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (MFGuiEventHandler) obj;
        return Objects.equals(this.focusManager, that.focusManager);
    }

    @Override
    public int hashCode() {
        return Objects.hash(focusManager);
    }

    @Override
    public String toString() {
        return "MFGuiEventHandler[" +
                "focusManager=" + focusManager + ']';
    }

}

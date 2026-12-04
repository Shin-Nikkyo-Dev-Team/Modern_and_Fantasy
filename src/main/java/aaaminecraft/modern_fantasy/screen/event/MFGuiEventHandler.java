package aaaminecraft.modern_fantasy.screen.event;

import aaaminecraft.modern_fantasy.screen.component.MFGuiComponent;
import aaaminecraft.modern_fantasy.screen.core.MFGuiDefinition;
import aaaminecraft.modern_fantasy.screen.layout.MFGuiContext;
import aaaminecraft.modern_fantasy.screen.layout.MFGuiLayout;
import org.jetbrains.annotations.NotNull;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * GUIイベントの振り分けを行うクラス。
 *
 * <p>
 *     GUI定義に登録されたコンポーネントを対象に、
 *     マウス・キーボードイベントを適切な順序で配送する。
 * </p>
 *
 * <p>
 *     イベント処理はLayer値の降順で行う。
 *     これにより、画面上で手前に描画されるコンポーネントが
 *     優先して入力を受ける。
 * </p>
 */
public final class MFGuiEventHandler {

    /**
     * GUIイベントを各コンポーネントへ配送する。
     *
     * @param definition GUI定義
     * @param context 描画・入力コンテキスト
     * @param event 発生したイベント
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

        List<MFGuiComponent> components = definition.getComponents()
                .stream()
                .filter(MFGuiComponent::isVisible)
                .filter(MFGuiComponent::isEnabled)
                .sorted(Comparator.comparingInt(MFGuiComponent::getLayer).reversed())
                .toList();

        for (MFGuiComponent component : components) {
            if (dispatchToComponent(component, context, event)) return true;
        }

        return false;
    }

    /**
     * 指定コンポーネントへイベントを配送する。
     *
     * @param component 対象コンポーネント
     * @param context 元のコンテキスト
     * @param event 発生イベント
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
}

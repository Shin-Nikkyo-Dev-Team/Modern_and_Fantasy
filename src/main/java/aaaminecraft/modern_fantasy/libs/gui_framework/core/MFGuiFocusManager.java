package aaaminecraft.modern_fantasy.libs.gui_framework.core;

import aaaminecraft.modern_fantasy.libs.gui_framework.component.MFGuiComponent;

import java.util.Optional;

/**
 * GUIコンポーネントのフォーカス状態を管理する。
 *
 * <p>
 *     キーボード入力を受け取るコンポーネントを1つに限定するために使用する。
 *     フォーカスを持つコンポーネントは画面内で最大1つとする。
 * </p>
 */
public final class MFGuiFocusManager {

    private MFGuiComponent focusedComponent;

    /**
     * 現在フォーカスを持つコンポーネントを取得する。
     * @return フォーカス中のコンポーネント。存在しない場合は空。
     */
    public Optional<MFGuiComponent> getFocusedComponent() {
        return Optional.ofNullable(focusedComponent);
    }

    /**
     * 設定したコンポーネントにフォーカスを設定する。
     *
     * @param component フォーカス対象。nullの場合はフォーカスを解除できる。
     */
    public void setFocus(MFGuiComponent component) {
        if (component != null
                && (!component.isVisible() || !component.isEnabled())) {
            clearFocus();
            return;
        }

        // 同じコンポーネントなら通知を再実行しない。
        if (focusedComponent == component) return;

        // 以前のコンポーネントにフォーカス解除を通知
        if (focusedComponent != null) {
            focusedComponent.onFocusGained();
        }

        focusedComponent = component;

        // 新しいコンポーネントにフォーカス取得を通知
        if (focusedComponent != null) {
            focusedComponent.onFocusGained();
        }
    }

    /**
     * 現在のフォーカスを解除する。
     */
    public void clearFocus() {
        if (focusedComponent == null) return;

        focusedComponent.onFocusLost();
        focusedComponent = null;
    }

    /**
     * 指定したコンポーネントがフォーカスを持っているか判定する。
     *
     * @param component 判定対象
     * @return フォーカス中ならtrue
     */
    public boolean hasFocus(MFGuiComponent component) {
        return focusedComponent == component;
    }

    /**
     * 現在のフォーカス状態が有効か確認する。
     *
     * <p>
     *     フォーカス中のコンポーネントが非表示もしくは無効化されていた場合、
     *     自動的にフォーカスを解除する。
     * </p>
     */
    public void validateFocus() {
        if (focusedComponent != null
                && (!focusedComponent.isVisible()
                || !focusedComponent.isEnabled())) clearFocus();
    }
}

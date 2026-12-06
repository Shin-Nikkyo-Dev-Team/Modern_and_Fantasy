package aaaminecraft.modern_fantasy.libs.gui_framework.core;

import aaaminecraft.modern_fantasy.libs.gui_framework.component.MFGuiComponent;
import net.minecraft.resources.ResourceLocation;

import java.util.*;

/**
 * GUI全体の構成を定義するクラス。
 *
 * <p>
 *     GUIの基本サイズ、背景テクスチャ、
 *     GUIコンポーネント一覧を保持する。
 * </p>
 *
 * <p>
 *     BuilderパターンによってGUI定義を構築する。
 * </p>
 */
public final class MFGuiDefinition {

    /**
     * GUI識別ID。
     */
    private final String id;

    /**
     * GUIの幅。
     */
    private final int width;

    /**
     * GUIの高さ
     */
    private final int height;

    /**
     * 背景テクスチャ。
     */
    private final ResourceLocation background;

    /**
     * GUIコンポーネント一覧。
     */
    private final List<MFGuiComponent> components;

    private MFGuiDefinition(Builder builder) {
        this.id = builder.id;
        this.width = builder.width;
        this.height = builder.height;
        this.background = builder.background;

        validateComponentIds(builder.components);

        this.components = List.copyOf(builder.components);
    }

    /**
     * GUI定義のBuilderを生成する。
     *
     * @param id GUI識別ID
     * @return Builder
     */
    public static Builder builder(String id) {
        return new Builder(id);
    }

    /**
     * コンポーネントIDの重複を検証する。
     *
     * @param components 検証対象
     */
    private static void validateComponentIds(List<MFGuiComponent> components) {
        Set<String> ids = new HashSet<>();

        for (MFGuiComponent component : components) {
            Objects.requireNonNull(component, "GUI component must not be null");
            if (!ids.add(component.getId())) {
                throw new IllegalArgumentException("Duplicate GUI component ID: " + component.getId());
            }
        }
    }

    public String getId() {
        return id;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public ResourceLocation getBackground() {
        return background;
    }

    public List<MFGuiComponent> getComponents() {
        return components;
    }

    public static final class Builder {

        private final String id;
        private int width = 176;
        private int height = 166;

        private ResourceLocation background;

        private final List<MFGuiComponent> components = new ArrayList<>();

        private Builder(String id) {
            if (id == null || id.isBlank()) {
                throw new IllegalArgumentException(" GUI ID must not be null or blank");
            }

            this.id = id;
        }

        /**
         * GUI全体のサイズを設定する。
         *
         * @param width GUI幅
         * @param height GUI高さ
         * @return Builder
         */
        public Builder size(int width, int height) {
            if (width <= 0 || height <= 0) {
                throw new IllegalArgumentException(" GUI dimensions must be positive");
            }

            this.width = width;
            this.height = height;

            return this;
        }

        /**
         * 背景テクスチャを設定する。
         *
         * @param background 背景テクスチャのResourceLocation
         * @return Builder
         */
        public Builder background(ResourceLocation background) {
            this.background = Objects.requireNonNull(background,"Background must not be null");
            return this;
        }

        /**
         * GUIコンポーネントを追加する。
         *
         * @param component 追加するコンポーネント
         * @return Builder
         */
        public Builder component(MFGuiComponent component) {
            Objects.requireNonNull(component, "Component must not be null");

            if (components.stream().anyMatch(
                    exising -> exising.getId().equals(component.getId())
            )) throw new IllegalArgumentException("Duplicate GUI component ID: " + component.getId());

            components.add(component);
            return this;
        }

        /**
         * GUI定義を完成させる。
         *
         * @return 完成したGUI定義
         */
        public MFGuiDefinition build() {
            return new MFGuiDefinition(this);
        }
    }
}

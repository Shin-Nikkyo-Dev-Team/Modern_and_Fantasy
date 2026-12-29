/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.client.gui.page;

import net.minecraft.resources.ResourceLocation;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class MFGuiPageRegister {

    private final Map<ResourceLocation, IMFGuiPageRenderer> renderers = new HashMap<>();

    /**
     * GUIページをRendererに登録する。
     *
     * @param type GUIページの種類
     * @param renderer Renderer
     */
    public void register(ResourceLocation type, IMFGuiPageRenderer renderer) {

        Objects.requireNonNull(type, "[MF-GUI-PAGE-REGISTER-001] Type cannot be null. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
        Objects.requireNonNull(renderer, "[MF-GUI-PAGE-REGISTER-002] Renderer cannot be null. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");

        IMFGuiPageRenderer previous = renderers.putIfAbsent(type, renderer);

        if (previous != null) throw new IllegalArgumentException("[MF-GUI-PAGE-REGISTER-003] GUI Page Renderer already registered: " + type + ". If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
    }

    /**
     * GUIページRendererを取得する。
     *
     * @param type GUIページの種類
     * @return 登録済みRenderer。未登録の場合はnull。
     */
    public IMFGuiPageRenderer get(ResourceLocation type) {
        return renderers.get(type);
    }

    /**
     * GUIページRendererが登録されているか確認する。
     *
     * @param type GUIページの種類
     * @return 登録済みならtrue
     */
    public boolean contains(ResourceLocation type) {
        return renderers.containsKey(type);
    }
}

package aaaminecraft.modern_fantasy.common.event;

import aaaminecraft.modern_fantasy.common.logics.multiblock.MultiBlockResourceManager;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;

/**
 * @author Yuyuto - 12.12.2026
 * <br>
 * リソースのリロードを監視するイベントリスナー。
 */
public class AddReloadedResourceEvent implements ResourceManagerReloadListener {

    private final MultiBlockResourceManager manager;

    public AddReloadedResourceEvent(MultiBlockResourceManager manager){
        this.manager = manager;
    }
    /**
     * @param manager ResourceManager Instance
     */
    @Override
    public void onResourceManagerReload(ResourceManager manager) {
        this.manager.loadStructure(manager);
    }
}

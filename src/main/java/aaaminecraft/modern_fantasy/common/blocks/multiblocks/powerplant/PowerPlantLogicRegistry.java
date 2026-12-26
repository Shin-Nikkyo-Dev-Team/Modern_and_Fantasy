package aaaminecraft.modern_fantasy.common.blocks.multiblocks.powerplant;

import net.minecraft.resources.ResourceLocation;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class PowerPlantLogicRegistry {

    private final Map<ResourceLocation, Supplier<IPowerPlantLogic>> registry = new HashMap<>();

    /**
     * 発電施設ロジックを登録する。
     */
    public void register(ResourceLocation structureId, Supplier<IPowerPlantLogic> logic){

        if (registry.containsKey(structureId)) throw new IllegalStateException("[MF-MULTIBLOCK_REGISTER-001] Duplicate registration for PowerPlantLogic: " + structureId + ". If this error occurs during gameplay, please contact the developers of Modern and Fantasy or the developer of this add-on.");
        registry.put(structureId, logic);
    }

    /**
     * 構造IDに対応するLogicを取得する。
     */
    public IPowerPlantLogic get(ResourceLocation structureId) {
        Supplier<IPowerPlantLogic> supplier = registry.get(structureId);

        return supplier == null ? null : supplier.get();
    }
}

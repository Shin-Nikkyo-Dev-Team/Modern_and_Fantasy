package aaaminecraft.modern_fantasy.common.logics.energy.powerplant;

import net.minecraft.resources.ResourceLocation;

import java.util.HashMap;
import java.util.Map;

public class PowerPlantConfigs {

    private final Map<ResourceLocation, PowerPlantConfig> configs = new HashMap<>();

    /**
     * 発電施設の設定登録
     */
    public void register(ResourceLocation structureId, PowerPlantConfig config){

        if (configs.containsKey(structureId)) throw new IllegalArgumentException("[MF-POWERPLANT-004] Duplicate PowerPlantConfig registration: " + structureId + ". If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
        configs.put(structureId, config);
    }

    /**
     * 構造IDに対応する設定を取得する。
     */
    public PowerPlantConfig get(ResourceLocation structureId){
        return configs.get(structureId);
    }
}

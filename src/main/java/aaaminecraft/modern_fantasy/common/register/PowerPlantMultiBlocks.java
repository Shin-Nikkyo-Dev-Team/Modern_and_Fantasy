package aaaminecraft.modern_fantasy.common.register;

import aaaminecraft.modern_fantasy.MainEntrance;
import aaaminecraft.modern_fantasy.common.blocks.multiblocks.ThermalPowerPlantLogic;
import aaaminecraft.modern_fantasy.common.logics.energy.powerplant.PowerPlantConfig;
import net.minecraft.resources.ResourceLocation;

public class PowerPlantMultiBlocks {

    public static void register(MainEntrance entrance){

        ResourceLocation thermalId = new ResourceLocation(MainEntrance.MODID, "multiblocs/thermal_power_plant.json");

        entrance.getPowerPlantLogicRegistry().register(thermalId, ThermalPowerPlantLogic::new);

        entrance.getPowerPlantConfigs().register(
                thermalId,
                new PowerPlantConfig(
                        1000, // 最大発電量/t
                        10, // 基礎発電率
                        80 // 変換効率(%)
                ));
    }
}

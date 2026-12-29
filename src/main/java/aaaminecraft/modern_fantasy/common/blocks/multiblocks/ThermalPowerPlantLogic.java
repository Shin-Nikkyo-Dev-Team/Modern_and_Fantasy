package aaaminecraft.modern_fantasy.common.blocks.multiblocks;

import aaaminecraft.modern_fantasy.common.blocks.blockentities.ElectricGeneratorBlockEntity;
import aaaminecraft.modern_fantasy.common.blocks.multiblocks.powerplant.IPowerPlantLogic;
import aaaminecraft.modern_fantasy.common.blocks.multiblocks.powerplant.PowerPlantLogic;
import aaaminecraft.modern_fantasy.common.logics.rotation.IRotationSource;
import aaaminecraft.modern_fantasy.common.logics.thermal.ISteamTurbine;
import net.minecraft.server.level.ServerLevel;

public class ThermalPowerPlantLogic implements IPowerPlantLogic {

    private final PowerPlantLogic powerPlantLogic = new PowerPlantLogic();

    /**
     * 発電施設の処理。
     *
     * @param generator 発電機MasterBlockEntity
     * @param world     サーバーのワールド
     */
    @Override
    public void tick(ElectricGeneratorBlockEntity generator, ServerLevel world) {

        // 蒸気タービンを動作させる
        for (IRotationSource source : generator.getRotationSources()){
            if (source instanceof ISteamTurbine steamTurbine) steamTurbine.generateRotation();
        }

        // 共通発電処理へ渡す
        powerPlantLogic.tick(generator, world);
    }
}

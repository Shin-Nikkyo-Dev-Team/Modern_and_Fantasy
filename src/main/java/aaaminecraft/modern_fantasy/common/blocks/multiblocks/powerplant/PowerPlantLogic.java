package aaaminecraft.modern_fantasy.common.blocks.multiblocks.powerplant;

import aaaminecraft.modern_fantasy.common.blocks.blockentities.ElectricGeneratorBlockEntity;
import aaaminecraft.modern_fantasy.common.blocks.blockentities.EnergyExtractBlockEntity;
import aaaminecraft.modern_fantasy.common.logics.energy.powerplant.PowerPlantConfig;
import aaaminecraft.modern_fantasy.common.logics.rotation.IRotationSource;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;

import java.util.ArrayList;
import java.util.List;

public class PowerPlantLogic implements IPowerPlantLogic{

    /**
     * 回転動力1単位あたりの描画回転速度。
     * 単位:度/tick
     */
    private static final float ROTATION_SPEED_PER_UNIT = 0.5F;

    /**
     * 発電施設の処理。
     *
     * @param generator 発電機MasterBlockEntity
     * @param world     サーバーのワールド
     */
    @Override
    public void tick(ElectricGeneratorBlockEntity generator, ServerLevel world) {

        float visualRotationSpeed;
        if (!generator.canOperate()) return;

        PowerPlantConfig config = generator.getPowerPlantConfig();
        if (config == null) return;

        int conversionNumerator = config.baseConversionRate() * config.efficiencyPercent();
        int conversionDenominator = 100;
        if (conversionNumerator <= 0) return;

        // FE出力先の取得
        List<EnergyExtractBlockEntity> outputs = findEnergyOutputs(generator, world);
        if (outputs.isEmpty()) return;

        // 出力先が受け入れ可能なFE量をシミュレーション
        int acceptedEnergy = simulateEnergyAccepted(outputs, config.maxGenerationPerTick());
        if (acceptedEnergy <= 0) return;

        // 受け入れ可能なFE量から消費可能な回転量を算出
        int maxRotationByOutput = (acceptedEnergy * conversionDenominator) / conversionNumerator;

        // 発電上限から消費可能な回転量を算出
        int maxRotationByGenerator = (config.maxGenerationPerTick() * conversionDenominator / conversionNumerator);
        int remainingRotation = Math.min(maxRotationByOutput, maxRotationByGenerator);
        if (remainingRotation <= 0) return;

        // 回転動力を取得
        List<IRotationSource> sources = generator.getRotationSources();
        int consumedRotation = 0;

        // 構造登録順に回転動力を消費
        for (IRotationSource source : sources) {

            if (remainingRotation <= 0) break;
            int availableRotation = source.getStoredRotation();

            if (availableRotation <= 0) continue;
            int requestedRotation = Math.min(availableRotation, remainingRotation);
            int extractedRotation = source.extractRotation(requestedRotation);

            if (extractedRotation <= 0) continue;

            consumedRotation += extractedRotation;
            remainingRotation -= extractedRotation;
        }

        if (consumedRotation <= 0) return;

        // 実際に消費した回転量から発電FEを算出
        int generatedEnergy = (consumedRotation * conversionNumerator) / conversionDenominator;

        // FEを隣接機械へ出力
        distributeEnergy(outputs, generatedEnergy);

        // 消費した回転量から描画速度を設定。
        visualRotationSpeed = consumedRotation * ROTATION_SPEED_PER_UNIT;
        generator.setVisualRotationSpeed(visualRotationSpeed);
    }

    private void distributeEnergy(List<EnergyExtractBlockEntity> outputs, int energy) {

        int remainingEnergy = energy;
        for (EnergyExtractBlockEntity output : outputs){
            if (remainingEnergy <= 0) break;
            int received = output.receiveEnergy(remainingEnergy, false);

            remainingEnergy -= received;
        }
    }

    private int simulateEnergyAccepted(List<EnergyExtractBlockEntity> outputs, int maxEnergy) {

        int acceptedEnergy = 0;
        int remainingEnergy = maxEnergy;

        for (EnergyExtractBlockEntity output : outputs){
            if (remainingEnergy <= 0) break;
            int accepted = output.receiveEnergy(remainingEnergy, true);
            acceptedEnergy += accepted;
            remainingEnergy -= accepted;
        }

        return acceptedEnergy;
    }

    private List<EnergyExtractBlockEntity> findEnergyOutputs(ElectricGeneratorBlockEntity generator, ServerLevel world){

        List<EnergyExtractBlockEntity> outputs = new ArrayList<>();
        for (BlockPos pos : generator.getBlockMembers()){

            //noinspection deprecation
            if (!world.hasChunkAt(pos)) continue;
            BlockEntity be = world.getBlockEntity(pos);

            if (be instanceof EnergyExtractBlockEntity output) outputs.add(output);
        }

        return outputs;
    }
}

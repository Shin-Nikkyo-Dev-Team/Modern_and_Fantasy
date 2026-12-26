/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.blocks.multiblocks.powerplant;

import aaaminecraft.modern_fantasy.common.blocks.blockentities.ElectricGeneratorBlockEntity;
import net.minecraft.server.level.ServerLevel;

/**
 * 発電機ごとの処置を定義する共通Interface。
 */
public interface IPowerPlantLogic {

    /**
     * 発電施設の処理。
     * @param generator 発電機MasterBlockEntity
     * @param world サーバーのワールド
     */
    void tick(ElectricGeneratorBlockEntity generator, ServerLevel world);
}

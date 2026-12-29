/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.menus.gui.data;

import aaaminecraft.modern_fantasy.common.menus.gui.data.energy.MFEnergyStorageGuiData;

public interface IMFEnergyStorageGuiProvider {

    /**
     * Gets the current energy storage GUI data.
     * <br>
     * 現在のEnergyStorageのGUIDataを取得する。
     * @return Energy storage GUI Data
     * <br> EnergyStorageのGuiData
     */
    MFEnergyStorageGuiData getEnergyStorageGuiData();
}

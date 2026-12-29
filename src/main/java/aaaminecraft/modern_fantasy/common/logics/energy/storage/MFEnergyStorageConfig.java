/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.logics.energy.storage;

public record MFEnergyStorageConfig(int maxEnergyStored, int maxReceive, int maxExtract, boolean canReceive, boolean canExtract) {

    public MFEnergyStorageConfig {
        if (maxEnergyStored <= 0) throw new IllegalArgumentException("[MF-ENERGYSTORAGE-001] Maximum energy capacity must be positive. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
        if (maxReceive < 0) throw new IllegalArgumentException("[MF-ENERGYSTORAGE-002] Maximum receive amount cannot be negative. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
        if (maxExtract < 0) throw new IllegalArgumentException("[MF-ENERGYSTORAGE-003] Maximum extract amount cannot be negative. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
    }
}

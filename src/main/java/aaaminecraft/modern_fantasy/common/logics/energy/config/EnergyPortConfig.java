/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.logics.energy.config;

public record EnergyPortConfig(boolean allowInput, boolean allowOutput) {

    public EnergyPortConfig {
        if (allowInput && allowOutput)
            throw new IllegalArgumentException("[MF-ENERGY-001] The functions of a port's input and output terminals cannot overlap; they must be strictly unidirectional. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of the specific add-on in question.");
    }

    public boolean isConnected() {
        return allowInput || allowOutput;
    }

    public static EnergyPortConfig none() {
        return new EnergyPortConfig(false, false);
    }

    public static EnergyPortConfig input() {
        return new EnergyPortConfig(true, false);
    }

    public static EnergyPortConfig output() {
        return new EnergyPortConfig(false, true);
    }
}

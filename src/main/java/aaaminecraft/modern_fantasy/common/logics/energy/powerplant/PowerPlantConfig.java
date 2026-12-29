package aaaminecraft.modern_fantasy.common.logics.energy.powerplant;

public record PowerPlantConfig(int maxGenerationPerTick, int baseConversionRate, int efficiencyPercent) {

    public PowerPlantConfig {
        if (maxGenerationPerTick <= 0) throw new IllegalArgumentException("[MF-POWERPLANT-001] Maximum generation per tick must be positive. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
        if (baseConversionRate <= 0) throw new IllegalArgumentException("[MF-POWERPLANT-002] Base conversion rate must be positive. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
        if (efficiencyPercent <= 0 || efficiencyPercent > 100) throw new IllegalArgumentException("[MF-POWERPLANT-003] Efficiency must be between 1 and 100. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
    }

    public double getEffectiveConversionRate() {
        return baseConversionRate * (efficiencyPercent / 100.0);
    }
}

/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.menus.gui.data.tank;

import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;

public record MFTankGroupGuiData(List<MFTankGuiData> tanks) {

    public MFTankGroupGuiData {
        tanks = List.copyOf(Objects.requireNonNull(tanks, "[MF-TANK-GUI-003] Tanks cannot be null. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on."));
    }

    @Nullable
    public MFTankGuiData getTank(ResourceLocation tankId) {

        Objects.requireNonNull(tankId, "[MF-TANK-GUI-004] If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
        for (MFTankGuiData tank : tanks){
            if (tank.tankId().equals(tankId)) return tank;
        }

        return null;
    }

    public boolean isEmpty() {
        return tanks.isEmpty();
    }
}

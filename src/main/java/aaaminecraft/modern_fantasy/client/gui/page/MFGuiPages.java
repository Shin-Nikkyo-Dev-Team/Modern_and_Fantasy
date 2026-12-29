/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.client.gui.page;

import aaaminecraft.modern_fantasy.MainEntrance;
import aaaminecraft.modern_fantasy.client.gui.page.energy.EnergyStorageRenderer;
import aaaminecraft.modern_fantasy.client.gui.page.tank.TankStorageRenderer;
import net.minecraft.resources.ResourceLocation;

public class MFGuiPages {

    public static final MFGuiPageRegister REGISTER = new MFGuiPageRegister();

    private MFGuiPages(){}

    public static void register() {
        REGISTER.register(new ResourceLocation(MainEntrance.MODID, "energy_storage"), new EnergyStorageRenderer());
        REGISTER.register(new ResourceLocation(MainEntrance.MODID, "tank_storage"), new TankStorageRenderer());
    }
}

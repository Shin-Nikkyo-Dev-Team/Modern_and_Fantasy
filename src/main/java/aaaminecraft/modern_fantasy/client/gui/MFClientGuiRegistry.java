package aaaminecraft.modern_fantasy.client.gui;

import aaaminecraft.modern_fantasy.client.gui.screen.MFGuiScreen;
import aaaminecraft.modern_fantasy.common.register.MFMenuTypes;
import net.minecraft.client.gui.screens.MenuScreens;

public final class MFClientGuiRegistry {

    private MFClientGuiRegistry(){}

    public static void register(){
        MenuScreens.register(MFMenuTypes.MULTIBLOCK.get(), MFGuiScreen::new);
    }
}

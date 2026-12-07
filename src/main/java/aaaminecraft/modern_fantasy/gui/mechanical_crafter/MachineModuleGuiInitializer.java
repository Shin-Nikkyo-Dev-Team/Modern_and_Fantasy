package aaaminecraft.modern_fantasy.gui.mechanical_crafter;

import aaaminecraft.modern_fantasy.gui.mechanical_crafter.module.ExcavationGuiDefinition;
import aaaminecraft.modern_fantasy.gui.mechanical_crafter.module.MetalworkingGuiDefinition;
import aaaminecraft.modern_fantasy.gui.mechanical_crafter.module.ProcessionGuiDefinition;
import aaaminecraft.modern_fantasy.gui.mechanical_crafter.module.SmeltingGuiDefinition;

public final class MachineModuleGuiInitializer {

    private static boolean init;

    private MachineModuleGuiInitializer(){}

    /**
     * GUI定義を初期化する
     */
    public static void Initializer() {
        if (init) return;

        MachineModuleGuiRegistry.register(new ExcavationGuiDefinition());
        MachineModuleGuiRegistry.register(new MetalworkingGuiDefinition());
        MachineModuleGuiRegistry.register(new ProcessionGuiDefinition());
        MachineModuleGuiRegistry.register(new SmeltingGuiDefinition());

        init = true;
    }
}

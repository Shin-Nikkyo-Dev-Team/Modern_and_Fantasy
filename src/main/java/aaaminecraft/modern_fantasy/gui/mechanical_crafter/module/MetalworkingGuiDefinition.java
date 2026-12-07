package aaaminecraft.modern_fantasy.gui.mechanical_crafter.module;

import aaaminecraft.modern_fantasy.gui.mechanical_crafter.MachineModuleGuiContext;
import aaaminecraft.modern_fantasy.gui.mechanical_crafter.MachineModuleGuiDefinition;
import aaaminecraft.modern_fantasy.libs.gui_framework.component.MFGuiComponent;
import aaaminecraft.modern_fantasy.libs.gui_framework.component.label.MFGuiLabel;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiLayout;
import net.minecraft.network.chat.Component;

import java.util.List;

public final class MetalworkingGuiDefinition implements MachineModuleGuiDefinition {

    private static final String MODULE_ID =
            "modern_fantasy:metalworking";

    @Override
    public String getModuleId() {
        return MODULE_ID;
    }

    @Override
    public List<MFGuiComponent> createComponents(MachineModuleGuiContext context) {
        return List.of(new MFGuiLabel(
                "module_info",
                MFGuiLayout.fixed(8, 24, 160, 10),
                Component.literal("I:2 O:1 | Metalworking | STATUS: --")
        ));
    }
}

package aaaminecraft.modern_fantasy.gui.mechanical_crafter;

import aaaminecraft.modern_fantasy.libs.gui_framework.component.MFGuiComponent;
import aaaminecraft.modern_fantasy.libs.gui_framework.component.label.MFGuiLabel;
import aaaminecraft.modern_fantasy.libs.gui_framework.component.slot.MFGuiSlot;
import aaaminecraft.modern_fantasy.libs.gui_framework.core.MFGuiDefinition;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiLayout;
import aaaminecraft.modern_fantasy.logics.mechanical_crafter.module.MachineModuleDefinition;
import aaaminecraft.modern_fantasy.menu.MechanicalCrafterMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.List;
import java.util.Optional;

/**
 * Mechanical CrafterのGUI構築を担当するProvider.
 *
 * <p>
 *     共通GUIと装着中のモジュールに対応する
 *     固有GUIコンポーネントを統合する。
 * </p>
 */
public final class MechanicalCrafterGuiProvider {

    /**
     * GUI背景テクスチャ
     */
    private static final ResourceLocation BACKGROUND =
            new ResourceLocation(
                    "modern_fantasy",
                    "texture/gui/mechanical_crafter.png"
            );

    private MechanicalCrafterGuiProvider(){}

    /**
     * Mechanical CrafterのGUI定義を構築する。
     * @param menu 対象メニュー
     * @return GUI定義
     */
    public static MFGuiDefinition createDefinition(MechanicalCrafterMenu menu){
        MachineModuleGuiInitializer.Initializer();

        int height = menu.getPlayerInventoryY() + 32;

        MFGuiDefinition.Builder builder =
                MFGuiDefinition.builder("mechanical_crafter")
                        .size(176, height)
                        .background(BACKGROUND);

        for (int i = 0; i < menu.slots.size(); i++){
            builder.component(new MFGuiSlot(
                    "slot_" + i,
                    menu.getSlot(i)
            ));
        }

        Optional<MachineModuleDefinition> definition =
                menu.getBlockEntity().getModuleDefinition();

        if (definition.isEmpty()){
            addNoModuleComponent(builder);
            return builder.build();
        }

        MachineModuleDefinition module = definition.get();

        MachineModuleGuiContext context =
                new MachineModuleGuiContext(
                        module,
                        menu.getMachineSlotRows(),
                        menu.getPlayerInventoryY()
                );

        Optional<MachineModuleGuiDefinition> guiDefinition =
                MachineModuleGuiRegistry.get(module.id());

        if (guiDefinition.isEmpty()){
            addUnknownModuleComponent(builder, module);
            return builder.build();
        }

        List<MFGuiComponent> components =
                guiDefinition.get().createComponents(context);
        for (MFGuiComponent component : components){
            builder.component(component);
        }

        return builder.build();
    }

    private static void addUnknownModuleComponent(
            MFGuiDefinition.Builder builder,
            MachineModuleDefinition module
    ) {
        builder.component(new MFGuiLabel(
                "module_info",
                MFGuiLayout.fixed(8, 24, 160, 10),
                Component.literal("Unknown Module: " + module.id())
        ));
    }

    private static void addNoModuleComponent(MFGuiDefinition.Builder builder) {
        builder.component(new MFGuiLabel(
                "module_info",
                MFGuiLayout.fixed(8, 24, 160, 10),
                Component.literal("No module installed")
        ));
    }
}

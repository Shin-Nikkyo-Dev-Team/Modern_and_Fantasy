package aaaminecraft.modern_fantasy.common.register;

import aaaminecraft.modern_fantasy.MainEntrance;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class MFCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> REGISTER =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MainEntrance.MODID);

    public static final RegistryObject<CreativeModeTab> MODERN_OBJECT_TABS =
            REGISTER.register("modern_object_tab", () ->
                    CreativeModeTab.builder()
                            .icon(() -> new ItemStack(MFItems.CRUSHER_HUMMER.get()))
                            .title(Component.translatable("creativetab.modern_object_tab"))
                            .displayItems((parameters, output) -> {

                                output.accept(MFItems.CRUSHER_HUMMER.get());
                                output.accept(MFItems.CRUSHED_STONE.get());

                                output.accept(MFItems.BAUXITE.get());
                                output.accept(MFItems.TIN.get());
                                output.accept(MFItems.LEAD.get());
                                output.accept(MFItems.ZINC.get());
                                output.accept(MFItems.SILVER.get());
                                output.accept(MFItems.HALITE.get());
                                output.accept(MFItems.NICKEL.get());
                                output.accept(MFItems.SULFUR_CRYSTAL.get());
                                output.accept(MFItems.URANIUM.get());
                                output.accept(MFItems.ALUMINUM.get());

                                output.accept(MFBlocks.BAUXITE_ORE.get());
                                output.accept(MFBlocks.HALITE_ORE.get());
                                output.accept(MFBlocks.NICKEL_ORE.get());
                                output.accept(MFBlocks.SULFUR_ORE.get());
                                output.accept(MFBlocks.URANIUM_ORE.get());

                                output.accept(MFBlocks.THERMAL_BOILER);
                                output.accept(MFBlocks.THERMAL_BURNER);
                                output.accept(MFBlocks.STEAM_TURBINE);
                                output.accept(MFBlocks.ELECTRIC_GENERATOR);
                                output.accept(MFBlocks.ENERGY_EXTRACT_BLOCK);
                                output.accept(MFBlocks.MONITORING_SUPPLIER);
                            })
                            .build());

    public static final RegistryObject<CreativeModeTab> FANTASY_OBJECT_TABS =
            REGISTER.register("famtasy_object_tab", () ->
                    CreativeModeTab.builder()
                            .icon(() -> new ItemStack(MFItems.MAGICANIUM.get()))
                            .title(Component.translatable("creativetab.fantasy_object_tab"))
                            .displayItems((parameters, output) -> {

                                output.accept(MFItems.MAGICANIUM.get());
                            })
                            .build());

    private MFCreativeTabs(){}

    public static void register(IEventBus bus){
        REGISTER.register(bus);
    }
}

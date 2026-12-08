package aaaminecraft.modern_fantasy;

import aaaminecraft.modern_fantasy.block.MFBlocks;
import aaaminecraft.modern_fantasy.block.blockentity.MFBlockEntities;
import aaaminecraft.modern_fantasy.entity.MFEntities;
import aaaminecraft.modern_fantasy.item.MFCreativeTabs;
import aaaminecraft.modern_fantasy.item.MFItems;
import aaaminecraft.modern_fantasy.logics.mechanical_crafter.module.MachineModuleInitializer;
import aaaminecraft.modern_fantasy.menu.MFMenuTypes;
import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(MainEntrance.MODID)
public class MainEntrance {

    // Define mod id in a common place for everything to reference
    public static final String MODID = "modern_fantasy";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();

    public MainEntrance() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        MFCreativeTabs.register(modEventBus);
        MFItems.register(modEventBus);
        MFBlocks.register(modEventBus);
        MFBlockEntities.register(modEventBus);
        MFEntities.register(modEventBus);
        MFMenuTypes.register(modEventBus);
        modEventBus.addListener(this::commonSetup);

        MachineModuleInitializer.initialize();

        modEventBus.addListener(this::commonSetup);
        MinecraftForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);

    }

    private void commonSetup(final FMLCommonSetupEvent event) {
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS){
            event.accept(MFItems.CARBON_FIBER_BUNDLES);
            event.accept(MFItems.DRAGON_BLOOD_ORE);
            event.accept(MFItems.DIESEL_ENGINE);
            event.accept(MFItems.ELECTRONIC_CONTROL_BOARD);
            event.accept(MFItems.EXCAVATION_MODULE);
            event.accept(MFItems.FAIRY_FEATHERS);
            event.accept(MFItems.FORGED_ALLOY_PLATE);
            event.accept(MFItems.GENERAL_PURPOSE_ELECTRIC_MOTORS);
            event.accept(MFItems.HIGH_VOLTAGE_CAPACITOR);
            event.accept(MFItems.INDUSTRIAL_SENSOR);
            event.accept(MFItems.MAGIC_CORE);
            event.accept(MFItems.MAGICANIUM);
            event.accept(MFItems.METALWORKING_MODULE);
            event.accept(MFItems.MOONLIGHT_GRASS);
            event.accept(MFItems.OBSIDIAN_MAGIC_STONE);
            event.accept(MFItems.PHILOSOPHER_STONE_FRAGMENT);
            event.accept(MFItems.PRECISION_MACHINED_PARTS);
            event.accept(MFItems.QUANTUM_COMPUTATION_CORE);
            event.accept(MFItems.REFINED_ALLOY_PLATE);
            event.accept(MFItems.REINFORCED_POLYMER);
            event.accept(MFItems.SCIENTIFIC_PROCESSING_MODULE);
            event.accept(MFItems.SMALL_POWER_CELL);
            event.accept(MFItems.SMELTING_MODULE);
            event.accept(MFItems.SPIRIT_STONE);
            event.accept(MFItems.STAR_SILVER_ORE);
            event.accept(MFItems.WORLD_TREE_SAP);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            // Some client setup code
            LOGGER.info("HELLO FROM CLIENT SETUP");
            LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
        }
    }
}

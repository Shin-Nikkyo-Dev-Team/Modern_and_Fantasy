package aaaminecraft.modern_fantasy.item

import aaaminecraft.modern_fantasy.MainEntrance
import aaaminecraft.modern_fantasy.block.MFBlocks
import net.minecraft.core.registries.Registries
import net.minecraft.network.chat.Component
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.ItemStack
import net.minecraftforge.eventbus.api.IEventBus
import net.minecraftforge.registries.DeferredRegister
import net.minecraftforge.registries.RegistryObject

object MFCreativeTabs {
    @JvmField
    val CREATIVE_MODE_TABS: DeferredRegister<CreativeModeTab> =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MainEntrance.MODID)

    @JvmField
    @Suppress("unused")
    val MODERN_OBJECT_TABS: RegistryObject<CreativeModeTab> =
        CREATIVE_MODE_TABS.register("modern_object_tab") {
            CreativeModeTab.builder()
                .icon { ItemStack(MFItems.FORGED_ALLOY_PLATE.get()) }
                .title(Component.translatable("creativetab.modern_object_tab"))
                .displayItems { _, output ->
                    output.accept(MFItems.CRUSHER_HAMMER.get())
                    output.accept(MFItems.CRUSHED_STONE.get())
                    output.accept(MFItems.CARBON_FIBER_BUNDLES.get())
                    output.accept(MFItems.REFINED_ALLOY_PLATE.get())
                    output.accept(MFItems.FORGED_ALLOY_PLATE.get())
                    output.accept(MFItems.ELECTRONIC_CONTROL_BOARD.get())
                    output.accept(MFItems.SMALL_POWER_CELL.get())
                    output.accept(MFItems.INDUSTRIAL_SENSOR.get())
                    output.accept(MFItems.HIGH_VOLTAGE_CAPACITOR.get())
                    output.accept(MFItems.PRECISION_MACHINED_PARTS.get())
                    output.accept(MFItems.REINFORCED_POLYMER.get())
                    output.accept(MFItems.GENERAL_PURPOSE_ELECTRIC_MOTORS.get())
                    output.accept(MFItems.QUANTUM_COMPUTATION_CORE.get())
                    output.accept(MFItems.BAUXITE.get())
                    output.accept(MFItems.HALITE.get())
                    output.accept(MFItems.NICKEL.get())
                    output.accept(MFItems.SULFUR_CRYSTAL.get())
                    output.accept(MFItems.TUNGSTEN.get())
                    output.accept(MFItems.COBALT.get())
                    output.accept(MFItems.LITHIUM.get())
                    output.accept(MFItems.TITANIUM.get())
                    output.accept(MFItems.PLATINUM.get())
                    output.accept(MFItems.URANIUM.get())

                    output.accept(MFBlocks.DIESEL_ENGINE.get())
                    output.accept(MFBlocks.ELECTRICAL_CONTROL_PANEL.get())
                    output.accept(MFBlocks.MODERN_SMALL_GENERATOR.get())
                    output.accept(MFBlocks.COMBUSTION_GENERATOR.get())
                    output.accept(MFBlocks.BAUXITE_ORE.get())
                    output.accept(MFBlocks.HALITE_ORE.get())
                    output.accept(MFBlocks.NICKEL_ORE.get())
                    output.accept(MFBlocks.SULFUR_ORE.get())
                    output.accept(MFBlocks.TUNGSTEN_ORE.get())
                    output.accept(MFBlocks.COBALT_ORE.get())
                    output.accept(MFBlocks.LITHIUM_ORE.get())
                    output.accept(MFBlocks.TITANIUM_ORE.get())
                    output.accept(MFBlocks.PLATINUM_ORE.get())
                    output.accept(MFBlocks.URANIUM_ORE.get())
                    output.accept(MFBlocks.ITEM_CONVEYOR.get())
                    output.accept(MFBlocks.UNIVERSAL_DIGITAL_STORAGE.get())
                    output.accept(MFBlocks.ENERGY_CABLE.get())
                    output.accept(MFBlocks.PRIMITIVE_FURNACE.get())
                }
                .build()
        }

    @JvmField
    @Suppress("unused")
    val FANTASY_OBJECT_TABS: RegistryObject<CreativeModeTab> =
        CREATIVE_MODE_TABS.register("fantasy_object_tab") {
            CreativeModeTab.builder()
                .icon { ItemStack(MFItems.MAGICANIUM.get()) }
                .title(Component.translatable("creativetab.fantasy_object_tab"))
                .displayItems { _, output ->
                    output.accept(MFItems.MAGICANIUM.get())
                    output.accept(MFItems.SPIRIT_STONE.get())
                    output.accept(MFItems.DRAGON_BLOOD_ORE.get())
                    output.accept(MFItems.MOONLIGHT_GRASS.get())
                    output.accept(MFItems.STAR_SILVER_ORE.get())
                    output.accept(MFItems.MAGIC_CORE.get())
                    output.accept(MFItems.FAIRY_FEATHERS.get())
                    output.accept(MFItems.OBSIDIAN_MAGIC_STONE.get())
                    output.accept(MFItems.WORLD_TREE_SAP.get())
                    output.accept(MFItems.PHILOSOPHER_STONE_FRAGMENT.get())

                    output.accept(MFBlocks.MAGIC_REACTOR.get())
                    output.accept(MFBlocks.MAGIC_CONDUIT.get())
                    output.accept(MFBlocks.MAGICAL_POWER_CRYSTAL.get())
                    output.accept(MFBlocks.MAGIC_CIRCLE_STAND.get())
                    output.accept(MFBlocks.ALCHEMY_CAULDRON.get())
                    output.accept(MFBlocks.MAGIC_BOOK_SHELF.get())
                    output.accept(MFBlocks.SUMMONING_ALTAR.get())
                    output.accept(MFBlocks.SPIRIT_LANTERN.get())
                    output.accept(MFBlocks.ANCIENT_MAGIC_DEVICE.get())
                    output.accept(MFBlocks.ALTAR_WORLD_TREE.get())
                }
                .build()
        }

    @JvmStatic
    fun register(eventBus: IEventBus) {
        CREATIVE_MODE_TABS.register(eventBus)
    }
}

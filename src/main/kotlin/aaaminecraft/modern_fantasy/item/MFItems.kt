package aaaminecraft.modern_fantasy.item

import aaaminecraft.modern_fantasy.MainEntrance
import aaaminecraft.modern_fantasy.item.customs.MachineModuleItem
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.Item
import net.minecraftforge.eventbus.api.IEventBus
import net.minecraftforge.registries.DeferredRegister
import net.minecraftforge.registries.ForgeRegistries
import net.minecraftforge.registries.RegistryObject

object MFItems {
    @JvmField
    val ITEMS: DeferredRegister<Item> = DeferredRegister.create(ForgeRegistries.ITEMS, MainEntrance.MODID)

    // 現代アイテム系
    @JvmField
    val REFINED_ALLOY_PLATE = registerItem("refined_alloy_plate")
    @JvmField
    val FORGED_ALLOY_PLATE = registerItem("forged_alloy_plate")
    @JvmField
    val ELECTRONIC_CONTROL_BOARD = registerItem("electronic_control_board")
    @JvmField
    val SMALL_POWER_CELL = registerItem("small_power_cell")
    @JvmField
    val INDUSTRIAL_SENSOR = registerItem("industrial_sensor")
    @JvmField
    val HIGH_VOLTAGE_CAPACITOR = registerItem("high_voltage_capacitor")
    @JvmField
    val CARBON_FIBER_BUNDLES = registerItem("carbon_fiber_bundles")
    @JvmField
    val PRECISION_MACHINED_PARTS = registerItem("precision_machined_parts")
    @JvmField
    val REINFORCED_POLYMER = registerItem("reinforced_polymer")
    @JvmField
    val GENERAL_PURPOSE_ELECTRIC_MOTORS = registerItem("general_motors")
    @JvmField
    val QUANTUM_COMPUTATION_CORE = registerItem("quantum_core")

    @JvmField
    val EXCAVATION_MODULE = registerModuleItem("excavation_module", "excavation")
    @JvmField
    val SMELTING_MODULE = registerModuleItem("smelting_module", "smelting")
    @JvmField
    val SCIENTIFIC_PROCESSING_MODULE = registerModuleItem("scientific_processing_module", "scientific")
    @JvmField
    val METALWORKING_MODULE = registerModuleItem("metalworking_module", "metalworking")

    // 魔術アイテム系
    @JvmField
    val MAGICANIUM = registerItem("magicanium")
    @JvmField
    val SPIRIT_STONE = registerItem("spirit_stone")
    @JvmField
    val DRAGON_BLOOD_ORE = registerItem("dragon_blood_ore")
    @JvmField
    val MOONLIGHT_GRASS = registerItem("moonlight_grass")
    @JvmField
    val STAR_SILVER_ORE = registerItem("star_silver_ore")
    @JvmField
    val MAGIC_CORE = registerItem("magic_core")
    @JvmField
    val FAIRY_FEATHERS = registerItem("fairy_feathers")
    @JvmField
    val OBSIDIAN_MAGIC_STONE = registerItem("obsidian_magic_stone")
    @JvmField
    val WORLD_TREE_SAP = registerItem("world_tree_sap")
    @JvmField
    val PHILOSOPHER_STONE_FRAGMENT = registerItem("philosopher_stone_fragment")

    private fun registerItem(name: String): RegistryObject<Item> =
        ITEMS.register(name) { Item(Item.Properties()) }

    private fun registerModuleItem(name: String, moduleId: String): RegistryObject<Item> =
        ITEMS.register(name) {
            MachineModuleItem(
                Item.Properties(),
                resourceLocation(moduleId),
                setOf(resourceLocation("mechanical_crafter"))
            )
        }

    private fun resourceLocation(path: String): ResourceLocation =
        ResourceLocation.fromNamespaceAndPath(MainEntrance.MODID, path)

    @JvmStatic
    fun register(bus: IEventBus) {
        ITEMS.register(bus)
    }
}

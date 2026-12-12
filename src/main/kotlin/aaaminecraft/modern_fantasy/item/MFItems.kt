package aaaminecraft.modern_fantasy.item

import aaaminecraft.modern_fantasy.MainEntrance
import aaaminecraft.modern_fantasy.item.customs.CrusherHammerItem
import net.minecraft.world.item.Item
import net.minecraftforge.eventbus.api.IEventBus
import net.minecraftforge.registries.DeferredRegister
import net.minecraftforge.registries.ForgeRegistries
import net.minecraftforge.registries.RegistryObject

object MFItems {
    @JvmField
    val ITEMS: DeferredRegister<Item> = DeferredRegister.create(ForgeRegistries.ITEMS, MainEntrance.MODID)

    // 工業系
    @JvmField
    val CRUSHER_HAMMER: RegistryObject<CrusherHammerItem?>? =
        ITEMS.register("crusher_hammer") { CrusherHammerItem(Item.Properties()) }
    @JvmField
    val CRUSHED_STONE = registerItem("crushed_stone")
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
    // うち工業鉱石系
    @JvmField
    val BAUXITE = registerItem("bauxite")
    @JvmField
    val TIN = registerItem("tin")
    @JvmField
    val LEAD = registerItem("lead")
    @JvmField
    val ZINC = registerItem("zinc")
    @JvmField
    val NICKEL = registerItem("nickel")
    @JvmField
    val SILVER = registerItem("silver")
    @JvmField
    val PHOSPHORUS = registerItem("phosphorus")
    @JvmField
    val SULFUR = registerItem("sulfur")
    @JvmField
    val HALITE = registerItem("halite")
    @JvmField
    val MANGANESE = registerItem("manganese")
    @JvmField
    val CHROMIUM = registerItem("chromium")
    @JvmField
    val TUNGSTEN = registerItem("tungsten")
    @JvmField
    val COBALT = registerItem("cobalt")
    @JvmField
    val LITHIUM = registerItem("lithium")
    @JvmField
    val TITANIUM = registerItem("titanium")
    @JvmField
    val PLATINUM = registerItem("platinum")
    @JvmField
    val MAGNESIUM = registerItem("magnesium")
    @JvmField
    val URANIUM = registerItem("uranium")

    // 魔術系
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

    private fun registerItem(name: String, properties: Item.Properties = Item.Properties()): RegistryObject<Item> =
        ITEMS.register(name) { Item(properties) }

    @JvmStatic
    fun register(bus: IEventBus) {
        ITEMS.register(bus)
    }
}

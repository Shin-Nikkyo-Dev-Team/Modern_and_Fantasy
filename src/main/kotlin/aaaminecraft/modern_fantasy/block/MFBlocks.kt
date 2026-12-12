package aaaminecraft.modern_fantasy.block

import aaaminecraft.modern_fantasy.MainEntrance
import aaaminecraft.modern_fantasy.block.customs.*
import aaaminecraft.modern_fantasy.block.customs.industry.CombustionGeneratorBlock
import aaaminecraft.modern_fantasy.block.customs.industry.DieselEngineBlock
import aaaminecraft.modern_fantasy.block.customs.industry.ElectricControlPanelBlock
import aaaminecraft.modern_fantasy.block.customs.industry.EnergyCableBlock
import aaaminecraft.modern_fantasy.block.customs.industry.ItemConveyorBlock
import aaaminecraft.modern_fantasy.block.customs.industry.MotorBlock
import aaaminecraft.modern_fantasy.block.customs.industry.SolarGeneratorBlock
import aaaminecraft.modern_fantasy.block.customs.magic.AncientMagicDeviceBlock
import aaaminecraft.modern_fantasy.block.customs.magic.MagicBookShelfBlock
import aaaminecraft.modern_fantasy.block.customs.magic.MagicCircleStandBlock
import aaaminecraft.modern_fantasy.block.customs.magic.MagicConduitBlock
import aaaminecraft.modern_fantasy.block.customs.magic.MagicCrystalBlock
import aaaminecraft.modern_fantasy.block.customs.magic.MagicReactorBlock
import aaaminecraft.modern_fantasy.block.customs.ore.BauxiteOreBlock
import aaaminecraft.modern_fantasy.block.customs.ore.CobaltOreBlock
import aaaminecraft.modern_fantasy.block.customs.ore.HaliteOreBlock
import aaaminecraft.modern_fantasy.block.customs.ore.LithiumOreBlock
import aaaminecraft.modern_fantasy.block.customs.ore.NickelOreBlock
import aaaminecraft.modern_fantasy.block.customs.ore.PlatinumOreBlock
import aaaminecraft.modern_fantasy.block.customs.ore.SulfurOreBlock
import aaaminecraft.modern_fantasy.block.customs.ore.TitaniumOreBlock
import aaaminecraft.modern_fantasy.block.customs.ore.TungstenOreBlock
import aaaminecraft.modern_fantasy.block.customs.ore.UraniumOreBlock
import aaaminecraft.modern_fantasy.item.MFItems
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraftforge.eventbus.api.IEventBus
import net.minecraftforge.registries.DeferredRegister
import net.minecraftforge.registries.ForgeRegistries
import net.minecraftforge.registries.RegistryObject

object MFBlocks {
    @JvmField
    val BLOCKS: DeferredRegister<Block> = DeferredRegister.create(ForgeRegistries.BLOCKS, MainEntrance.MODID)

    // 機械系
    @JvmField
    val DIESEL_ENGINE =
        registerBlock("diesel_engine") { DieselEngineBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)) }
    @JvmField
    val ELECTRICAL_CONTROL_PANEL =
        registerBlock("electric_control_panel") { ElectricControlPanelBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)) }
    @JvmField
    val MODERN_SMALL_GENERATOR =
        registerBlock("modern_small_generator") { ModernSmallGeneratorBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)) }
    @JvmField
    val ITEM_CONVEYOR =
        registerBlock("item_conveyor") { ItemConveyorBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)) }
    @JvmField
    val UNIVERSAL_DIGITAL_STORAGE =
        registerBlock("universal_digital_storage") { UniversalDigitalStorageBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)) }
    @JvmField
    val ENERGY_CABLE = registerBlock("energy_cable") { EnergyCableBlock(BlockBehaviour.Properties.copy(Blocks.STONE)) }
    @JvmField
    val SOLAR_GENERATOR =
        registerBlock("solar_generator") { SolarGeneratorBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)) }
    @JvmField
    val COMBUSTION_GENERATOR =
        registerBlock("combustion_generator") { CombustionGeneratorBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)) }
    @JvmField
    val MOTOR = registerBlock("motor") { MotorBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)) }
    @JvmField
    val PRIMITIVE_FURNACE =
        registerBlock("primitive_furnace") { PrimitiveFurnaceBlock(BlockBehaviour.Properties.copy(Blocks.DECORATED_POT)) }

    //鉱石
    @JvmField
    val BAUXITE_ORE = registerBlock("bauxite_ore") {
        BauxiteOreBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(3.0f))
    }

    @JvmField
    val NICKEL_ORE = registerBlock("nickel_ore") {
        NickelOreBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(3.0f))
    }

    @JvmField
    val SULFUR_ORE = registerBlock("sulfur_ore") {
        SulfurOreBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(1.5f))
    }

    @JvmField
    val HALITE_ORE = registerBlock("halite_ore") {
        HaliteOreBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(2.0f))
    }

    @JvmField
    val TUNGSTEN_ORE = registerBlock("tungsten_ore") {
        TungstenOreBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(4.0f))
    }

    @JvmField
    val COBALT_ORE = registerBlock("cobalt_ore") {
        CobaltOreBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(3.0f))
    }

    @JvmField
    val LITHIUM_ORE = registerBlock("lithium_ore") {
        LithiumOreBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(2.5f))
    }

    @JvmField
    val TITANIUM_ORE = registerBlock("titanium_ore") {
        TitaniumOreBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(3.5f))
    }

    @JvmField
    val PLATINUM_ORE = registerBlock("platinum_ore") {
        PlatinumOreBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(4.0f))
    }

    @JvmField
    val URANIUM_ORE = registerBlock("uranium_ore") {
        UraniumOreBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(3.5f))
    }

    // 魔術・ファンタジー系
    @JvmField
    val MAGIC_REACTOR =
        registerBlock("magic_reactor") { MagicReactorBlock(BlockBehaviour.Properties.copy(Blocks.FURNACE)) }
    @JvmField
    val MAGIC_CONDUIT =
        registerBlock("magic_conduit") { MagicConduitBlock(BlockBehaviour.Properties.copy(Blocks.STONE)) }
    @JvmField
    val MAGICAL_POWER_CRYSTAL =
        registerBlock("magical_power_crystal") { MagicCrystalBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK)) }
    @JvmField
    val MAGIC_CIRCLE_STAND =
        registerBlock("magic_circle_stand") { MagicCircleStandBlock(BlockBehaviour.Properties.copy(Blocks.STONE)) }
    @JvmField
    val ALCHEMY_CAULDRON =
        registerBlock("alchemy_cauldron") { AlchemyCauldronBlock(BlockBehaviour.Properties.copy(Blocks.CAULDRON)) }
    @JvmField
    val MAGIC_BOOK_SHELF =
        registerBlock("magic_book_shelf") { MagicBookShelfBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)) }
    @JvmField
    val SUMMONING_ALTAR =
        registerBlock("summoning_altar") { SummoningAltarBlock(BlockBehaviour.Properties.copy(Blocks.STONE)) }
    @JvmField
    val SPIRIT_LANTERN =
        registerBlock("spirit_lantern") { SpiritLanternBlock(BlockBehaviour.Properties.copy(Blocks.LANTERN)) }
    @JvmField
    val ANCIENT_MAGIC_DEVICE =
        registerBlock("ancient_magic_device") { AncientMagicDeviceBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)) }
    @JvmField
    val ALTAR_WORLD_TREE =
        registerBlock("altar_world_tree") { AlterWorldTreeBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)) }

    private fun <T : Block> registerBlock(name: String, createBlock: () -> T): RegistryObject<T> {
        val block = BLOCKS.register(name) { createBlock() }
        MFItems.ITEMS.register(name) { BlockItem(block.get(), Item.Properties()) }
        return block
    }

    @JvmStatic
    fun register(bus: IEventBus) {
        BLOCKS.register(bus)
    }
}

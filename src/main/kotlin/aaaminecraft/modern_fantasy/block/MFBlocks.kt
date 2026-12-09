package aaaminecraft.modern_fantasy.block

import aaaminecraft.modern_fantasy.MainEntrance
import aaaminecraft.modern_fantasy.block.customs.*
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
import java.util.function.Supplier

object MFBlocks {
    val BLOCKS: DeferredRegister<Block?> = DeferredRegister.create<Block?>(ForgeRegistries.BLOCKS, MainEntrance.MODID)

    // 機械系
    @JvmField
    val DIESEL_ENGINE: RegistryObject<Block?> = registerBlock<Block?>(
        "diesel_engine",
        Supplier { DieselEngineBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)) })

    @JvmField
    val ELECTRICAL_CONTROL_PANEL: RegistryObject<Block?> = registerBlock<Block?>(
        "electric_control_panel",
        Supplier { ElectricControlPanelBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)) })

    @JvmField
    val MODERN_SMALL_GENERATOR: RegistryObject<Block?> = registerBlock<Block?>(
        "modern_small_generator",
        Supplier { ModernSmallGeneratorBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)) })

    @JvmField
    val MECHANICAL_CRAFTER: RegistryObject<Block?> = registerBlock<Block?>(
        "mechanical_crafter",
        Supplier { MechanicalCrafterBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)) })

    @JvmField
    val ITEM_CONVEYOR: RegistryObject<Block?> = registerBlock<Block?>(
        "item_conveyor",
        Supplier { ItemConveyorBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)) })

    @JvmField
    val UNIVERSAL_DIGITAL_STORAGE: RegistryObject<Block?> = registerBlock<Block?>(
        "universal_digital_storage",
        Supplier { UniversalDigitalStorageBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)) })

    @JvmField
    val ENERGY_CABLE: RegistryObject<Block?> = registerBlock<Block?>(
        "energy_cable",
        Supplier { EnergyCableBlock(BlockBehaviour.Properties.copy(Blocks.STONE)) })

    @JvmField
    val SOLAR_GENERATOR: RegistryObject<SolarGeneratorBlock?> = registerBlock<SolarGeneratorBlock?>(
        "solar_generator",
        Supplier { SolarGeneratorBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)) })

    @JvmField
    val COMBUSTION_GENERATOR: RegistryObject<CombustionGeneratorBlock?> = registerBlock<CombustionGeneratorBlock?>(
        "combustion_generator",
        Supplier { CombustionGeneratorBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)) })

    @JvmField
    val MOTOR: RegistryObject<Block?> = registerBlock<Block?>(
        "motor",
        Supplier { MotorBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)) })

    // 魔術・ファンタジー系
    @JvmField
    val MAGIC_REACTOR: RegistryObject<Block?> = registerBlock<Block?>(
        "magic_reactor",
        Supplier { MagicReactorBlock(BlockBehaviour.Properties.copy(Blocks.FURNACE)) }) // マジカニウム魔力炉

    @JvmField
    val MAGIC_CONDUIT: RegistryObject<Block?> = registerBlock<Block?>(
        "magic_conduit",
        Supplier { MagicConduitBlock(BlockBehaviour.Properties.copy(Blocks.STONE)) }) // マジカニウム魔力導管

    @JvmField
    val MAGICAL_POWER_CRYSTAL: RegistryObject<Block?> = registerBlock<Block?>(
        "magical_power_crystal",
        Supplier { MagicCrystalBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK)) }) // 魔力の結晶

    @JvmField
    val MAGIC_CIRCLE_STAND: RegistryObject<Block?> = registerBlock<Block?>(
        "magic_circle_stand",
        Supplier { MagicCircleStandBlock(BlockBehaviour.Properties.copy(Blocks.STONE)) })

    @JvmField
    val ALCHEMY_CAULDRON: RegistryObject<Block?> = registerBlock<Block?>(
        "alchemy_cauldron",
        Supplier { AlchemyCauldronBlock(BlockBehaviour.Properties.copy(Blocks.CAULDRON)) })

    @JvmField
    val MAGIC_BOOK_SHELF: RegistryObject<Block?> = registerBlock<Block?>(
        "magic_book_shelf",
        Supplier { MagicBookShelfBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)) })

    @JvmField
    val SUMMONING_ALTAR: RegistryObject<Block?> = registerBlock<Block?>(
        "summoning_altar",
        Supplier { SummoningAltarBlock(BlockBehaviour.Properties.copy(Blocks.STONE)) })

    @JvmField
    val SPIRIT_LANTERN: RegistryObject<Block?> = registerBlock<Block?>(
        "spirit_lantern",
        Supplier { SpiritLanternBlock(BlockBehaviour.Properties.copy(Blocks.LANTERN)) })

    @JvmField
    val ANCIENT_MAGIC_DEVICE: RegistryObject<Block?> = registerBlock<Block?>(
        "ancient_magic_device",
        Supplier { AncientMagicDeviceBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)) })

    @JvmField
    val ALTAR_WORLD_TREE: RegistryObject<Block?> = registerBlock<Block?>(
        "altar_world_tree",
        Supplier { AlterWorldTreeBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)) })

    private fun <T : Block?> registerBlock(name: String?, block: Supplier<T?>?): RegistryObject<T?> {
        val toReturn = BLOCKS.register<T?>(name, block)
        registerBlockItem<T?>(name, toReturn)
        return toReturn
    }

    private fun <T : Block?> registerBlockItem(name: String?, block: RegistryObject<T?>): RegistryObject<Item?> {
        return MFItems.ITEMS.register<Item?>(name, Supplier { BlockItem(block.get(), Item.Properties()) })
    }

    @JvmStatic
    fun register(bus: IEventBus?) {
        BLOCKS.register(bus)
    } // ここに書いちゃうけれど、Legend of FusionをこのMODか連携ストーリーMODに追加したい
}

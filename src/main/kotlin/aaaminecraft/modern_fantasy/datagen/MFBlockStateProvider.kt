package aaaminecraft.modern_fantasy.datagen

import aaaminecraft.modern_fantasy.MainEntrance
import aaaminecraft.modern_fantasy.block.MFBlocks
import aaaminecraft.modern_fantasy.block.customs.industry.EnergyCableBlock
import net.minecraft.data.PackOutput
import net.minecraft.world.level.block.Block
import net.minecraftforge.client.model.generators.BlockStateProvider
import net.minecraftforge.client.model.generators.ConfiguredModel
import net.minecraftforge.common.data.ExistingFileHelper

/**
 * # MFBlockStateProvider
 * MODブロックのblockstate、ブロックモデル、ブロックアイテムモデルを生成する。
 *
 * 通常の立方体モデルに加え、接続状態を持つケーブルはmultipart形式で定義する。
 *
 * ディーゼルエンジンとケーブルの専用モデルは既存ファイルを参照するため、別途リソースが必要。
 *
 * 鉱石や一部ブロックは専用テクスチャが未作成なので、現時点ではバニラまたは共通テクスチャを使う。
 *
 * @author Rei
 * @since 26.12
 */
class MFBlockStateProvider(
    output: PackOutput,
    exFileHelper: ExistingFileHelper
) : BlockStateProvider(
    output,
    MainEntrance.MODID,
    exFileHelper
) {
    override fun registerStatesAndModels() {
        // ディーゼルエンジンの専用モデルを参照し、その他の機械には共通テクスチャを使う。
        useExistingModel(MFBlocks.DIESEL_ENGINE.get(), "diesel_engine")
        simpleMachine(MFBlocks.ELECTRICAL_CONTROL_PANEL.get(), "electric_control_panel")
        simpleMachine(MFBlocks.MODERN_SMALL_GENERATOR.get(), "modern_small_generator")
        simpleMachine(MFBlocks.ITEM_CONVEYOR.get(), "item_conveyor")
        simpleMachine(MFBlocks.UNIVERSAL_DIGITAL_STORAGE.get(), "universal_digital_storage")
        simpleMachine(MFBlocks.SOLAR_GENERATOR.get(), "solar_generator", "solar_panel_side", "solar_panel_top")
        simpleMachine(MFBlocks.COMBUSTION_GENERATOR.get(), "combustion_generator")
        simpleMachine(MFBlocks.MOTOR.get(), "motor")
        // 専用形状のモデルは手作業のリソースをblockstateとブロックアイテムから参照する。
        useExistingModel(MFBlocks.PRIMITIVE_FURNACE.get(), "primitive_furnace")

        // 鉱石の専用テクスチャが用意されるまでは、バニラの石を仮テクスチャとして割り当てる。
        simpleCube(MFBlocks.BAUXITE_ORE.get(), "bauxite_ore", mcLoc("block/stone"))
        simpleCube(MFBlocks.NICKEL_ORE.get(), "nickel_ore", mcLoc("block/stone"))
        simpleCube(MFBlocks.SULFUR_ORE.get(), "sulfur_ore", mcLoc("block/stone"))
        simpleCube(MFBlocks.HALITE_ORE.get(), "halite_ore", mcLoc("block/stone"))
        simpleCube(MFBlocks.TUNGSTEN_ORE.get(), "tungsten_ore", mcLoc("block/stone"))
        simpleCube(MFBlocks.COBALT_ORE.get(), "cobalt_ore", mcLoc("block/stone"))
        simpleCube(MFBlocks.LITHIUM_ORE.get(), "lithium_ore", mcLoc("block/stone"))
        simpleCube(MFBlocks.TITANIUM_ORE.get(), "titanium_ore", mcLoc("block/stone"))
        simpleCube(MFBlocks.PLATINUM_ORE.get(), "platinum_ore", mcLoc("block/stone"))
        simpleCube(MFBlocks.URANIUM_ORE.get(), "uranium_ore", mcLoc("block/stone"))

        simpleCube(MFBlocks.MAGIC_CONDUIT.get(), "magic_conduit", mcLoc("block/amethyst_block"))
        simpleCube(MFBlocks.MAGICAL_POWER_CRYSTAL.get(), "magical_power_crystal", mcLoc("block/amethyst_block"))
        simpleCube(MFBlocks.MAGIC_CIRCLE_STAND.get(), "magic_circle_stand", mcLoc("block/polished_deepslate"))
        simpleCube(MFBlocks.ALCHEMY_CAULDRON.get(), "alchemy_cauldron", mcLoc("block/cauldron_side"))
        simpleCube(MFBlocks.MAGIC_BOOK_SHELF.get(), "magic_book_shelf", mcLoc("block/oak_planks"))
        simpleCube(MFBlocks.SUMMONING_ALTAR.get(), "summoning_altar", mcLoc("block/polished_deepslate"))
        simpleCube(MFBlocks.SPIRIT_LANTERN.get(), "spirit_lantern", mcLoc("block/lantern"))
        simpleMachine(MFBlocks.ANCIENT_MAGIC_DEVICE.get(), "ancient_magic_device")
        simpleCube(MFBlocks.ALTAR_WORLD_TREE.get(), "altar_world_tree", mcLoc("block/oak_planks"))

        // LITの値ごとにblockstateを作るが、現在はいずれの状態も同じモデルで表示する。
        magicReactor()
        energyCable()
    }

    /** 全面に同じテクスチャを貼ったブロックと、そのブロックアイテムのモデルを生成する。 */
    private fun simpleCube(block: Block, name: String, texture: net.minecraft.resources.ResourceLocation) {
        val model = models().cubeAll(name, texture)
        simpleBlock(block, model)
        simpleBlockItem(block, model)
    }

    /** 上下面と側面でテクスチャを分けた機械ブロックのモデルを生成する。 */
    private fun simpleMachine(
        block: Block,
        name: String,
        sideTexture: String = "machine_side",
        topTexture: String = "machine_top"
    ) {
        val model = models().cubeColumn(name, modLoc("block/$sideTexture"), modLoc("block/$topTexture"))
        simpleBlock(block, model)
        simpleBlockItem(block, model)
    }

    /** 手作業で用意したブロックモデルをblockstateとブロックアイテムから参照する。 */
    private fun useExistingModel(block: Block, name: String) {
        val model = models().getExistingFile(modLoc("block/$name"))
        simpleBlock(block, model)
        simpleBlockItem(block, model)
    }

    /** 魔力炉の全状態に共通の機械モデルを割り当てる。 */
    private fun magicReactor() {
        val block = MFBlocks.MAGIC_REACTOR.get()
        val model = models().cubeColumn("magic_reactor", modLoc("block/machine_side"), modLoc("block/machine_top"))
        getVariantBuilder(block).forAllStates { _ ->
            ConfiguredModel.builder()
                .modelFile(model)
                .build()
        }
        simpleBlockItem(block, model)
    }

    /** 接続方向に合わせて中心と各方向のケーブル部分を重ねるmultipart blockstateを生成する。 */
    private fun energyCable() {
        val cable = MFBlocks.ENERGY_CABLE.get()
        val centerModel = models().getExistingFile(modLoc("block/energy_cable_center"))
        val sideModel = models().getExistingFile(modLoc("block/energy_cable_side"))
        val multipart = getMultipartBuilder(cable)

        multipart.part().modelFile(centerModel).addModel()
        multipart.part().modelFile(sideModel).addModel().condition(EnergyCableBlock.NORTH, true)
        multipart.part().modelFile(sideModel).rotationY(90).addModel().condition(EnergyCableBlock.EAST, true)
        multipart.part().modelFile(sideModel).rotationY(180).addModel().condition(EnergyCableBlock.SOUTH, true)
        multipart.part().modelFile(sideModel).rotationY(270).addModel().condition(EnergyCableBlock.WEST, true)
        multipart.part().modelFile(sideModel).rotationX(270).addModel().condition(EnergyCableBlock.UP, true)
        multipart.part().modelFile(sideModel).rotationX(90).addModel().condition(EnergyCableBlock.DOWN, true)
    }
}

package aaaminecraft.modern_fantasy.datagen

import aaaminecraft.modern_fantasy.MainEntrance
import aaaminecraft.modern_fantasy.block.MFBlocks
import net.minecraft.core.HolderLookup
import net.minecraft.data.PackOutput
import net.minecraft.tags.BlockTags
import net.minecraftforge.common.data.BlockTagsProvider
import net.minecraftforge.common.data.ExistingFileHelper
import java.util.concurrent.CompletableFuture

class MFBlockTagGenerator(
    output: PackOutput,
    lookupProvider: CompletableFuture<HolderLookup.Provider>,
    exFileHelper: ExistingFileHelper
) : BlockTagsProvider(
    output,
    lookupProvider,
    MainEntrance.MODID,
    exFileHelper
) {
    override fun addTags(pProvider: HolderLookup.Provider) {
        val ores = listOf(
            MFBlocks.BAUXITE_ORE,
            MFBlocks.HALITE_ORE,
            MFBlocks.NICKEL_ORE,
            MFBlocks.SULFUR_ORE,
            MFBlocks.TUNGSTEN_ORE,
            MFBlocks.COBALT_ORE,
            MFBlocks.LITHIUM_ORE,
            MFBlocks.TITANIUM_ORE,
            MFBlocks.PLATINUM_ORE,
            MFBlocks.URANIUM_ORE
        )

        val pickaxeMineable = tag(BlockTags.MINEABLE_WITH_PICKAXE)
        val ironPickaxeRequired = tag(BlockTags.NEEDS_IRON_TOOL)
        ores.forEach { ore ->
            pickaxeMineable.add(ore.get())
            ironPickaxeRequired.add(ore.get())
        }
    }
}

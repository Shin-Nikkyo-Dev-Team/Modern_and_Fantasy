package aaaminecraft.modern_fantasy.datagen

import aaaminecraft.modern_fantasy.MainEntrance
import aaaminecraft.modern_fantasy.item.MFItems
import net.minecraft.core.HolderLookup
import net.minecraft.data.PackOutput
import net.minecraft.data.tags.ItemTagsProvider
import net.minecraftforge.common.Tags
import net.minecraftforge.common.data.ExistingFileHelper
import java.util.concurrent.CompletableFuture

/**
 * 素材アイテムをForge共通タグへ登録する。
 * 鉱石・金属の加工前素材をraw_materialsにまとめ、他MODとのレシピ互換性に使えるようにする。
 *
 * @author Rei
 * @since 26.12
 */
class MFItemTagGenerator(
    output: PackOutput,
    lookupProvider: CompletableFuture<HolderLookup.Provider>,
    blockTags: MFBlockTagGenerator,
    existingFileHelper: ExistingFileHelper
) : ItemTagsProvider(
    output,
    lookupProvider,
    blockTags.contentsGetter(),
    MainEntrance.MODID,
    existingFileHelper
) {
    override fun addTags(provider: HolderLookup.Provider) {
        // 鉱石ドロップと同系統の工業素材を、未加工素材の共通タグにまとめる。
        tag(Tags.Items.RAW_MATERIALS).add(
            MFItems.BAUXITE.get(),
            MFItems.TIN.get(),
            MFItems.LEAD.get(),
            MFItems.ZINC.get(),
            MFItems.NICKEL.get(),
            MFItems.SILVER.get(),
            MFItems.PHOSPHORUS.get(),
            MFItems.SULFUR_CRYSTAL.get(),
            MFItems.HALITE.get(),
            MFItems.MANGANESE.get(),
            MFItems.CHROMIUM.get(),
            MFItems.TUNGSTEN.get(),
            MFItems.COBALT.get(),
            MFItems.LITHIUM.get(),
            MFItems.TITANIUM.get(),
            MFItems.PLATINUM.get(),
            MFItems.MAGNESIUM.get(),
            MFItems.URANIUM.get()
        )
    }
}

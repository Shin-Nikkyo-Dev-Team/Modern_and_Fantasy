package aaaminecraft.modern_fantasy.datagen

import aaaminecraft.modern_fantasy.MainEntrance
import aaaminecraft.modern_fantasy.item.MFItems
import net.minecraft.data.PackOutput
import net.minecraft.data.recipes.FinishedRecipe
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.data.recipes.RecipeProvider
import net.minecraft.data.recipes.ShapelessRecipeBuilder
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.Items
import net.minecraft.world.level.ItemLike
import java.util.function.Consumer

class MFRecipeProvider(output: PackOutput) : RecipeProvider(output) {
    override fun buildRecipes(consumer: Consumer<FinishedRecipe>) {
        addCrusherRecipe(consumer, Items.STONE, "crush_stone")
        addCrusherRecipe(consumer, Items.COBBLESTONE, "crush_cobblestone")
    }

    private fun addCrusherRecipe(consumer: Consumer<FinishedRecipe>, input: ItemLike, recipeName: String) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, MFItems.CRUSHED_STONE.get(), 3)
            .requires(input)
            .requires(MFItems.CRUSHER_HAMMER.get())
            .unlockedBy("has_input", has(input))
            .save(consumer, requireNotNull(ResourceLocation.tryBuild(MainEntrance.MODID, recipeName)))
    }
}

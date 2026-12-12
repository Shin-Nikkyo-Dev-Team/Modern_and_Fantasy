package aaaminecraft.modern_fantasy.datagen

import aaaminecraft.modern_fantasy.MainEntrance
import net.minecraft.data.PackOutput
import net.minecraft.resources.ResourceLocation
import net.minecraftforge.client.model.generators.ItemModelProvider
import net.minecraftforge.common.data.ExistingFileHelper

class MFItemModelProvider(
    output: PackOutput,
    existingFileHelper: ExistingFileHelper
) : ItemModelProvider(output, MainEntrance.MODID, existingFileHelper) {
    override fun registerModels() {
        val fallbackTexture = mcLoc("item/raw_iron")

        item("crusher_hammer")
        item("crushed_stone")
        item("refined_alloy_plate")
        item("forged_alloy_plate")
        item("electronic_control_board")
        item("small_power_cell")
        item("industrial_sensor")
        item("high_voltage_capacitor")
        item("carbon_fiber_bundles")
        item("precision_machined_parts")
        item("reinforced_polymer")
        item("general_motors")
        item("quantum_core")

        item("bauxite", fallbackTexture)
        item("tin", modLoc("item/raw_tin"))
        item("lead", modLoc("item/raw_lead"))
        item("zinc", modLoc("item/raw_zinc"))
        item("nickel", modLoc("item/raw_nickel"))
        item("silver", modLoc("item/raw_silver"))
        item("phosphorus", fallbackTexture)
        item("sulfur", fallbackTexture)
        item("halite", mcLoc("item/sugar"))
        item("manganese", fallbackTexture)
        item("chromium", modLoc("item/raw_chromium"))
        item("tungsten", modLoc("item/raw_tungsten"))
        item("cobalt", modLoc("item/raw_cobalt"))
        item("lithium", modLoc("item/raw_lithium"))
        item("titanium", modLoc("item/raw_titanium"))
        item("platinum", modLoc("item/silver_ingot"))
        item("magnesium", modLoc("item/raw_magnesium"))
        item("uranium", fallbackTexture)

        item("magicanium")
        item("spirit_stone")
        item("dragon_blood_ore")
        item("moonlight_grass")
        item("star_silver_ore")
        item("magic_core")
        item("fairy_feathers")
        item("obsidian_magic_stone")
        item("world_tree_sap")
        item("philosopher_stone_fragment")
    }

    private fun item(name: String, texture: ResourceLocation = modLoc("item/$name")) {
        getBuilder(name)
            .parent(getExistingFile(mcLoc("item/generated")))
            .texture("layer0", texture)
    }
}

package aaaminecraft.modern_fantasy.block.customs.ore

import aaaminecraft.modern_fantasy.block.customs.AbstractOreBlock
import aaaminecraft.modern_fantasy.item.MFItems
import net.minecraft.util.valueproviders.UniformInt

class SulfurOreBlock(properties: Properties) :
    AbstractOreBlock(properties, { MFItems.SULFUR_CRYSTAL.get() }, UniformInt.of(1, 4))

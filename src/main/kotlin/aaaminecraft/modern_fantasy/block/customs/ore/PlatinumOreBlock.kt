package aaaminecraft.modern_fantasy.block.customs.ore

import aaaminecraft.modern_fantasy.block.customs.AbstractOreBlock
import aaaminecraft.modern_fantasy.item.MFItems
import net.minecraft.util.valueproviders.UniformInt

class PlatinumOreBlock(properties: Properties) :
    AbstractOreBlock(properties, { MFItems.PLATINUM.get() }, UniformInt.of(3, 7))

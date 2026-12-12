package aaaminecraft.modern_fantasy.block.customs.ore

import aaaminecraft.modern_fantasy.block.customs.AbstractOreBlock
import aaaminecraft.modern_fantasy.item.MFItems
import net.minecraft.util.valueproviders.UniformInt

class TungstenOreBlock(properties: Properties) :
    AbstractOreBlock(properties, { MFItems.TUNGSTEN.get() }, UniformInt.of(2, 5))

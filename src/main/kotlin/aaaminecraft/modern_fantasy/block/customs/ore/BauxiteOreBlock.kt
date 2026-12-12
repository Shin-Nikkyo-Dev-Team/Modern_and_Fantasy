package aaaminecraft.modern_fantasy.block.customs.ore

import aaaminecraft.modern_fantasy.block.customs.AbstractOreBlock
import net.minecraft.util.valueproviders.UniformInt

class BauxiteOreBlock(properties: Properties) :
    AbstractOreBlock(properties, UniformInt.of(2, 5))
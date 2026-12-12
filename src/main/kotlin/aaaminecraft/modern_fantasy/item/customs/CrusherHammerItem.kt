package aaaminecraft.modern_fantasy.item.customs

import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack

class CrusherHammerItem(properties: Properties) : Item(properties.durability(MAX_DAMAGE)) {
    override fun hasCraftingRemainingItem(stack: ItemStack): Boolean =
        stack.damageValue < MAX_DAMAGE - 1

    override fun getCraftingRemainingItem(stack: ItemStack): ItemStack {
        if (!hasCraftingRemainingItem(stack)) return ItemStack.EMPTY

        return stack.copy().also { it.damageValue = stack.damageValue + 1 }
    }

    companion object {
        private const val MAX_DAMAGE = 250
    }
}

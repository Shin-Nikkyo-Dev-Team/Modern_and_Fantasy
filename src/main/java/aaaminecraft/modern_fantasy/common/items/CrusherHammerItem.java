package aaaminecraft.modern_fantasy.common.items;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class CrusherHammerItem extends Item {

    private static final int MAX_DAMAGE = 250;

    public CrusherHammerItem(Properties Properties) {
        super(Properties);
    }

    @Override
    public boolean hasCraftingRemainingItem(ItemStack stack) {
        return stack.getDamageValue() < MAX_DAMAGE - 1;
    }

    @Override
    public ItemStack getCraftingRemainingItem(ItemStack stack) {
        if (!hasCraftingRemainingItem(stack)) return ItemStack.EMPTY;

        ItemStack result = stack.copy();
        result.setDamageValue(stack.getDamageValue() + 1);
        return result;
    }
}

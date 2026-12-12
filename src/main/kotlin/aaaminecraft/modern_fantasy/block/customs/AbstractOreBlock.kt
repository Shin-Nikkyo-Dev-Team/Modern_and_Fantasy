package aaaminecraft.modern_fantasy.block.customs

import net.minecraft.util.valueproviders.IntProvider
import net.minecraft.util.valueproviders.UniformInt
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.enchantment.Enchantments
import net.minecraft.world.level.ItemLike
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.DropExperienceBlock
import net.minecraft.world.level.storage.loot.LootParams
import net.minecraft.world.level.storage.loot.parameters.LootContextParams

/**
 * 鉱石ブロックの共通基底クラス。
 *
 * 子クラスはブロックのプロパティ、ドロップするアイテム、経験値の範囲を指定する。
 * 正しい採掘道具が必要となり、Silk TouchとFortuneにも対応する。
 *
 * @since 26.12
 * @author Rei
 */
abstract class AbstractOreBlock(
    properties: Properties,
    private val dropItem: () -> ItemLike,
    experienceRange: IntProvider = UniformInt.of(0, 2)
) : DropExperienceBlock(properties.requiresCorrectToolForDrops(), experienceRange) {

    @Deprecated("Deprecated in Java")
    override fun getDrops(state: BlockState, builder: LootParams.Builder): MutableList<ItemStack> {
        val tool = builder.getParameter(LootContextParams.TOOL)
        if (tool.getEnchantmentLevel(Enchantments.SILK_TOUCH) > 0) {
            return mutableListOf(ItemStack(this))
        }

        val fortuneLevel = tool.getEnchantmentLevel(Enchantments.BLOCK_FORTUNE)
        val fortuneBonus = if (fortuneLevel > 0) {
            builder.level.getRandom().nextInt(fortuneLevel + 2) - 1
        } else {
            0
        }
        val dropCount = 1 + fortuneBonus.coerceAtLeast(0)

        return mutableListOf(ItemStack(dropItem(), dropCount))
    }
}

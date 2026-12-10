package aaaminecraft.modern_fantasy.block.customs

import net.minecraft.util.valueproviders.IntProvider
import net.minecraft.util.valueproviders.UniformInt
import net.minecraft.world.level.block.DropExperienceBlock

/**
 * 鉱石ブロックの共通基底クラス。
 *
 * 子クラスはブロックのプロパティと、採掘時にドロップする経験値の範囲を指定する。
 * 鉱石アイテム自体のドロップ内容は、個別のLoot Tableで定義する。
 *
 * @since 26.12
 * @author Rei
 */
abstract class AbstractOreBlock(
    properties: Properties,
    experienceRange: IntProvider = UniformInt.of(0, 2)
) : DropExperienceBlock(properties, experienceRange)

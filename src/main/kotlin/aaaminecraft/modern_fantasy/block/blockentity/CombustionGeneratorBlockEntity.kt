package aaaminecraft.modern_fantasy.block.blockentity

import aaaminecraft.modern_fantasy.logics.energy.electronic.ElectricalEnergyDefinition
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.nbt.CompoundTag
import net.minecraft.tags.ItemTags
import net.minecraft.world.Container
import net.minecraft.world.level.Level
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.item.crafting.RecipeType
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.WorldlyContainer
import net.minecraftforge.common.ForgeHooks

/**
 * # CombustionGeneratorBlockEntityクラス
 *
 * 燃料スロットに入れた燃料を燃焼させ、電気エネルギーを発電する。
 * 発電した電気エネルギーは、親クラスのAbstractGeneratorBlockEntityが
 * 管理するEnergyContainerへ格納される。
 *
 * @see AbstractGeneratorBlockEntity
 * @since 26.12
 * @author Rei
 */
class CombustionGeneratorBlockEntity(
    pos: BlockPos,
    state: BlockState
) : AbstractGeneratorBlockEntity(
    MFBlockEntities.COMBUSTION_GENERATOR.get(),
    pos,
    state,
    ElectricalEnergyDefinition(),
    10000.0
), WorldlyContainer {

    private var fuelStack: ItemStack = ItemStack.EMPTY
    private var remainingFuelTicks = 0
    private var currentFuelMultiplier = 1.0

    override fun calculateGenerationAmount(): Double {
        if (remainingFuelTicks <= 0) return 0.0

        remainingFuelTicks--
        setChanged()
        return BASE_GENERATION * currentFuelMultiplier
    }

    private fun startBurningFuel() {
        if (remainingFuelTicks > 0 || fuelStack.isEmpty) return

        val burnTime = ForgeHooks.getBurnTime(fuelStack, RecipeType.SMELTING)
        if (burnTime <= 0) return

        val usedFuel = fuelStack.copyWithCount(1)
        remainingFuelTicks = burnTime
        currentFuelMultiplier = when {
            usedFuel.`is`(Items.LAVA_BUCKET) -> LAVA_MULTIPLIER
            usedFuel.`is`(ItemTags.LOGS) || usedFuel.`is`(ItemTags.PLANKS) -> WOOD_MULTIPLIER
            else -> 1.0
        }

        fuelStack.shrink(1)
        if (fuelStack.isEmpty) {
            fuelStack = usedFuel.item.craftingRemainingItem?.defaultInstance ?: ItemStack.EMPTY
        }
        setChanged()
    }

    override fun getContainerSize(): Int = 1

    override fun isEmpty(): Boolean = fuelStack.isEmpty

    override fun getItem(slot: Int): ItemStack = if (slot == FUEL_SLOT) fuelStack else ItemStack.EMPTY

    override fun removeItem(slot: Int, amount: Int): ItemStack {
        if (slot != FUEL_SLOT || fuelStack.isEmpty) return ItemStack.EMPTY
        val removed = fuelStack.split(amount)
        if (!removed.isEmpty) setChanged()
        return removed
    }

    override fun removeItemNoUpdate(slot: Int): ItemStack {
        if (slot != FUEL_SLOT) return ItemStack.EMPTY
        val removed = fuelStack
        fuelStack = ItemStack.EMPTY
        return removed
    }

    override fun setItem(slot: Int, stack: ItemStack) {
        if (slot != FUEL_SLOT) return
        fuelStack = stack
        if (stack.count > maxStackSize) stack.count = maxStackSize
        setChanged()
    }

    override fun stillValid(player: Player): Boolean = Container.stillValidBlockEntity(this, player)

    override fun clearContent() {
        fuelStack = ItemStack.EMPTY
        setChanged()
    }

    override fun getSlotsForFace(side: Direction): IntArray = intArrayOf(FUEL_SLOT)

    override fun canPlaceItemThroughFace(slot: Int, stack: ItemStack, direction: Direction?): Boolean =
        slot == FUEL_SLOT && ForgeHooks.getBurnTime(stack, RecipeType.SMELTING) > 0

    override fun canTakeItemThroughFace(slot: Int, stack: ItemStack, direction: Direction?): Boolean =
        slot == FUEL_SLOT && remainingFuelTicks <= 0

    override fun saveAdditional(tag: CompoundTag) {
        super.saveAdditional(tag)
        if (!fuelStack.isEmpty) tag.put(FUEL_STACK_TAG, fuelStack.save(CompoundTag()))
        tag.putInt(REMAINING_FUEL_TAG, remainingFuelTicks)
        tag.putDouble(FUEL_MULTIPLIER_TAG, currentFuelMultiplier)
    }

    override fun load(tag: CompoundTag) {
        super.load(tag)
        fuelStack = if (tag.contains(FUEL_STACK_TAG)) ItemStack.of(tag.getCompound(FUEL_STACK_TAG)) else ItemStack.EMPTY
        remainingFuelTicks = tag.getInt(REMAINING_FUEL_TAG).coerceAtLeast(0)
        currentFuelMultiplier = tag.getDouble(FUEL_MULTIPLIER_TAG).takeIf { it.isFinite() && it > 0.0 } ?: 1.0
    }

    companion object {
        private const val FUEL_SLOT = 0
        private const val FUEL_STACK_TAG = "fuel_stack"
        private const val REMAINING_FUEL_TAG = "remaining_fuel_ticks"
        private const val FUEL_MULTIPLIER_TAG = "fuel_multiplier"

        /** 基本発電量 (1Tickあたり) */
        private const val BASE_GENERATION = 100.0

        /** 木材系燃料の発電倍率 */
        private const val WOOD_MULTIPLIER = 0.5

        /** 溶岩バケツ燃料の発電倍率 */
        private const val LAVA_MULTIPLIER = 0.25

        @JvmStatic
        fun serverTick(level: Level, pos: BlockPos, state: BlockState, generator: CombustionGeneratorBlockEntity) {
            if (level.isClientSide || !generator.isMachineActive()) return
            if (generator.getEnergyContainer().isFull) return

            generator.startBurningFuel()
            AbstractGeneratorBlockEntity.serverTick(level, pos, state, generator)
        }
    }
}

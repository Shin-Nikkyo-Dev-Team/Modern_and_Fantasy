package aaaminecraft.modern_fantasy.block.blockentity

import aaaminecraft.modern_fantasy.logics.energy.core.EnergyContainer
import aaaminecraft.modern_fantasy.logics.energy.core.EnergyDefinition
import aaaminecraft.modern_fantasy.logics.energy.core.EnergyPortAccess
import aaaminecraft.modern_fantasy.logics.energy.core.EnergyPortManager
import aaaminecraft.modern_fantasy.logics.mechanical_crafter.core.MachineState
import net.minecraft.core.BlockPos
import net.minecraft.nbt.CompoundTag
import net.minecraft.nbt.Tag
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.world.level.block.state.BlockState
import kotlin.math.min

/**
 * <h1>MachineBlockEntityクラス</h1>
 * 
 * すべての機械BlockEntityの共通基盤となる抽象クラス。
 * 
 * 
 * 
 * 機械の稼働状況、エネルギー保持、エネルギーポート管理、
 * 及び機械データの保存・復元を担当する。
 * 
 * 
 * 
 * 
 * 発電処理やエネルギー消費処理など、機械固有の動作は
 * 継承先のクラスで実装する。
 * 
 * 
 * 
 * 
 * このクラスはEnergyPortAccessを実装し、
 * エネルギーネットワークとの接続を可能にする。
 * 
 */
abstract class MachineBlockEntity protected constructor(
    type: BlockEntityType<*>,
    pos: BlockPos,
    state: BlockState,
    definition: EnergyDefinition,
    energyCapacity: Double
) : BlockEntity(type, pos, state), EnergyPortAccess {
    /**
     * 機械の稼働状態を取得する。
     * 
     * @return MachineState
     */
    /**
     * 機械の稼働状態。
     */
    val machineState: MachineState

    /**
     * 機械が保持するエネルギー。
     */
    private val energyContainer: EnergyContainer

    /**
     * 機械が持つエネルギーポートを管理する。
     */
    private val energyPortManager: EnergyPortManager

    /**
     * 機械BlockEntityを生成する。
     * 
     * @param type BlockEntityType
     * @param pos Blockの座標クラス(BlockPos)
     * @param state Blockの状態クラス(BlockState)
     * @param definition 使用するエネルギーの定義
     * @param energyCapacity エネルギー保持容量
     */
    init {
        this.machineState = MachineState(false)
        this.energyContainer = EnergyContainer(definition, energyCapacity)
        this.energyPortManager = EnergyPortManager()
    }

    var isMachineActive: Boolean
        /**
         * 機械が有効化されているかを取得する。
         * 
         * @return 有効化されている場合はtrue
         */
        get() = machineState.isEnabled()
        set(enabled) {
            if (machineState.isEnabled() == enabled) return

            machineState.setEnabled(enabled)
            setChanged()
        }

    /**
     * 機械を有効化する。
     */
    fun enableMachine() {
        this.isMachineActive = true
    }

    /**
     * 機械を無効化する。
     */
    fun disableMachine() {
        this.isMachineActive = false
    }

    /**
     * 機械の稼働状態を反転する。
     */
    fun toggleMachine() {
        this.isMachineActive = !machineState.isEnabled()
    }

    /**
     * 機械が保持するエネルギーコンテナを取得する。
     * 
     * @return EnergyContainer
     */
    override fun getEnergyContainer(): EnergyContainer {
        return energyContainer
    }

    /**
     * 機械のエネルギーポート管理オブジェクトを取得する。
     * 
     * @return EnergyPortManager
     */
    override fun getEnergyPortManager(): EnergyPortManager {
        return energyPortManager
    }

    /**
     * 機械固有のデータをNBTに保存する。
     * 
     * @param tag 保存先NBT
     */
    override fun saveAdditional(tag: CompoundTag) {
        super.saveAdditional(tag)

        tag.putBoolean(TAG_MACHINE_ENABLED, machineState.isEnabled())
        tag.putDouble(TAG_ENERGY_AMOUNT, energyContainer.getAmount())
    }

    /**
     * NBTから機械固有のデータを復元する。
     * 
     * 
     * 
     * 保存データが現在のエネルギー容量を超えている場合は、
     * 現在の最大容量まで補正する。
     * 
     * 
     * @param tag 読み込み元NBT
     */
    override fun load(tag: CompoundTag) {
        super.load(tag)

        machineState.setEnabled(tag.getBoolean(TAG_MACHINE_ENABLED))
        var savedAmount = 0.0

        if (tag.contains(TAG_ENERGY_AMOUNT, Tag.TAG_DOUBLE.toInt())) savedAmount = tag.getDouble(TAG_ENERGY_AMOUNT)

        // 不正な値を排除する
        if (!savedAmount.isFinite() || savedAmount < 0.0) savedAmount = 0.0

        // 現在の容量を超えないように補正する
        savedAmount = min(savedAmount, energyContainer.getCapacity())
        energyContainer.setAmount(savedAmount)
    }

    companion object {
        /**
         * NBT保存キー:機械の稼働状態。
         */
        private const val TAG_MACHINE_ENABLED = "machine_enabled"

        /**
         * NBT保存キー:エネルギー保有量。
         */
        private const val TAG_ENERGY_AMOUNT = "energy_amount"
    }
}

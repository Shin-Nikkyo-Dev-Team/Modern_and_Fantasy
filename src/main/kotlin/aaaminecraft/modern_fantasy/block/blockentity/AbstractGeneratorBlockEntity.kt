package aaaminecraft.modern_fantasy.block.blockentity

import aaaminecraft.modern_fantasy.logics.energy.core.EnergyAmount
import aaaminecraft.modern_fantasy.logics.energy.core.EnergyDefinition
import net.minecraft.core.BlockPos
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.world.level.block.state.BlockState

/**
 * # GeneratorBlockEntityクラス
 * 
 * すべての発電機BlockEntityの共通基盤となる抽象クラス。
 *
 * MachineBlockEntityを継承し、発電処理の共通関連を担当する。
 * 発電量の計算は継承先のクラスに委ね、
 * 実際のエネルギー供給と容量管理は本クラスで行う。
 * 発電処理はサーバー側で毎tick実行する。
 * 
 */
abstract class AbstractGeneratorBlockEntity
/**
 * GeneratorBlockEntityを生成する。
 * 
 * @param type           BlockEntityType
 * @param pos            Blockの座標クラス(BlockPos)
 * @param state          Blockの状態クラス(BlockState)
 * @param definition     使用するエネルギーの定義
 * @param energyCapacity エネルギー保持容量
 */
protected constructor(
    type: BlockEntityType<*>,
    pos: BlockPos,
    state: BlockState,
    definition: EnergyDefinition,
    energyCapacity: Double
) : MachineBlockEntity(type, pos, state, definition, energyCapacity) {
    /**
     * 発電量を計算する。
     * 
     * 
     * 
     * 周囲のブロック、設備、環境条件などを調査し、
     * 今回のTickで発電可能なエネルギー量を返す。
     * 
     * 
     * 
     * 
     * 返却する値は、実際に発電可能なエネルギー量であり、
     * EnergyContainerの空き容量を考慮する必要はない。
     * 
     * 
     * @return 今回のtickで発電可能なエネルギー量
     */
    protected abstract fun calculateGenerationAmount(): Double

    private fun generatorEnergy() {
        // 空き容量がなければ発電しない。

        if (getEnergyContainer().isFull()) return

        // 継承先から今回の発電可能量を取得する。
        val generationAmount = calculateGenerationAmount()

        // 発電量が不正の場合は実装エラーとして扱う。
        check(generationAmount.isFinite() && generationAmount >= 0.0) {
            "[MF-MACHINE-001] Generate amount must be a finite non-negative value."
        }

        // 発電量が0なら処理を終了する。
        if (generationAmount <= 0.0) return

        // エネルギーコンテナに供給する。
        val generatedEnergy = EnergyAmount(
            getEnergyContainer().getDefinition(),
            generationAmount
        )

        val acceptedAmount = getEnergyContainer().receive(generatedEnergy)

        // 実際にエネルギーが増加したときのみ保存対象にする。
        if (acceptedAmount > 0.0) setChanged()
    }

    companion object {
        /**
         * 発電機のサーバー側tick処理。
         * 
         * 
         * 
         * BlockEntityTypeから毎tick呼び出す。
         * 
         * 
         * @param level ワールドのインスタンス
         * @param pos Blockの座標クラス(BlockPos)
         * @param state Blockの状態クラス(BlockState)
         * @param generator 発電機BlockEntity
         */
        @JvmStatic
        fun serverTick(
            level: Level,
            pos: BlockPos,
            state: BlockState,
            generator: AbstractGeneratorBlockEntity
        ) {
            // クライアント側では発電処理を行わない。
            if (level.isClientSide) return

            // プレイヤーによって無効化されている場合は停止する。
            if (!generator.isMachineActive) return

            generator.generatorEnergy()
        }
    }
}

package aaaminecraft.modern_fantasy.block.customs.industry

import aaaminecraft.modern_fantasy.block.blockentity.CombustionGeneratorBlockEntity
import aaaminecraft.modern_fantasy.block.blockentity.MFBlockEntities
import net.minecraft.core.BlockPos
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.BaseEntityBlock
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.entity.BlockEntityTicker
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.world.level.block.state.BlockState
import org.jetbrains.annotations.Nullable

/**
 * # CombustionGeneratorBlockクラス
 *
 * 燃料発電機。
 *
 * 太陽光発電同様、発電処理等はCombustionGeneratorBlockEntityに委ねます。
 *
 * @since 26.12
 * @author Rei
 */
class CombustionGeneratorBlock(properties: Properties) : BaseEntityBlock(properties) {
    /**
     * このBlockに対応するBlockEntityを生成する。
     *
     * @param pos Blockの座標
     * @param state Blockの状態
     * @return CombustionGeneratorBlockEntity
     */
    override fun newBlockEntity(pos: BlockPos, state: BlockState): BlockEntity {
        return CombustionGeneratorBlockEntity(pos, state)
    }

    /**
     * 燃料発電機のサーバー側Tickerを取得する。
     *
     * @param level ワールド
     * @param state Blockの状態
     * @param type BlockEntityType
     * @return サーバー側の発電Ticker
     */
    @Nullable
    override fun <T : BlockEntity> getTicker(
        level: Level,
        state: BlockState,
        type: BlockEntityType<T>
    ): BlockEntityTicker<T>? {
        if (level.isClientSide) return null
        return createTickerHelper(
            type,
            MFBlockEntities.COMBUSTION_GENERATOR.get(),
            CombustionGeneratorBlockEntity::serverTick
        )
    }
}

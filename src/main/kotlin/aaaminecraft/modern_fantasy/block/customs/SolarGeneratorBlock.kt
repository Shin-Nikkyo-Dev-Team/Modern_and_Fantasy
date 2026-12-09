package aaaminecraft.modern_fantasy.block.customs

import aaaminecraft.modern_fantasy.block.blockentity.MFBlockEntities
import aaaminecraft.modern_fantasy.block.blockentity.SolarGeneratorBlockEntity
import net.minecraft.core.BlockPos
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.BaseEntityBlock
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.entity.BlockEntityTicker
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.world.level.block.state.BlockState

/**
 * <h1>SolarGeneratorBlock</h1>
 * 
 * 太陽光発電機。
 * 
 * 
 * 
 * Minecraftのワールド上に設置される太陽光発電機を定義する。
 * 発電処理及びエネルギー管理はSolarGeneratorBlockEntityに委譲する。
 * 
 * 
 * 
 * 
 * サーバー側でのみ発電Tickを実行する。
 * 
 */
class SolarGeneratorBlock
/**
 * 太陽光発電Blockを生成する。
 * 
 * @param properties Blockの基本プロパティ
 */
    (properties: Properties) : BaseEntityBlock(properties) {
    /**
     * このBlockに対応するBlockEntityを生成する。
     * 
     * @param pos Blockの座標
     * @param state Blockの状態
     * @return SolarGeneratorBlockEntity
     */
    override fun newBlockEntity(pos: BlockPos, state: BlockState): BlockEntity? {
        return SolarGeneratorBlockEntity(pos, state)
    }

    /**
     * 太陽光発電機のTickerを取得する。
     * 
     * @param level ワールド
     * @param state Blockの状態
     * @param type BlockEntityType
     * @param <T> BlockEntity型
     * @return サーバー側の発電Ticker
    </T> */
    override fun <T : BlockEntity> getTicker(
        level: Level,
        state: BlockState,
        type: BlockEntityType<T>
    ): BlockEntityTicker<T>? {
        if (level.isClientSide) return null
        return createTickerHelper(
            type,
            MFBlockEntities.SOLAR_GENERATOR.get(),
            SolarGeneratorBlockEntity::serverTick
        )
    }
}

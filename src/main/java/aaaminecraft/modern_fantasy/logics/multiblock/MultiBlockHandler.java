package aaaminecraft.modern_fantasy.logics.multiblock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;

/**
 * @author Yuyuto - 10.12.2026
 * <br>
 * Modern and Fantasyの全マルチブロックの構築・解除を行うロジッククラス。
 * マルチブロックを登録する際にはクラスにこのインターフェースを実装しなくてはいけない。
 */
public class MultiBlockHandler {

    private final MultiBlockResourceManager manager;

    public MultiBlockHandler(MultiBlockResourceManager manager) {
        this.manager = manager;
    }

    public interface IMFMultiBlock {

        /**
         * マルチブロックのIDを取得する
         * @return マルチブロックのリソースID
         */
        ResourceLocation getMultiBlockId();

        /**
         * マルチブロックが成立しているかどうか
         * @return 成立している場合はtrue
         */
        boolean isAssembled();

        /**
         * マルチブロックを構築するときの処理。
         *
         * @param world    Minecraftのディメンション。
         * @param masterBlockPos MasterBlockのBlockPosクラス
         * @param dir      向き
         * @return 正常に作られたならtrue
         */
        boolean assembleMultiBlock(ServerLevel world, BlockPos masterBlockPos, Direction dir);

        /**
         * マルチブロック構造の解体と機能の停止。
         * @return 正常に消された場合はtrue
         */
        boolean disassemble();
    }
}

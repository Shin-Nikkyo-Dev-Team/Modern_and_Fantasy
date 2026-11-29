package aaaminecraft.modern_fantasy.block.customs;

import aaaminecraft.modern_fantasy.block.blockentity.MechanicalCrafterBlockEntity;
import aaaminecraft.modern_fantasy.menu.MechanicalCrafterMenu;
import aaaminecraft.modern_fantasy.menu.ModMenuTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.Nullable;

/**
 * <h1>MechanicalCrafterBlockクラス</h1>
 *
 * <p>
 *     機械加工モジュールを交換することで機能を切り替えられる
 *     多目的加工機のブロック本体。
 * </p>
 *
 * <p>加工処理やエネルギー消費は、後続のシステムで実装する。</p>
 */
public class MechanicalCrafterBlock extends BaseEntityBlock {

    /**
     * Mechanical Crafterのブロックを生成する。
     *
     * @param properties ブロックのプロパティ
     */
    public MechanicalCrafterBlock(Properties properties) {
        super(properties);
    }


    /**
     * Mechanical CrafterのBlockEntityを生成する。
     *
     * @param pos ブロック座標クラス(BlockPos)
     * @param state ブロック状態クラス(BlockState)
     * @return 生成されたBlockEntity
     */
    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new MechanicalCrafterBlockEntity(pos, state);
    }

    /**
     * ブロックを右クリックした時の処理
     *
     * <p>サーバー側でGUIを開き、BlockPosをクライアントへ送信する。</p>
     *
     * @param state ブロック状態クラス(BlockState)
     * @param world ワールドクラス
     * @param pos ブロック座標クラス(BlockPos)
     * @param player 操作プレイヤー
     * @param hand 使用した手
     * @param hitResult ヒット情報
     * @return 操作結果
     */
    @Override
    public InteractionResult use(
            BlockState state,
            Level world,
            BlockPos pos,
            Player player,
            InteractionHand hand,
            BlockHitResult hitResult
    ) {
        // クライアント側ではGUIを開かない
        if (world.isClientSide) return InteractionResult.SUCCESS;

        // BlockEntityを取得
        BlockEntity blockEntity = world.getBlockEntity(pos);

        if (!(blockEntity instanceof MechanicalCrafterBlockEntity crafter)) {
            return InteractionResult.PASS;
        }

        // サーバープレイヤーの場合のみGUIを開く
        if (player instanceof ServerPlayer serverPlayer) {

            NetworkHooks.openScreen(
                    serverPlayer, new SimpleMenuProvider(
                            (containerId, inventory, menuPlayer) ->
                                    new MechanicalCrafterMenu(
                                            ModMenuTypes.MECHANICAL_CRAFTER.get(),
                                            containerId, inventory, crafter
                                    ),
                            Component.translatable("container.modern_fantasy.mechanical_crafter")
                    ), buffer -> buffer.writeBlockPos(pos)
            );
        }

        return InteractionResult.CONSUME;
    }

    /**
     * ブロックの描画形式を取得する。
     *
     * @param state ブロック状態クラス(BlockState)
     * @return 描画形式
     */
    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }
}

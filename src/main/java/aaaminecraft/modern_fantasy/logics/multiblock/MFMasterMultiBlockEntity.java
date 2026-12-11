package aaaminecraft.modern_fantasy.logics.multiblock;

import aaaminecraft.modern_fantasy.logics.multiblock.MultiBlockHandler.IMFMultiBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

/**
 * @author Yuyuto - 10.12.2026
 * <br>
 * このクラスはマルチブロックが共通で持つ処理を抽象化したクラス。
 */
public abstract class MFMasterMultiBlockEntity extends BlockEntity implements IMFMultiBlock {

    private boolean assembled = false;
    private Direction direction;

    public MFMasterMultiBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public abstract ResourceLocation getMultiBlockId();

    /**
     * マルチブロックを構築するときの処理。
     *
     * @param world    Minecraftのディメンション。
     * @param masterBlockPos MasterBlockのBlockPosクラス
     * @param dir      向き
     * @return 正常に作られたならtrue
     */
    @Override
    public boolean assembleMultiBlock(ServerLevel world, BlockPos masterBlockPos, Direction dir) {
        ResourceLocation mBStructure = getMultiBlockId();
        // TODO: ここから。MultiBlockStructureを取得して検証->アセンブル許可->修飾ブロック登録の順で実装する。
        return false;
    }

    /**
     * マルチブロック構造の解体と機能の停止。
     *
     * @return 正常に消された場合はtrue
     */
    @Override
    public boolean disassemble() {
        return false;
    }

    // ======== Getter field ========
    @Override
    public boolean isAssembled() {
        return assembled;
    }

    public Direction getDirection() {
        return direction;
    }
    // ===============================
}

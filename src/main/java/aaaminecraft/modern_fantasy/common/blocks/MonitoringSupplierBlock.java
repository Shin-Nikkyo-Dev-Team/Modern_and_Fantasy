package aaaminecraft.modern_fantasy.common.blocks;

import aaaminecraft.modern_fantasy.common.blocks.blockentities.MonitoringSupplierBlockEntity;
import aaaminecraft.modern_fantasy.common.blocks.parent.MFMasterMultiBlockEntity;
import aaaminecraft.modern_fantasy.common.blocks.parent.MFMemberBaseEntityBlock;
import aaaminecraft.modern_fantasy.common.gui.menu.MFMultiblockMenu;
import aaaminecraft.modern_fantasy.common.register.MFMenuTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.Nullable;

public class MonitoringSupplierBlock extends MFMemberBaseEntityBlock {

    public MonitoringSupplierBlock(Properties properties) {
        super(properties);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new MonitoringSupplierBlockEntity(pos, state);
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult result) {

        if (hand != InteractionHand.MAIN_HAND) return InteractionResult.PASS;
        if (world.isClientSide) return InteractionResult.SUCCESS;
        if (!(player instanceof ServerPlayer serverPlayer)) return InteractionResult.PASS;

        BlockEntity be = world.getBlockEntity(pos);
        if (!(be instanceof MonitoringSupplierBlockEntity supplier)) return InteractionResult.PASS;

        MFMasterMultiBlockEntity master = supplier.getMaster();
        if (master == null) return InteractionResult.FAIL;

        BlockPos masterPos = master.getBlockPos().immutable();
        NetworkHooks.openScreen(serverPlayer, new SimpleMenuProvider(
                (containerId, inventory, manuPlayer) -> new MFMultiblockMenu(
                        MFMenuTypes.MULTIBLOCK.get(), containerId, inventory, masterPos
                ),  Component.translatable("gui.modern_fantasy.multiblock")),
                buf -> buf.writeBlockPos(masterPos)
        );
        return InteractionResult.CONSUME;
    }
}

package aaaminecraft.modern_fantasy.client.renderer;

import aaaminecraft.modern_fantasy.common.logics.animations.IRotationVisual;
import aaaminecraft.modern_fantasy.common.logics.animations.RotationAnimation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.NotNull;

public abstract class RotatingModelRenderer<T extends BlockEntity & IRotationVisual> implements BlockEntityRenderer<T> {

    protected abstract BakedModel getRotatingModel();

    @Override
    public void render(T be, float partialTick, @NotNull PoseStack stack, @NotNull MultiBufferSource buffer, int packedLight, int packedOverlay) {

        if (be.getLevel() == null) return;
        if (!be.isVisualRotating()) return;

        float angle = RotationAnimation.calculateAngle(be.getLevel().getGameTime(), partialTick, be.getVisualRotationSpeed());
        stack.pushPose();

        // Block中心を回転中心にする
        stack.translate(0.5D, 0.5D, 0.5D);
        switch (be.getVisualRotationAxis()) {
            case X -> stack.mulPose(Axis.XP.rotationDegrees(angle));
            case Y -> stack.mulPose(Axis.YP.rotationDegrees(angle));
            case Z -> stack.mulPose(Axis.ZP.rotationDegrees(angle));
        }

        stack.translate(-0.5D, -0.5D, -0.5D);
        BlockRenderDispatcher dispatcher = Minecraft.getInstance().getBlockRenderer();

        //noinspection deprecation
        dispatcher.getModelRenderer().renderModel(stack.last(), buffer.getBuffer(RenderType.solid()), null, getRotatingModel(), 1.0F, 1.0F, 1.0F, packedLight, OverlayTexture.NO_OVERLAY);
        stack.popPose();
    }
}

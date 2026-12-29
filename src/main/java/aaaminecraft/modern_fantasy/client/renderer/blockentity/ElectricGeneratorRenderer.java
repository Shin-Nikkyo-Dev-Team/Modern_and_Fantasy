package aaaminecraft.modern_fantasy.client.renderer.blockentity;

import aaaminecraft.modern_fantasy.client.model.MFPartialModels;
import aaaminecraft.modern_fantasy.client.renderer.RotatingModelRenderer;
import aaaminecraft.modern_fantasy.common.blocks.blockentities.ElectricGeneratorBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.resources.model.BakedModel;

public class ElectricGeneratorRenderer extends RotatingModelRenderer<ElectricGeneratorBlockEntity> {

    private final BakedModel rotatingModel;

    public ElectricGeneratorRenderer(BlockEntityRendererProvider.Context context){
        this.rotatingModel = Minecraft.getInstance().getModelManager().getModel(MFPartialModels.SHAFT_ROTOR);
    }

    @Override
    protected BakedModel getRotatingModel() {
        return rotatingModel;
    }
}

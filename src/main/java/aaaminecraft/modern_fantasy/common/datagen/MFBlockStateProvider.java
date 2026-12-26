package aaaminecraft.modern_fantasy.common.datagen;

import aaaminecraft.modern_fantasy.MainEntrance;
import aaaminecraft.modern_fantasy.common.register.MFBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

public class MFBlockStateProvider extends BlockStateProvider {

    public MFBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, MainEntrance.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {

        Block thermalBurner = MFBlocks.THERMAL_BURNER.get();

        horizontalBlock(thermalBurner, models().getExistingFile(modLoc("block/thermal_burner")));
    }
}

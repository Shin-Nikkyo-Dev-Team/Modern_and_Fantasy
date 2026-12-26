package aaaminecraft.modern_fantasy.common.datagen;

import net.minecraft.data.PackOutput;
import net.minecraftforge.client.model.generators.BlockModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

public class MFBlockModelProvider extends BlockModelProvider {

    public MFBlockModelProvider(PackOutput output, String modid, ExistingFileHelper existingFileHelper) {
        super(output, modid, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        cubeAll("thermal_boiler", modLoc("block/thermal_boiler"));
    }
}

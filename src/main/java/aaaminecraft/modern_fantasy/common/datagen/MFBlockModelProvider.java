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
        cubeAll("compacted_soil", modLoc("block/compacted_soil"));
        cubeAll("thermal_boiler", modLoc("block/thermal_boiler"));
        cubeAll("energy_extract_block", modLoc("block/energy_extract_block"));
        cubeAll("monitoring_supplier", modLoc("block/monitoring_supplier"));
    }
}

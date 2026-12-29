package aaaminecraft.modern_fantasy.common.datagen;

import aaaminecraft.modern_fantasy.MainEntrance;
import net.minecraft.data.PackOutput;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

public class MFItemModelProvider extends ItemModelProvider {

    public MFItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, MainEntrance.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {

        withExistingParent("compacted_soil", modLoc("block/compacted_soil"));
        withExistingParent("thermal_burner", modLoc("block/thermal_burner"));
        withExistingParent("thermal_boiler", modLoc("block/thermal_boiler"));
        withExistingParent("steam_turbine", modLoc("block/steam_turbine"));
        withExistingParent("electric_generator", modLoc("block/electric_generator"));
        withExistingParent("energy_extract_block", modLoc("block/energy_extract_block"));
        withExistingParent("monitoring_supplier", modLoc("block/monitoring_supplier"));
    }
}

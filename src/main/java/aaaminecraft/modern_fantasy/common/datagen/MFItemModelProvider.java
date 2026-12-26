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
        withExistingParent("thermal_burner", modLoc("block/thermal_burner"));
        withExistingParent("thermal_boiler", modLoc("block/thermal_boiler"));
        withExistingParent("steam_turbine", modLoc("block/steam_turbine"));
    }
}

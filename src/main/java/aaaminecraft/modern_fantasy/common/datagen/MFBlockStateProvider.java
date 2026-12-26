package aaaminecraft.modern_fantasy.common.datagen;

import aaaminecraft.modern_fantasy.MainEntrance;
import aaaminecraft.modern_fantasy.common.register.MFBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class MFBlockStateProvider extends BlockStateProvider {

    private static final String MACHINE_SIDE_1 = "block/machine_side1";
    private static final String MACHINE_TOP_1 = "block/machine_top1";

    public MFBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, MainEntrance.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {

        Block thermalBurner = MFBlocks.THERMAL_BURNER.get();
        Block thermalBoiler = MFBlocks.THERMAL_BOILER.get();
        Block steamTurbine = MFBlocks.STEAM_TURBINE.get();
        Block electricGenerator = MFBlocks.ELECTRIC_GENERATOR.get();

        ModelFile thermalBoilerModel = models()
                .getBuilder("thermal_boiler")
                .parent(new ModelFile.UncheckedModelFile(mcLoc("block/cube")))
                .texture("particle", modLoc(MACHINE_SIDE_1))
                .texture("north", modLoc("block/thermal_boiler_front"))
                .texture("south", modLoc(MACHINE_SIDE_1))
                .texture("east", modLoc(MACHINE_SIDE_1))
                .texture("west", modLoc(MACHINE_SIDE_1))
                .texture("up", modLoc(MACHINE_TOP_1))
                .texture("down", modLoc(MACHINE_SIDE_1));
        ModelFile steamTurbineModel = models()
                .getBuilder("steam_turbine")
                .parent(new ModelFile.UncheckedModelFile(mcLoc("block/cube")))
                .texture("particle", modLoc(MACHINE_SIDE_1))
                .texture("north", modLoc("block/steam_turbine_front"))
                .texture("south", modLoc(MACHINE_SIDE_1))
                .texture("east", modLoc(MACHINE_SIDE_1))
                .texture("west", modLoc(MACHINE_SIDE_1))
                .texture("up", modLoc(MACHINE_TOP_1))
                .texture("down", modLoc(MACHINE_SIDE_1));

        horizontalBlock(thermalBurner, models().getExistingFile(modLoc("block/thermal_burner")));
        horizontalBlock(thermalBoiler, thermalBoilerModel);
        horizontalBlock(steamTurbine, steamTurbineModel);
        horizontalBlock(electricGenerator, models().getExistingFile(modLoc("block/electric_generator")));
    }

    private void blockWithItem(RegistryObject<Block> object){
        simpleBlockWithItem(object.get(), cubeAll(object.get()));
    }
}

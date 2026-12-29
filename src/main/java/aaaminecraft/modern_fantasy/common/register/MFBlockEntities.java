package aaaminecraft.modern_fantasy.common.register;

import aaaminecraft.modern_fantasy.MainEntrance;
import aaaminecraft.modern_fantasy.common.blocks.blockentities.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class MFBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> REGISTER =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, MainEntrance.MODID);

    private MFBlockEntities(){}

    // register BlockEntity in this.
    public static final RegistryObject<BlockEntityType<ThermalBurnerBlockEntity>> THERMAL_BURNER = registerBlockEntity(
            "thermal_burner", ThermalBurnerBlockEntity::new, MFBlocks.THERMAL_BURNER
    );

    public static final RegistryObject<BlockEntityType<ThermalBoilerBlockEntity>> THERMAL_BOILER = registerBlockEntity(
            "thermal_boiler", ThermalBoilerBlockEntity::new, MFBlocks.THERMAL_BOILER
    );

    public static final RegistryObject<BlockEntityType<SteamTurbineBlockEntity>> STEAM_TURBINE = registerBlockEntity(
            "steam_turbine", SteamTurbineBlockEntity::new, MFBlocks.STEAM_TURBINE
    );

    public static final RegistryObject<BlockEntityType<ElectricGeneratorBlockEntity>> ELECTRIC_GENERATOR = registerBlockEntity(
            "electric_generator", ElectricGeneratorBlockEntity::new, MFBlocks.ELECTRIC_GENERATOR
    );

    public static final RegistryObject<BlockEntityType<EnergyExtractBlockEntity>> ENERGY_EXTRACT_BLOCK = registerBlockEntity(
            "energy_output", EnergyExtractBlockEntity::new, MFBlocks.ENERGY_EXTRACT_BLOCK
    );

    public static final RegistryObject<BlockEntityType<MonitoringSupplierBlockEntity>> MONITORING_SUPPLIER = registerBlockEntity(
            "monitoring_supplier", MonitoringSupplierBlockEntity::new, MFBlocks.MONITORING_SUPPLIER
    );

    private static <T extends BlockEntity> RegistryObject<BlockEntityType<T>> registerBlockEntity(
            String name,
            BlockEntityType.BlockEntitySupplier<T> factory,
            Supplier<? extends Block> validBlock) {
        return REGISTER.register(
                name,
                () -> BlockEntityType.Builder.of(factory, validBlock.get())
                        .build(null)
        );
    }

    public static void register(IEventBus bus){
        REGISTER.register(bus);
    }
}

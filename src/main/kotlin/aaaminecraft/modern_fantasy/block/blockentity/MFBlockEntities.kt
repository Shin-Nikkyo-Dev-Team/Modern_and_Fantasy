package aaaminecraft.modern_fantasy.block.blockentity;

import aaaminecraft.modern_fantasy.MainEntrance;
import aaaminecraft.modern_fantasy.block.MFBlocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class MFBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(
                    ForgeRegistries.BLOCK_ENTITY_TYPES,
                    MainEntrance.MODID
            );

    public static final RegistryObject<BlockEntityType<SolarGeneratorBlockEntity>> SOLAR_GENERATOR =
            BLOCK_ENTITIES.register("solar_generator",
                    () -> BlockEntityType.Builder.of(
                            SolarGeneratorBlockEntity::new,
                            MFBlocks.SOLAR_GENERATOR.get()
                    ).build(null)
            );

    public static final RegistryObject<BlockEntityType<CombustionGeneratorBlockEntity>> COMBUSTION_GENERATOR =
            BLOCK_ENTITIES.register("combustion_generator",
                    () -> BlockEntityType.Builder.of(
                            CombustionGeneratorBlockEntity::new,
                            MFBlocks.COMBUSTION_GENERATOR.get()
                    ).build(null)
            );

    public static final RegistryObject<BlockEntityType<MechanicalCrafterBlockEntity>> MECHANICAL_CRAFTER =
            BLOCK_ENTITIES.register("mechanical_crafter",
                    () -> BlockEntityType.Builder.of(
                            MechanicalCrafterBlockEntity::new,
                            MFBlocks.MECHANICAL_CRAFTER.get()
                    ).build(null)
            );

    public static final RegistryObject<BlockEntityType<MotorBlockEntity>> MOTOR =
            BLOCK_ENTITIES.register("motor", () ->
                    BlockEntityType.Builder.of(
                            MotorBlockEntity::new,
                            MFBlocks.MOTOR.get()
                    ).build(null)
            );

    public static void register(IEventBus bus) {
        BLOCK_ENTITIES.register(bus);
    }
}
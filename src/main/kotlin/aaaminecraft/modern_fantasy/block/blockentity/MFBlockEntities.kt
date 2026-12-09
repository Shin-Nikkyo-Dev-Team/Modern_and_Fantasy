package aaaminecraft.modern_fantasy.block.blockentity

import aaaminecraft.modern_fantasy.MainEntrance
import aaaminecraft.modern_fantasy.block.MFBlocks
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraftforge.eventbus.api.IEventBus
import net.minecraftforge.registries.DeferredRegister
import net.minecraftforge.registries.ForgeRegistries
import net.minecraftforge.registries.RegistryObject
import java.util.function.Supplier

object MFBlockEntities {
    @JvmField
    val BLOCK_ENTITIES: DeferredRegister<BlockEntityType<*>> =
        DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, MainEntrance.MODID)

    @JvmField
    val SOLAR_GENERATOR: RegistryObject<BlockEntityType<SolarGeneratorBlockEntity>> =
        BLOCK_ENTITIES.register("solar_generator", Supplier {
            BlockEntityType.Builder.of(
                { pos, state -> SolarGeneratorBlockEntity(pos, state) },
                MFBlocks.SOLAR_GENERATOR.get()
            ).build(null)
        })

    @JvmField
    val COMBUSTION_GENERATOR: RegistryObject<BlockEntityType<CombustionGeneratorBlockEntity>> =
        BLOCK_ENTITIES.register("combustion_generator", Supplier {
            BlockEntityType.Builder.of(
                { pos, state -> CombustionGeneratorBlockEntity(pos, state) },
                MFBlocks.COMBUSTION_GENERATOR.get()
            ).build(null)
        })

    @JvmField
    val MECHANICAL_CRAFTER: RegistryObject<BlockEntityType<MechanicalCrafterBlockEntity>> =
        BLOCK_ENTITIES.register("mechanical_crafter", Supplier {
            BlockEntityType.Builder.of(
                { pos, state -> MechanicalCrafterBlockEntity(pos, state) },
                MFBlocks.MECHANICAL_CRAFTER.get()
            ).build(null)
        })

    @JvmField
    val MOTOR: RegistryObject<BlockEntityType<MotorBlockEntity>> =
        BLOCK_ENTITIES.register("motor", Supplier {
            BlockEntityType.Builder.of(
                { pos, state -> MotorBlockEntity(pos, state) },
                MFBlocks.MOTOR.get()
            ).build(null)
        })

    @JvmStatic
    fun register(bus: IEventBus) {
        BLOCK_ENTITIES.register(bus)
    }
}

package aaaminecraft.modern_fantasy.common.register;

import aaaminecraft.modern_fantasy.MainEntrance;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.common.SoundActions;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

public final class MFFluids {

    public static final DeferredRegister<Fluid> REGISTER =
            DeferredRegister.create(ForgeRegistries.FLUIDS, MainEntrance.MODID);
    public static final DeferredRegister<FluidType> TYPE_REGISTER =
            DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, MainEntrance.MODID);
    public static final List<FluidEntry> ALL_ENTRIES = new ArrayList<>();

    private MFFluids() {}
    // =========================================================================

    public static final FluidEntry STEAM = registerFluid(
            "steam",
            properties -> properties
                    .density(1)
                    .viscosity(1)
                    .temperature(373)
    );

    // =========================================================================
    private static FluidEntry registerFluid(String name, Consumer<FluidType.Properties> typeProperties){

        AtomicReference<FluidEntry> reference = new AtomicReference<>();
        RegistryObject<FluidType> type = TYPE_REGISTER.register(
                name,
                () -> {
                    FluidType.Properties properties = FluidType.Properties.create()
                            .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                            .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_FILL);

                    typeProperties.accept(properties);
                    return new FluidType(properties);
                }
        );

        RegistryObject<ForgeFlowingFluid.Source> still = REGISTER.register(
                name,
                () -> new ForgeFlowingFluid.Source(reference.get().createProperties())
        );

        RegistryObject<ForgeFlowingFluid.Flowing> flowing = REGISTER.register(
                name + "_flowing",
                () -> new ForgeFlowingFluid.Flowing(reference.get().createProperties())
        );

        FluidEntry entry = new FluidEntry(type, still, flowing);
        reference.set(entry);
        ALL_ENTRIES.add(entry);

        return entry;
    }

    public static List<FluidEntry> getAllEntries() {
        return List.copyOf(ALL_ENTRIES);
    }

    public static void register(IEventBus bus) {
        REGISTER.register(bus);
        TYPE_REGISTER.register(bus);
    }

    public record FluidEntry(
            RegistryObject<FluidType> type,
            RegistryObject<ForgeFlowingFluid.Source> still,
            RegistryObject<ForgeFlowingFluid.Flowing> flowing
    ) {
        private ForgeFlowingFluid.Properties createProperties() {
            return new ForgeFlowingFluid.Properties(type, still, flowing);
        }

        public FluidType getType() {
            return type.get();
        }

        public ForgeFlowingFluid.Source getStill() {
            return still.get();
        }

        public ForgeFlowingFluid.Flowing getFlowing() {
            return flowing.get();
        }
    }

}

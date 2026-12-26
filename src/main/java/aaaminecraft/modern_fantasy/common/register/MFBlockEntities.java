package aaaminecraft.modern_fantasy.common.register;

import aaaminecraft.modern_fantasy.MainEntrance;
import aaaminecraft.modern_fantasy.common.blocks.blockentities.ThermalBurnerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class MFBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> REGISTER =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, MainEntrance.MODID);

    private MFBlockEntities(){}

    // register BlockEntity in this.
    public static final RegistryObject<BlockEntityType<ThermalBurnerBlockEntity>> THERMAL_BURNER =
            REGISTER.register(
            "thermal_burner",
                    () -> BlockEntityType.Builder.of(
                            ThermalBurnerBlockEntity::new,
                            MFBlocks.THERMAL_BURNER.get()
                    ).build(null));

    public static void register(IEventBus bus){
        REGISTER.register(bus);
    }
}

package aaaminecraft.modern_fantasy.common.register;

import aaaminecraft.modern_fantasy.MainEntrance;
import aaaminecraft.modern_fantasy.common.items.CrusherHammerItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Function;
import java.util.function.Supplier;

public final class MFItems {

    public static final DeferredRegister<Item> REGISTER =
            DeferredRegister.create(ForgeRegistries.ITEMS, MainEntrance.MODID);

    private MFItems() {}

    // modern industry
    public static final MFItemEntry<Item> CRUSHER_HUMMER = registerItem("crusher_hammer", Item.Properties::new, CrusherHammerItem::new);
    public static final MFItemEntry<Item> CRUSHED_STONE = registerItem("crushed_stone");

    public static final MFItemEntry<Item> BAUXITE = registerItem("bauxite");
    public static final MFItemEntry<Item> TIN = registerItem("tin");
    public static final MFItemEntry<Item> LEAD = registerItem("lead");
    public static final MFItemEntry<Item> ZINC = registerItem("zinc");
    public static final MFItemEntry<Item> NICKEL = registerItem("nickel");
    public static final MFItemEntry<Item> SILVER = registerItem("silver");
    public static final MFItemEntry<Item> SULFUR_CRYSTAL = registerItem("sulfur_crystal");
    public static final MFItemEntry<Item> HALITE = registerItem("halite");
    public static final MFItemEntry<Item> URANIUM = registerItem("uranium");
    public static final MFItemEntry<Item> ALUMINUM = registerItem("aluminum");

    // fantasy magics
    public static final MFItemEntry<Item> MAGICANIUM = registerItem("magicanium");

    private static <T extends Item> MFItemEntry<T> registerItem(String name, Supplier<Item.Properties> properties, Function<Item.Properties, T> factory){
        RegistryObject<T> item = REGISTER.register(name, () -> factory.apply(properties.get()));
        return new MFItemEntry<>(item);
    }

    private static MFItemEntry<Item> registerItem(String name){
        return registerItem(name, Item.Properties::new, Item::new);
    }

    public static final class MFItemEntry<T extends Item> implements Supplier<T> {

        private final RegistryObject<T> object;

        private MFItemEntry(RegistryObject<T> object){
            this.object = object;
        }

        @Override
        public T get(){
            return object.get();
        }

        public ResourceLocation getId() {
            return object.getId();
        }

        public RegistryObject<T> getObject(){
            return object;
        }
    }

    public static void register(IEventBus bus){
        REGISTER.register(bus);
    }
}

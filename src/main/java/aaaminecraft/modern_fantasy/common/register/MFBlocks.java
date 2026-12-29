package aaaminecraft.modern_fantasy.common.register;

import aaaminecraft.modern_fantasy.MainEntrance;
import aaaminecraft.modern_fantasy.common.blocks.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;

import java.util.function.Function;
import java.util.function.Supplier;

// ファクトリーパターンと関数型インターフェースを使った生成処理の分離による登録を行う
public final class MFBlocks {

    public static final DeferredRegister<Block> REGISTER =
            DeferredRegister.create(ForgeRegistries.BLOCKS, MainEntrance.MODID);

    private static <T extends Block> MFBlockEntry<T> registerBlock(String name, Supplier<BlockBehaviour.Properties> properties, Function<BlockBehaviour.Properties, T> factory) {
        RegistryObject<T> block = REGISTER.register(name, () -> factory.apply(properties.get()));
        MFItems.REGISTER.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return new MFBlockEntry<>(block);
    }

    private MFBlocks() {}

    // 自然エレメント
    public static final MFBlockEntry<CompactedSoilBlock> COMPACTED_SOIL = registerBlock("compacted_soil", MFBlockProperties.DIRT_ELEMENTS, CompactedSoilBlock::new);

    // 鉱石
    public static final MFBlockEntry<BauxiteOreBlock> BAUXITE_ORE = registerBlock("bauxite_ore", MFBlockProperties.STONE_ORE, BauxiteOreBlock::new);
    public static final MFBlockEntry<NickelOreBlock> NICKEL_ORE = registerBlock("nickel_ore", MFBlockProperties.STONE_ORE, NickelOreBlock::new);
    public static final MFBlockEntry<SulfurOreBlock> SULFUR_ORE = registerBlock("sulfur_ore", MFBlockProperties.STONE_ORE, SulfurOreBlock::new);
    public static final MFBlockEntry<HaliteOreBlock> HALITE_ORE = registerBlock("halite_ore", MFBlockProperties.STONE_ORE, HaliteOreBlock::new);
    public static final MFBlockEntry<UraniumOreBlock> URANIUM_ORE = registerBlock("uranium_ore", MFBlockProperties.STONE_ORE, UraniumOreBlock::new);

    // 工業ブロック
    public static final MFBlockEntry<ThermalBurnerBlock> THERMAL_BURNER = registerBlock("thermal_burner", MFBlockProperties.METAL_MACHINE, ThermalBurnerBlock::new);
    public static final MFBlockEntry<ThermalBoilerBlock> THERMAL_BOILER = registerBlock("thermal_boiler", MFBlockProperties.METAL_MACHINE, ThermalBoilerBlock::new);
    public static final MFBlockEntry<SteamTurbineBlock> STEAM_TURBINE = registerBlock("steam_turbine", MFBlockProperties.METAL_MACHINE, SteamTurbineBlock::new);
    public static final MFBlockEntry<ElectricGeneratorBlock> ELECTRIC_GENERATOR = registerBlock("electric_generator", MFBlockProperties.METAL_MACHINE, ElectricGeneratorBlock::new);
    public static final MFBlockEntry<EnergyExtractBlock> ENERGY_EXTRACT_BLOCK = registerBlock("energy_output", MFBlockProperties.METAL_MACHINE, EnergyExtractBlock::new);
    public static final MFBlockEntry<MonitoringSupplierBlock> MONITORING_SUPPLIER = registerBlock("monitoring_supplier", MFBlockProperties.METAL_MACHINE, MonitoringSupplierBlock::new);

    public static final class MFBlockEntry<T extends Block> implements Supplier<T>, ItemLike {

        private final RegistryObject<T> object;

        private MFBlockEntry(RegistryObject<T> object){
            this.object = object;
        }

        @Override
        public T get() {
            return object.get();
        }

        public ResourceLocation getId(){
            return object.getId();
        }

        public RegistryObject<T> getObject() {
            return object;
        }

        @Override
        public @NotNull Item asItem(){
            return get().asItem();
        }
    }

    public static final class MFBlockProperties {

        private MFBlockProperties(){}

        public static final Supplier<BlockBehaviour.Properties> DIRT_ELEMENTS =
                () -> BlockBehaviour.Properties.copy(Blocks.DIRT).strength(2.0F);

        public static final Supplier<BlockBehaviour.Properties> STONE_ORE =
                () -> BlockBehaviour.Properties.copy(Blocks.STONE)
                        .strength(3.0F);

        public static final Supplier<BlockBehaviour.Properties> METAL_MACHINE =
                () -> BlockBehaviour.Properties.of()
                        .mapColor(MapColor.METAL)
                        .sound(SoundType.METAL)
                        .strength(3.0F, 15.0F)
                        .requiresCorrectToolForDrops();
    }

    public static void register(IEventBus bus){
        REGISTER.register(bus);
    }
}

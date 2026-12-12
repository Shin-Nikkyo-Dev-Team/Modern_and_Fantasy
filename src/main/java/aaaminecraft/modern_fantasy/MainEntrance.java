package aaaminecraft.modern_fantasy;

import aaaminecraft.modern_fantasy.block.MFBlocks;
import aaaminecraft.modern_fantasy.block.blockentity.MFBlockEntities;
import aaaminecraft.modern_fantasy.datagen.MFBlockStateProvider;
import aaaminecraft.modern_fantasy.datagen.MFBlockTagGenerator;
import aaaminecraft.modern_fantasy.datagen.MFItemModelProvider;
import aaaminecraft.modern_fantasy.datagen.MFItemTagGenerator;
import aaaminecraft.modern_fantasy.datagen.MFRecipeProvider;
import aaaminecraft.modern_fantasy.entity.MFEntities;
import aaaminecraft.modern_fantasy.event.AddReloadedResourceEvent;
import aaaminecraft.modern_fantasy.item.MFCreativeTabs;
import aaaminecraft.modern_fantasy.item.MFItems;
import aaaminecraft.modern_fantasy.logics.multiblock.MultiBlockResourceManager;
import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.AddReloadListenerEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

/**
 * <h1>Modern and Fantasy</h1>
 * <br>
 * This mod is an all-out war mod that incorporates industrial, magical, combat, and exploration elements into Minecraft.
 * It features a unique modern industrial system,
 * a fantasy-inspired and mystical magic system,
 * survival combat with numerous enemies and weapons,
 * adventure-driven gameplay set in a vast world,
 * and systems designed to assist with exploration.
 * The next mod is “The Legend of Fusions,” an RPG mod consisting of numerous mods centered around this one. Stay tuned for its release!
 * <hr>
 * このMODはMinecraft内に工業・魔術・戦闘・探索要素を盛り込んだ総力戦MODです。
 * 追加要素
 * ・独自の現代的な工業
 * ・ファンタジーで神秘的な魔法システム
 * ・数多な敵と武器でのサバイバル戦闘
 * ・壮大な世界を舞台とした冒険仕掛け要素と探検をアシストするシステム
 * 次のMODはこのMODを中心とした多数のMODからなるRPGMOD "the Legend of Fusions"です。リリースに乞うご期待！
 * @author Yuyuto
 * @since 5.11.2026
 */
@Mod(MainEntrance.MODID)
public class MainEntrance {

    public static final String MODID = "modern_fantasy";
    private static final Logger LOGGER = LogUtils.getLogger();
    public final MultiBlockResourceManager multiBlockResourceManager = new MultiBlockResourceManager();

    /**
     * MODが読み込まれた時に実行されるメインインスタンス。
     */
    public MainEntrance() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        MFCreativeTabs.register(modEventBus);
        MFItems.register(modEventBus);
        MFBlocks.register(modEventBus);
        MFBlockEntities.register(modEventBus);
        MFEntities.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::gatherData);
        MinecraftForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);

    }

    // サーバーとクライアント側の初期化処理。
    private void commonSetup(final FMLCommonSetupEvent event) {
    }

    /**
     * DataGenの実行条件に応じて、クライアント用・サーバー用Providerを登録する。
     */
    private void gatherData(final GatherDataEvent event) {
        var generator = event.getGenerator();
        var packOutput = generator.getPackOutput();
        var lookupProvider = event.getLookupProvider();
        var existingFileHelper = event.getExistingFileHelper();

        generator.addProvider(event.includeClient(), new MFBlockStateProvider(packOutput, existingFileHelper));
        generator.addProvider(event.includeClient(), new MFItemModelProvider(packOutput, existingFileHelper));
        generator.addProvider(event.includeServer(), new MFRecipeProvider(packOutput));
        var blockTags = new MFBlockTagGenerator(packOutput, lookupProvider, existingFileHelper);
        generator.addProvider(
                event.includeServer(),
                blockTags
        );
        generator.addProvider(
                event.includeServer(),
                new MFItemTagGenerator(packOutput, lookupProvider, blockTags, existingFileHelper)
        );
    }

    /**
     * クリエイティブタブにアイテムを登録する
     */
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS){
            event.accept(MFItems.CARBON_FIBER_BUNDLES);
            event.accept(MFItems.DRAGON_BLOOD_ORE);
            event.accept(MFItems.ELECTRONIC_CONTROL_BOARD);
            event.accept(MFItems.FAIRY_FEATHERS);
            event.accept(MFItems.FORGED_ALLOY_PLATE);
            event.accept(MFItems.GENERAL_PURPOSE_ELECTRIC_MOTORS);
            event.accept(MFItems.HIGH_VOLTAGE_CAPACITOR);
            event.accept(MFItems.INDUSTRIAL_SENSOR);
            event.accept(MFItems.MAGIC_CORE);
            event.accept(MFItems.MAGICANIUM);
            event.accept(MFItems.MOONLIGHT_GRASS);
            event.accept(MFItems.OBSIDIAN_MAGIC_STONE);
            event.accept(MFItems.PHILOSOPHER_STONE_FRAGMENT);
            event.accept(MFItems.PRECISION_MACHINED_PARTS);
            event.accept(MFItems.QUANTUM_COMPUTATION_CORE);
            event.accept(MFItems.REFINED_ALLOY_PLATE);
            event.accept(MFItems.REINFORCED_POLYMER);
            event.accept(MFItems.SMALL_POWER_CELL);
            event.accept(MFItems.SPIRIT_STONE);
            event.accept(MFItems.STAR_SILVER_ORE);
            event.accept(MFItems.WORLD_TREE_SAP);
        }
    }

    // リソースがリロードされた時に実行される
    @SubscribeEvent
    public void onAddReloadedListener(AddReloadListenerEvent event){
        event.addListener(new AddReloadedResourceEvent(multiBlockResourceManager));
    }

    // サーバーがスタートしたときに使われる。主にデバッグ目的で使うのがよい。
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }

    // クライアント側のイベントの総登録メソッド
    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {

        // クライアントがスタートしたときに使われる。デバッグ目的で使うのがよい。
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            LOGGER.info("HELLO FROM CLIENT SETUP");
            LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
        }
    }

}

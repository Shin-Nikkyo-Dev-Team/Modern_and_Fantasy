package aaaminecraft.modern_fantasy;

import aaaminecraft.modern_fantasy.client.gui.MFClientGuiRegistry;
import aaaminecraft.modern_fantasy.client.gui.page.MFGuiPages;
import aaaminecraft.modern_fantasy.common.blocks.multiblocks.powerplant.PowerPlantLogicRegistry;
import aaaminecraft.modern_fantasy.common.datagen.MFDataGenerators;
import aaaminecraft.modern_fantasy.common.logics.energy.powerplant.PowerPlantConfigs;
import aaaminecraft.modern_fantasy.common.network.MFNetwork;
import aaaminecraft.modern_fantasy.common.register.*;
import aaaminecraft.modern_fantasy.common.entity.MFEntities;
import aaaminecraft.modern_fantasy.common.event.AddReloadedResourceEvent;
import aaaminecraft.modern_fantasy.common.logics.multiblock.MultiBlockResourceManager;
import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.AddReloadListenerEvent;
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
 * @date 5.11.2026
 */
@Mod(MainEntrance.MODID)
public class MainEntrance {

    public static final String MODID = "modern_fantasy";
    private static final Logger LOGGER = LogUtils.getLogger();
    private static MainEntrance INSTANCE;

    private final MultiBlockResourceManager multiBlockResourceManager = new MultiBlockResourceManager();
    private final PowerPlantLogicRegistry powerPlantLogicRegistry = new PowerPlantLogicRegistry();
    private final PowerPlantConfigs powerPlantConfigs = new PowerPlantConfigs();

    /**
     * MODが読み込まれた時に実行されるメインインスタンス。
     */
    public MainEntrance() {

        INSTANCE = this;
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        MFCreativeTabs.register(modEventBus);
        MFItems.register(modEventBus);
        MFBlocks.register(modEventBus);
        MFBlockEntities.register(modEventBus);
        MFEntities.register(modEventBus);
        MFFluids.register(modEventBus);
        MFMenuTypes.REGISTER.register(modEventBus);

        PowerPlantMultiBlocks.register(this);
        MFNetwork.register();

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(MFDataGenerators::gatherData);
        MinecraftForge.EVENT_BUS.register(this);

    }

    public static MainEntrance getInstance(){
        return INSTANCE;
    }

    public MultiBlockResourceManager getMultiBlockResourceManager() {
        return multiBlockResourceManager;
    }
    public PowerPlantLogicRegistry getPowerPlantLogicRegistry() {
        return powerPlantLogicRegistry;
    }
    public PowerPlantConfigs getPowerPlantConfigs() {
        return powerPlantConfigs;
    }

    // サーバーとクライアント側の初期化処理。
    private void commonSetup(final FMLCommonSetupEvent event) {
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

        // クライアントがスタートしたときに使われる。
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {

            event.enqueueWork(MFClientGuiRegistry::register);
            event.enqueueWork(MFGuiPages::register);
            LOGGER.info("HELLO FROM CLIENT SETUP");
            LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
        }
    }

}

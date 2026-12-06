package aaaminecraft.modern_fantasy.client;

import aaaminecraft.modern_fantasy.MainEntrance;
import aaaminecraft.modern_fantasy.menu.MFMenuTypes;
import aaaminecraft.modern_fantasy.gui.mechanical_crafter.MechanicalCrafterScreen;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

/**
 * クライアント専用イベント処理。
 */
@Mod.EventBusSubscriber(
        modid = MainEntrance.MODID,
        bus = Mod.EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public final class ClientModEvents {

    private ClientModEvents() {}

    /**
     * クライアント初期化時にScreenを登録する。
     *
     * @param event クライアント初期化イベント
     */
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> MenuScreens.register(
                MFMenuTypes.MECHANICAL_CRAFTER.get(),
                MechanicalCrafterScreen::new
        ));
    }
}
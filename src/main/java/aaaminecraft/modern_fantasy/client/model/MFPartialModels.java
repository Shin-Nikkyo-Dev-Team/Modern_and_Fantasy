package aaaminecraft.modern_fantasy.client.model;

import aaaminecraft.modern_fantasy.MainEntrance;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = MainEntrance.MODID,
        bus = Mod.EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public class MFPartialModels {

    public static final ResourceLocation SHAFT_ROTOR =
            new ResourceLocation(MainEntrance.MODID, "block/shaft_rotor");

    @SubscribeEvent
    public static void registerAdditional(ModelEvent.RegisterAdditional event){
        event.register(SHAFT_ROTOR);
    }
}

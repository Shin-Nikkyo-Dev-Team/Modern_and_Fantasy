package aaaminecraft.modern_fantasy.common.event;

import aaaminecraft.modern_fantasy.MainEntrance;
import aaaminecraft.modern_fantasy.common.logics.multiblock.MultiBlockHandler;
import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.level.ChunkEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = MainEntrance.MODID,
        bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class MultiBlockEventHandler {

    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event){
        if (!(event.getLevel() instanceof ServerLevel world)) return;
        MultiBlockHandler.onChunkLoaded(world, event.getChunk().getPos());
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event){
        if (event.phase != TickEvent.Phase.END) return;
       MultiBlockHandler.processReloadQueue(event.getServer());
    }
}

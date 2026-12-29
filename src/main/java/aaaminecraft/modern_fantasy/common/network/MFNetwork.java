/**
 * Yuyuto
 * CopyRight (c) 2026
 */
package aaaminecraft.modern_fantasy.common.network;

import aaaminecraft.modern_fantasy.MainEntrance;
import aaaminecraft.modern_fantasy.common.network.packet.MFEnergyStorageSyncPacket;
import aaaminecraft.modern_fantasy.common.network.packet.MFTankSyncPacket;
import aaaminecraft.modern_fantasy.common.network.packet.gui.MFGuiActionPacket;
import aaaminecraft.modern_fantasy.common.network.packet.gui.MFGuiSyncPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public class MFNetwork {

    private static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry
            .newSimpleChannel(
                    new ResourceLocation(MainEntrance.MODID, "main"),
                    () -> PROTOCOL_VERSION,
                    PROTOCOL_VERSION::equals,
                    PROTOCOL_VERSION::equals
            );
    private static int packetId = 0;

    private MFNetwork(){}

    public static void register(){
        CHANNEL.messageBuilder(MFGuiSyncPacket.class, packetId++)
                .encoder(MFGuiSyncPacket::encode)
                .decoder(MFGuiSyncPacket::decode)
                .consumerMainThread(MFGuiSyncPacket::handle)
                .add();

        CHANNEL.messageBuilder(MFGuiActionPacket.class, packetId++)
                .encoder(MFGuiActionPacket::encode)
                .decoder(MFGuiActionPacket::decode)
                .consumerMainThread(MFGuiActionPacket::handle)
                .add();

        CHANNEL.messageBuilder(MFEnergyStorageSyncPacket.class, packetId++)
                .encoder(MFEnergyStorageSyncPacket::encode)
                .decoder(MFEnergyStorageSyncPacket::decode)
                .consumerMainThread(MFEnergyStorageSyncPacket::handle)
                .add();

        CHANNEL.messageBuilder(MFTankSyncPacket.class, packetId++)
                .encoder(MFTankSyncPacket::encode)
                .decoder(MFTankSyncPacket::decode)
                .consumerMainThread(MFTankSyncPacket::handle)
                .add();
    }

    public static void sendGuiSync(ServerPlayer player, MFGuiSyncPacket packet){
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), packet);
    }

    public static void sendEnergyStorageSync(ServerPlayer player, MFEnergyStorageSyncPacket packet) {
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), packet);
    }

    public static void sendTankSync(ServerPlayer player, MFTankSyncPacket packet){
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), packet);
    }
}

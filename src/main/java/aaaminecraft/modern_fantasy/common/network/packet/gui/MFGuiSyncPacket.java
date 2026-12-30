/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.network.packet.gui;

import aaaminecraft.modern_fantasy.client.network.MFGuiClientPackHandler;
import aaaminecraft.modern_fantasy.common.menus.gui.core.MFGuiDescriptor;
import aaaminecraft.modern_fantasy.common.menus.gui.core.MFGuiMember;
import aaaminecraft.modern_fantasy.common.menus.gui.core.MFGuiTab;
import io.netty.handler.codec.DecoderException;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public record MFGuiSyncPacket(int containerId, List<MFGuiTab> tabs, List<MFGuiMember> members) {

    private static final int MAX_TABS = 256;
    private static final int MAX_MEMBERS = 256;

    public MFGuiSyncPacket {
        tabs = List.copyOf(tabs);
        members = List.copyOf(members);
    }

    /**
     * Serialize packet
     * <br>
     * パケットをシリアライズする。
     */
    public void encode(FriendlyByteBuf buf) {

        buf.writeVarInt(containerId);
        buf.writeVarInt(tabs.size());

        for (MFGuiTab tab : tabs) {

            MFGuiDescriptor descriptor = tab.descriptor();

            buf.writeBlockPos(tab.pos());
            buf.writeResourceLocation(descriptor.id());
            buf.writeResourceLocation(descriptor.type());
            buf.writeComponent(descriptor.title());
            buf.writeResourceLocation(descriptor.icon());
            buf.writeVarInt(descriptor.order());
        }

        buf.writeVarInt(members.size());

        for (MFGuiMember member : members){

            buf.writeBlockPos(member.pos());
            buf.writeComponent(member.title());
            buf.writeResourceLocation(member.icon());
            buf.writeVarInt(member.order());
        }
    }

    /**
     * Deserialize packet
     * <br>
     * パケットをデシリアライズする。
     */
    public static MFGuiSyncPacket decode(FriendlyByteBuf buf) {

        int containerId = buf.readVarInt();
        int tabCount = buf.readVarInt();

        if (tabCount < 0 || tabCount > MAX_TABS) throw new DecoderException("[MF-PACKET-SYNC-FOR-GUI-001] Invalid MF GUI tab count: " + tabCount + ". If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
        List<MFGuiTab> tabs = new ArrayList<>();
        for (int i = 0; i < tabCount; i++) {

            BlockPos pos = buf.readBlockPos();
            ResourceLocation id = buf.readResourceLocation();
            ResourceLocation type = buf.readResourceLocation();
            Component title = buf.readComponent();
            ResourceLocation icon = buf.readResourceLocation();
            int order = buf.readVarInt();

            MFGuiDescriptor descriptor = new MFGuiDescriptor(id, type, title, icon, order);
            tabs.add(new MFGuiTab(pos, descriptor));
        }

        int memberCount = buf.readVarInt();

        if (memberCount < 0 || memberCount > MAX_MEMBERS) throw new DecoderException("[MF-PACKET-SYNC-FOR-GUI-002] Invalid MF GUI member count: " + memberCount + ". If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
        List<MFGuiMember> members = new ArrayList<>();
        for (int i = 0; i < memberCount; i++) {

            BlockPos pos = buf.readBlockPos();
            Component title = buf.readComponent();
            ResourceLocation icon = buf.readResourceLocation();
            int order = buf.readVarInt();

            members.add(new MFGuiMember(pos, title, icon, order));
        }

        return new MFGuiSyncPacket(containerId, tabs, members);
    }

    /**
     * パケット処理メソッド
     */
    public void handle(Supplier<NetworkEvent.Context> contextSupplier) {

        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(
                Dist.CLIENT, () -> () -> MFGuiClientPackHandler.handleGuiSync(this)
        ));

        context.setPacketHandled(true);
    }
}

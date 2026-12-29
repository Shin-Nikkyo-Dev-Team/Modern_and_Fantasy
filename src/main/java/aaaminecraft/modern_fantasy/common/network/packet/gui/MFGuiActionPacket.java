/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.network.packet.gui;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class MFGuiActionPacket {

    public void encode(FriendlyByteBuf friendlyByteBuf) {
    }

    public static MFGuiActionPacket decode(FriendlyByteBuf friendlyByteBuf) {
        return null;
    }

    public void handle(Supplier<NetworkEvent.Context> contextSupplier) {
    }
}

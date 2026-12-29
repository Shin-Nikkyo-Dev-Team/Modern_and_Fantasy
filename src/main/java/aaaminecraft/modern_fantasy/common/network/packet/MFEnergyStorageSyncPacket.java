/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.network.packet;

import aaaminecraft.modern_fantasy.common.menus.gui.data.energy.MFEnergyStorageGuiData;
import aaaminecraft.modern_fantasy.client.network.MFGuiClientPackHandler;
import io.netty.handler.codec.DecoderException;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public record MFEnergyStorageSyncPacket(int containerId, List<EnergyEntry> entries) {

    public MFEnergyStorageSyncPacket {
        entries = List.copyOf(entries);
    }

    public void encode(FriendlyByteBuf buf){
        buf.writeVarInt(containerId);
        buf.writeVarInt(entries.size());

        for (EnergyEntry entry : entries){
            buf.writeBlockPos(entry.pos);

            MFEnergyStorageGuiData data = entry.data();

            buf.writeVarInt(data.energyStored());
            buf.writeVarInt(data.capacity());
            buf.writeVarInt(data.input());
            buf.writeVarInt(data.output());
            buf.writeBoolean(data.canReceive());
            buf.writeBoolean(data.canExtract());
        }
    }

    public static MFEnergyStorageSyncPacket decode(FriendlyByteBuf buf){
        int containerId = buf.readVarInt();
        int size = buf.readVarInt();

        if (size < 0 || size > 256) throw new DecoderException("[MF-ENERGY-PACKET-001] Invalid energy entry count: " + size + ". If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
        List<EnergyEntry> entries = new ArrayList<>();

        for (int i = 0; i < size; i++){
            BlockPos pos = buf.readBlockPos();

            MFEnergyStorageGuiData data = new MFEnergyStorageGuiData(
                    buf.readVarInt(),
                    buf.readVarInt(),
                    buf.readVarInt(),
                    buf.readVarInt(),
                    buf.readBoolean(),
                    buf.readBoolean()
            );

            entries.add(new EnergyEntry(pos, data));
        }

        return new MFEnergyStorageSyncPacket(containerId, entries);
    }

    public void handle(Supplier<NetworkEvent.Context> contextSupplier) {

        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(
                Dist.CLIENT, () -> () -> MFGuiClientPackHandler.handleEnergySync(this)
        ));
        context.setPacketHandled(true);
    }

    public record EnergyEntry(BlockPos pos, MFEnergyStorageGuiData data) {
        public EnergyEntry {
            pos = pos.immutable();
        }
    }
}

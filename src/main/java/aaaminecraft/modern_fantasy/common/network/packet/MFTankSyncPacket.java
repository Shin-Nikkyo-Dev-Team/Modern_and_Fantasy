/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.network.packet;

import aaaminecraft.modern_fantasy.client.network.MFGuiClientPackHandler;
import aaaminecraft.modern_fantasy.common.menus.gui.data.tank.MFTankGroupGuiData;
import aaaminecraft.modern_fantasy.common.menus.gui.data.tank.MFTankGuiData;
import io.netty.handler.codec.DecoderException;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public record MFTankSyncPacket(int containerId, List<TankEntry> entries) {

    public MFTankSyncPacket {
        entries = List.copyOf(entries);
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeVarInt(containerId);
        buf.writeVarInt(entries.size());

        for (TankEntry entry : entries){
            buf.writeBlockPos(entry.pos);

            MFTankGroupGuiData data = entry.data;
            buf.writeVarInt(data.tanks().size());

            for (MFTankGuiData tankData : data.tanks()) {

                buf.writeResourceLocation(tankData.tankId());
                buf.writeResourceLocation(tankData.fluidId());
                buf.writeVarInt(tankData.amount());
                buf.writeVarInt(tankData.capacity());
                buf.writeBoolean(tankData.canFill());
                buf.writeBoolean(tankData.canDrain());
            }
        }
    }

    public static MFTankSyncPacket decode(FriendlyByteBuf buf) {
        int containerId = buf.readVarInt();
        int size = buf.readVarInt();

        if (size < 0 || size > 256) throw new DecoderException("[MF-TANK-PACKET-001] Invalid tank entry count: " + size + ". If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
        List<TankEntry> entries = new ArrayList<>();

        for (int i = 0; i < size; i++){
            BlockPos pos = buf.readBlockPos();
            int tankCount = buf.readVarInt();

            if (tankCount < 0 || tankCount > 256) throw new DecoderException("[MF-TANK-PACKET-002] Invalid tank count: " + tankCount + ". If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
            List<MFTankGuiData> tanks = new ArrayList<>();

            for (int j = 0; j < tankCount; j++){
                MFTankGuiData data = new MFTankGuiData(
                        buf.readResourceLocation(),
                        buf.readResourceLocation(),
                        buf.readVarInt(),
                        buf.readVarInt(),
                        buf.readBoolean(),
                        buf.readBoolean()
                );

                tanks.add(data);
            }

            MFTankGroupGuiData data = new MFTankGroupGuiData(tanks);
            entries.add(new TankEntry(pos, data));
        }

        return new MFTankSyncPacket(containerId, entries);
    }

    public void handle(Supplier<NetworkEvent.Context> contextSupplier){

        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(
                Dist.CLIENT, () -> () -> MFGuiClientPackHandler.handleTankSync(this)
        ));

        context.setPacketHandled(true);
    }

    public record TankEntry(BlockPos pos, MFTankGroupGuiData data){

        public TankEntry {
            pos = pos.immutable();
        }
    }
}

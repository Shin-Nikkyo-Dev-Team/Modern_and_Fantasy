/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.client.network;

import aaaminecraft.modern_fantasy.common.gui.menu.MFMultiblockMenu;
import aaaminecraft.modern_fantasy.common.network.packet.gui.MFGuiSyncPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.world.inventory.AbstractContainerMenu;

public class MFGuiClientPackHandler {

    private MFGuiClientPackHandler(){}

    public static void handleGuiSync(MFGuiSyncPacket packet) {

        Minecraft client = Minecraft.getInstance();
        if (client.player == null) return;

        AbstractContainerMenu currentMenu = client.player.containerMenu;
        if (!(currentMenu instanceof MFMultiblockMenu menu)) return;
        if (menu.containerId != packet.containerId()) return;

        menu.setSyncedTabs(packet.tabs());
    }
}

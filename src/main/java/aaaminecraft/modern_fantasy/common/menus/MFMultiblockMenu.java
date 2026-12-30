/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.menus;

import aaaminecraft.modern_fantasy.common.menus.gui.core.*;
import aaaminecraft.modern_fantasy.common.menus.gui.data.IMFTankGuiProvider;
import aaaminecraft.modern_fantasy.common.menus.gui.data.energy.MFEnergyStorageGuiData;
import aaaminecraft.modern_fantasy.common.blocks.parent.MFMasterMultiBlockEntity;
import aaaminecraft.modern_fantasy.common.menus.gui.data.IMFEnergyStorageGuiProvider;
import aaaminecraft.modern_fantasy.common.menus.gui.data.tank.MFTankGroupGuiData;
import aaaminecraft.modern_fantasy.common.network.MFNetwork;
import aaaminecraft.modern_fantasy.common.network.packet.MFEnergyStorageSyncPacket;
import aaaminecraft.modern_fantasy.common.network.packet.MFTankSyncPacket;
import aaaminecraft.modern_fantasy.common.network.packet.gui.MFGuiSyncPacket;
import aaaminecraft.modern_fantasy.common.register.MFMenuTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

import javax.annotation.Nullable;
import java.util.*;

/**
 * Menu for multiblock structures.
 * <br>
 * マルチブロック構造用メニュー。
 *
 * <p>
 *     Collects GUI descriptors from all multiblock member
 *     BlockEntities implementing {@link IMFGuiProvider}.
 * </p>
 * <p>
 *     The GUI tab list is periodically refreshed while the menu is open.
 *     Changes are exposed through {@link #onTabChanged(List)}}
 *     for network synchronization.
 * </p>
 *
 * <P>
 *     {@link IMFGuiProvider} を実装するすべての
 *     マルチブロック構成ブロックエンティティから、GUI記述子を収集する。
 * </P>
 * <p>
 *     メニューが開いている間、GUIのタブリストは定期的に更新される。
 *     変更内容は、ネットワーク同期のために {@link #onTabChanged(List)} を通じて公開される。
 * </p>
 *
 * @author Yuyuto
 */
public class MFMultiblockMenu extends AbstractMFMenu{

    private static final int TAB_REFRESH_INTERVAL = 5;

    private final Player player;
    private final BlockPos masterPos;

    private List<MFGuiTab> tabs = new ArrayList<>();
    private List<MFGuiMember> guiMembers = new ArrayList<>();
    private int refreshTimer = 0;
    private boolean initSyncPending = true;
    private final Map<BlockPos, MFEnergyStorageGuiData> energyStorageData = new HashMap<>();
    private final Map<BlockPos, MFTankGroupGuiData> tankData = new HashMap<>();

    public MFMultiblockMenu(MenuType<?> type, int containerId, Inventory inventory, BlockPos masterPos) {
        super(type, containerId);
        this.player = inventory.player;
        this.masterPos = masterPos.immutable();
    }

    public MFMultiblockMenu(int containerId, Inventory inventory, FriendlyByteBuf buf){
        this(MFMenuTypes.MULTIBLOCK.get(), containerId, inventory, buf.readBlockPos());
    }

    /**
     * Gets the position of the master BlockEntity.
     * <br>
     * MasterのBlockEntityのBlockPosを取得する。
     *
     * @return master BlockPos
     * <br> MasterのBlockPos
     */
    public BlockPos getMasterPos(){
        return masterPos;
    }

    /**
     * Gets the current GUI tab list.
     * <br>
     * 現在のGUIタブ一覧を取得する。
     *
     * @return immutable GUI tab list
     * <br> 現在のGUIタブリストのコピー(変更不能)
     */
    public List<MFGuiTab> getTabs(){
        return List.copyOf(tabs);
    }

    /**
     * Replaces the GUI tab list received from the server.
     * <br>
     * GUIタブを置き換え、サーバーに転送する。
     *
     * <p>
     *     This method is intended for client-side synchronization.
     *     <br>
     *     このメソッドは、意図的にクライアントサイドと同期している。
     * </p>
     *
     * @param newTabs synchronized GUI tabs
     *                <br> 同期したいGUIのタブリスト
     */
    public void setSyncedTabs(List<MFGuiTab> newTabs){
        this.tabs = new ArrayList<>(newTabs);
    }

    /**
     * Replaces the GUI Member list received from the server.
     *<br>
     * サーバーから受信したGUI Member一覧を置き換える。
     *
     * @param newMembers synchronized GUI Member list
     *                   <br> 同期したいGUIメンバーリスト
     */
    public void setSyncedGuiMembers(List<MFGuiMember> newMembers) {
        this.guiMembers = new ArrayList<>(newMembers);
    }

    /**
     * Replace all synchronized EnergyStorage GUI data.
     * <br>
     * 同期されたすべてのEnergyStorage GUIデータを置き換える。
     *
     * @param entries synchronized EnergyStorage entries
     *                <br> 同期されたEnergyStorageエントリー
     */
    public void setSyncedEnergyStorageData(List<MFEnergyStorageSyncPacket.EnergyEntry> entries) {

        energyStorageData.clear();
        for (MFEnergyStorageSyncPacket.EnergyEntry entry : entries) {
            energyStorageData.put(entry.pos(), entry.data());
        }
    }

    /**
     * Replaces all synchronized Tank GUI data.
     * <br>
     * 同期されたすべてのTank GUIデータを置き換える。
     *
     * @param entries synchronized Tank entries
     *                 <br> 同期されたTankエントリー
     */
    public void setSyncedTankData(List<MFTankSyncPacket.TankEntry> entries) {

        tankData.clear();
        for (MFTankSyncPacket.TankEntry entry : entries) {
            tankData.put(entry.pos(), entry.data());
        }
    }

    /**
     * Refreshes the GUI tab list from the multiblock members.
     * <br>
     * マルチブロックの構成要素から、GUIのタブリストを更新する。
     *
     * @param world server level
     *              <br> サーバーレベル
     */
    public void refreshTabs(ServerLevel world){

        List<MFGuiTab> newTab = collectTabs(world);
        if (tabs.equals(newTab)) return;

        tabs = newTab;
        onTabChanged(getTabs());

    }

    /**
     * サーバー側で収集したGUI Member一覧を更新する。
     *
     * @param world サーバーレベル
     */
    private void refreshGuiMembers(ServerLevel world) {

        List<MFGuiMember> newMembers = collectGuiMembers(world);
        if (guiMembers.equals(newMembers)) return;

        guiMembers = newMembers;
        if (player instanceof ServerPlayer player) MFNetwork.sendGuiSync(player, new MFGuiSyncPacket(containerId, tabs, guiMembers));
    }

    /**
     * Collects GUI tabs from all multiblock members.
     * <br>
     * すべてのマルチブロック構成要素からGUIタブを収集する。
     *
     * @param world server level
     *              <br> サーバーレベル
     * @return collected GUI tabs
     * <br> 収集したGUIタブのリスト
     */
    private List<MFGuiTab> collectTabs(ServerLevel world) {

        BlockEntity masterEntity = getLoadedBlockEntity(world, masterPos);
        if (!(masterEntity instanceof MFMasterMultiBlockEntity master)) return new ArrayList<>();

        Map<GuiTabKey, MFGuiTab> collectedTabs = new HashMap<>();
        for (BlockPos memberPos : master.getBlockMembers()) {

            BlockEntity member = getLoadedBlockEntity(world, memberPos);
            if (!(member instanceof IMFGuiProvider provider)) continue;

            List<MFGuiDescriptor> descriptors = provider.getGuiDescriptors();
            if (descriptors == null || descriptors.isEmpty()) continue;

            for (MFGuiDescriptor descriptor : descriptors) {

                if (descriptor == null) continue;

                MFGuiTab tab = new MFGuiTab(memberPos, descriptor);
                GuiTabKey key = new GuiTabKey(memberPos, descriptor.id());
                collectedTabs.putIfAbsent(key, tab);
            }
        }

        List<MFGuiTab> result = new ArrayList<>(collectedTabs.values());
        result.sort(Comparator.comparingInt(
                (MFGuiTab tab) -> tab.descriptor().order())
                        .thenComparing(MFGuiTab::pos)
                        .thenComparing(tab -> tab.descriptor().id().toString())
        );

        return result;
    }

    /**
     * Collects EnergyStorage GUI data from all multiblock members
     * <br>
     * 全てのマルチブロック構成要素からEnergyStorageのGUIデータを収集する。
     *
     * @param world server level
     *              <br> サーバーレベル
     * @return collected EnergyStorage GUI data
     * <br> 収集したEnergyStorage GUI データ
     */
    private Map<BlockPos, MFEnergyStorageGuiData> collectEnergyStorageData(ServerLevel world) {

        Map<BlockPos, MFEnergyStorageGuiData> result = new HashMap<>();
        BlockEntity masterEntity = getLoadedBlockEntity(world, masterPos);
        if (!(masterEntity instanceof MFMasterMultiBlockEntity master)) return result;

        for (BlockPos memberPos : master.getBlockMembers()) {

            BlockEntity member = getLoadedBlockEntity(world, memberPos);
            if (!(member instanceof IMFEnergyStorageGuiProvider provider)) continue;

            MFEnergyStorageGuiData data = provider.getEnergyStorageGuiData();
            if (data != null) result.put(memberPos.immutable(), data);

        }

        return result;
    }

    /**
     * Collects Tank GUI data from all multiblock members.
     * <br>
     * すべてのマルチブロック構成要素からTank GUIデータを収集する。
     *
     * @param world server level
     *              <br> サーバーレベル
     * @return collected Tank GUI data
     * <br> 収集したTank GUIデータ
     */
    private Map<BlockPos, MFTankGroupGuiData> collectTankData(ServerLevel world) {

        Map<BlockPos, MFTankGroupGuiData> result = new HashMap<>();
        BlockEntity masterEntity = getLoadedBlockEntity(world, masterPos);
        if (!(masterEntity instanceof MFMasterMultiBlockEntity master)) return result;

        for (BlockPos memberPos : master.getBlockMembers()) {

            BlockEntity member = getLoadedBlockEntity(world, memberPos);
            if (!(member instanceof IMFTankGuiProvider provider)) continue;

            MFTankGroupGuiData data = provider.getTankGuiData();
            if (data != null) result.put(memberPos.immutable(), data);
        }

        return result;
    }

    /**
     * マルチブロックに所属するGUI Member情報を収集する。
     *
     * @param world 対象ワールド
     * @return 収集したGUI Member一覧
     */
    private List<MFGuiMember> collectGuiMembers(ServerLevel world) {

        List<MFGuiMember> members = new ArrayList<>();
        BlockEntity masterEntity = world.getBlockEntity(masterPos);
        if (!(masterEntity instanceof MFMasterMultiBlockEntity master)) return members;

        for (BlockPos memberPos : master.getBlockMembers()) {

            BlockEntity blockEntity = getLoadedBlockEntity(world, memberPos);
            if (!(blockEntity instanceof IMFGuiMemberProvider provider)) continue;

            MFGuiMember member = provider.getGuiMember();
            if (member == null) continue;
            if (!member.pos().equals(memberPos)) continue;

            boolean duplicate = members.stream().anyMatch(existing -> existing.hasSameIdentity(member));
            if (!duplicate) members.add(member);
        }

        members.sort(Comparator.comparingInt(MFGuiMember::order).thenComparing(MFGuiMember::pos));
        return members;
    }

    /**
     * Gets a BlockEntity without loading an unloaded chunk.
     * <br>
     * 現在読み込まれているチャンクのBlockPosであるならBlockEntityを取得する。
     *
     * @param world target world
     *              <br> 目標のワールドレベル
     * @param pos target position
     *                  <br> 取得すつBlockEntityの座標
     * @return BlockEntity, or null if unavailable
     * <br> BockEntity、Posがロードされていない場合はnull
     */
    private BlockEntity getLoadedBlockEntity(ServerLevel world, BlockPos pos) {

        //noinspection deprecation
        if (!world.hasChunkAt(pos)) return null;
        return world.getBlockEntity(pos);
    }

    /**
     * Called when the GUI tab list changes.
     * <br>
     * GUIのタブリストが変更されたときに呼び出される。
     *
     * <p>
     *    Override this method to synchronize the update list
     *    with the client.
     *    <br>
     *    このメソッドをオーバーライドして、更新リストをクライアントと同期させる。
     * </p>
     *
     */
    protected void onTabChanged(List<MFGuiTab> newTabs) {

        if (!(player instanceof ServerPlayer serverPlayer)) return;
        MFNetwork.sendGuiSync(serverPlayer, new MFGuiSyncPacket(containerId, newTabs, guiMembers));
    }

    /**
     * Synchronized EnergyStorage GUI data with the client.
     * <br>
     * EnergyStorage GUIデータをクライアントと同期する。
     *
     * @param player target player
     *               <br> 同期対象プレイヤー
     */
    private void syncEnergyStorageData(ServerPlayer player) {

        Map<BlockPos, MFEnergyStorageGuiData> data = collectEnergyStorageData(player.serverLevel());
        List<MFEnergyStorageSyncPacket.EnergyEntry> entries = new ArrayList<>();

        for (Map.Entry<BlockPos, MFEnergyStorageGuiData> entry : data.entrySet()) {
            entries.add(new MFEnergyStorageSyncPacket.EnergyEntry(entry.getKey(), entry.getValue()));
        }

        MFNetwork.sendEnergyStorageSync(player, new MFEnergyStorageSyncPacket(containerId, entries));
    }

    /**
     * Synchronizes Tank GUI data with the client.
     * <br>
     * Tank GUIデータをクライアントと同期する。
     *
     * @param player target player
     *               <br> 同期対象プレイヤー
     */
    private void syncTankData(ServerPlayer player) {

        Map<BlockPos, MFTankGroupGuiData> data = collectTankData(player.serverLevel());
        List<MFTankSyncPacket.TankEntry> entries = new ArrayList<>();

        for (Map.Entry<BlockPos, MFTankGroupGuiData> entry : data.entrySet()) {
            entries.add(new MFTankSyncPacket.TankEntry(entry.getKey(), entry.getValue()));
        }

        MFNetwork.sendTankSync(player, new MFTankSyncPacket(containerId, entries));
    }

    @Override
    public void broadcastChanges() {
        super.broadcastChanges();

        if (!(player instanceof ServerPlayer serverPlayer)) return;
        if (serverPlayer.containerMenu != this) return;
        if (initSyncPending) {

            initSyncPending = false;
            refreshTabs(serverPlayer.serverLevel());
            refreshGuiMembers(serverPlayer.serverLevel());
            syncEnergyStorageData(serverPlayer);
            syncTankData(serverPlayer);
            return;
        }

        refreshTimer++;
        if (refreshTimer >= TAB_REFRESH_INTERVAL) {

            refreshTimer = 0;
            refreshTabs(serverPlayer.serverLevel());
            refreshGuiMembers(serverPlayer.serverLevel());
            syncEnergyStorageData(serverPlayer);
            syncTankData(serverPlayer);
        }
    }

    /**
     * Gets synchronized energy storage data for a GUI tab.
     * <br>
     * GUIタブ向けに、同期されたエネルギー貯蔵データを取得する。
     *
     * @param tab target GUI tab
     *            <br> 対象のGUIタブ
     * @return energy storage data, or null if unavailable
     * <br> EnergyStorageデータ、利用できない場合はnull
     */
    @Nullable
    public MFEnergyStorageGuiData getEnergyStorageData(MFGuiTab tab) {
        if (tab == null) return null;
        return energyStorageData.get(tab.pos());
    }

    /**
     * Gets synchronized Tank GUI data for a GUI tab.
     * <br>
     * GUIタブ向けに、同期されたTank GUIデータを取得する。
     *
     * @param tab target GUI tab
     *            <br> 対象のGUIタブ
     * @return Tank GUI data, or null if unavailable
     *         <br> Tank GUIデータ、利用できない場合はnull
     */
    @Nullable
    public MFTankGroupGuiData getTankData(MFGuiTab tab) {
        if (tab == null) return null;
        return tankData.get(tab.pos());
    }

    /**
     * 現在同期されているGUI Member一覧を取得する。
     *
     * @return GUI Member一覧
     */
    public List<MFGuiMember> getGuiMembers() {
        return List.copyOf(guiMembers);
    }

    /**
     * Replaces synchronized energy storage data.
     * <br>
     * 同期されたエネルギー貯蔵データを置き換える。
     *
     * @param pos BlockEntity position
     *            <br> BlockEntityのPosition
     * @param data energy storage data
     *             <br> EnergyStorageのデータ
     */
    public void setEnergyStorageData(BlockPos pos, MFEnergyStorageGuiData data) {
        if (data == null) {
            energyStorageData.remove(pos);
            return;
        }

        energyStorageData.put(pos.immutable(), data);
    }

    /**
     * Replaces synchronized Tank GUI data.
     * <br>
     * 同期されたTank GUIデータを置き換える。
     *
     * @param pos BlockEntity position
     *            <br> BlockEntityのPosition
     * @param data Tank GUI data
     *             <br> Tank GUIデータ
     */
    public void setTankData(BlockPos pos, MFTankGroupGuiData data) {
        if (data == null) {
            tankData.remove(pos);
            return;
        }

        tankData.put(pos.immutable(), data);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int p_38942_) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {

        Level world = player.level();
        //noinspection deprecation
        if (!world.hasChunkAt(masterPos)) return false;

        BlockEntity master = world.getBlockEntity(masterPos);
        if (!(master instanceof  MFMasterMultiBlockEntity)) return false;

        double distance = player.distanceToSqr(
                masterPos.getX() + 0.5,
                masterPos.getY() + 0.5,
                masterPos.getZ() + 0.5
        );
        return distance < 64.0D;
    }

    private record GuiTabKey(
            BlockPos pos,
            ResourceLocation guiId
    ){
        private GuiTabKey {
            Objects.requireNonNull(pos);
            Objects.requireNonNull(guiId);

            pos = pos.immutable();
        }
    }
}

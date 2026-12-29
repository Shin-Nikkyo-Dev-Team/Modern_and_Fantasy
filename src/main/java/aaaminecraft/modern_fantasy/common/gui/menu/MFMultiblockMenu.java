/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.gui.menu;

import aaaminecraft.modern_fantasy.common.blocks.parent.MFMasterMultiBlockEntity;
import aaaminecraft.modern_fantasy.common.gui.core.IMFGuiProvider;
import aaaminecraft.modern_fantasy.common.gui.core.MFGuiDescriptor;
import aaaminecraft.modern_fantasy.common.gui.core.MFGuiTab;
import aaaminecraft.modern_fantasy.common.network.MFNetwork;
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
    private int refreshTimer = 0;
    private boolean initSyncPending = true;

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
     * </p>
     * <p>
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
     * Refreshes the GUI tab list from the multiblock members.
     * マルチブロックの構成要素から、GUIのタブリストを更新する。
     *
     * @param world server level
     *             <br> サーバーレベル
     * @return true if the tab list has changed
     * <br> タブリストが変更された場合は true
     */
    public boolean refreshTabs(ServerLevel world){

        List<MFGuiTab> newTab = collectTabs(world);
        if (tabs.equals(newTab)) return false;

        tabs = newTab;
        onTabChanged(getTabs());
        return true;

    }

    /**
     * Collects GUI tabs from all multiblock members.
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
     * Gets a BlockEntity without loading an unloaded chunk.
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
     * GUIのタブリストが変更されたときに呼び出される。
     *
     * <p>
     * Override this method to synchronize the update list
     * with the client.
     * </p>
     * 　<p>
     * このメソッドをオーバーライドして、更新リストをクライアントと同期させる。
     * 　</p>
     *
     */
    protected void onTabChanged(List<MFGuiTab> newTabs) {

        if (!(player instanceof ServerPlayer serverPlayer)) return;
        MFNetwork.sendGuiSync(serverPlayer, new MFGuiSyncPacket(containerId, newTabs));
    }

    @Override
    public void broadcastChanges() {
        super.broadcastChanges();

        if (!(player instanceof ServerPlayer serverPlayer)) return;
        if (serverPlayer.containerMenu != this) return;
        if (initSyncPending) {

            initSyncPending = false;
            refreshTabs(serverPlayer.serverLevel());
            return;
        }

        refreshTimer++;
        if (refreshTimer >= TAB_REFRESH_INTERVAL) {

            refreshTimer = 0;
            refreshTabs(serverPlayer.serverLevel());
        }
    }



    @Override
    public ItemStack quickMoveStack(Player player, int p_38942_) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {

        Level world = player.level();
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

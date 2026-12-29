/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.logics.multiblock;

import aaaminecraft.modern_fantasy.common.blocks.parent.MFMasterMultiBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Modern and Fantasyの全マルチブロックの構築・解除を行うロジッククラス。
 * マルチブロックを登録する際にはクラスにこのインターフェースを実装しなくてはいけない。
 * @author Yuyuto - 10.12.2026
 */
public class MultiBlockHandler {

    private static final Map<ServerLevel, Map<BlockPos, BlockPos>> MEMBER_TO_MASTER = new WeakHashMap<>();
    private static final Map<ServerLevel, Map<ChunkPos, Set<BlockPos>>> CHUNK_TO_MASTERS = new WeakHashMap<>();
    private static final Map<ServerLevel, Set<BlockPos>> RELOAD_QUEUE = new WeakHashMap<>();

    public interface IMFMultiBlock {

        /**
         * マルチブロックのIDを取得する
         * @return マルチブロックのリソースID
         */
        @Nullable
        ResourceLocation getMultiBlockId();

        /**
         * マルチブロックを構築するときの処理。
         *
         * @param world    Minecraftのディメンション。
         * @return 正常に作られたならtrue
         */
        boolean assembleMultiBlock(ServerLevel world);

        /**
         * マルチブロック構造の解体と機能の停止。
         */
        void disassemble();
    }
    
    @SuppressWarnings("BooleanMethodIsAlwaysInverted")
    public static boolean registerMember(ServerLevel world, BlockPos pos, List<BlockPos> members){
        Map<BlockPos, BlockPos> index = MEMBER_TO_MASTER.get(world);

        if (index != null) {
            for (BlockPos memberPos : members) {
                BlockPos registeredMaster = index.get(memberPos);
                if (registeredMaster != null && !registeredMaster.equals(pos)) return false;
            }
        }
        index = MEMBER_TO_MASTER.computeIfAbsent(world, key -> new HashMap<>());
        Map<ChunkPos, Set<BlockPos>> chunkIndex = CHUNK_TO_MASTERS.computeIfAbsent(world, key -> new HashMap<>());
        chunkIndex.computeIfAbsent(new ChunkPos(pos), key -> new HashSet<>()).add(pos.immutable());

        for (BlockPos memberPos : members){
            index.put(memberPos.immutable(), pos.immutable());
            chunkIndex.computeIfAbsent(new ChunkPos(memberPos), key -> new HashSet<>()).add(pos.immutable());
        }

        return true;
    }

    public static void unregisterMember(ServerLevel world, BlockPos pos, List<BlockPos> members){
        Map<BlockPos, BlockPos> index = MEMBER_TO_MASTER.get(world);
        Map<ChunkPos, Set<BlockPos>> chunkIndex = CHUNK_TO_MASTERS.get(world);

        if (index != null){
            for (BlockPos memberPos : members){
                if (pos.equals(index.get(memberPos))) index.remove(memberPos);
            }

            if (index.isEmpty()) MEMBER_TO_MASTER.remove(world);
        }

        if (chunkIndex != null){
            removeMasterFromChunkIndex(chunkIndex, new ChunkPos(pos), pos);
            for (BlockPos memberPos : members){
                removeMasterFromChunkIndex(chunkIndex, new ChunkPos(memberPos), pos);
            }

            if (chunkIndex.isEmpty()) CHUNK_TO_MASTERS.remove(world);
        }
    }

    private static void removeMasterFromChunkIndex(Map<ChunkPos, Set<BlockPos>> chunkIndex, ChunkPos pos, BlockPos masterPos){
        Set<BlockPos> masters = chunkIndex.get(pos);
        if (masters == null) return;

        masters.remove(masterPos);
        if (masters.isEmpty()) chunkIndex.remove(pos);
    }

    public static boolean tryAssemble(ServerLevel world, BlockPos pos) {

        BlockEntity be = world.getBlockEntity(pos);
        if (!(be instanceof IMFMultiBlock multiBlock)) return false;
        return multiBlock.assembleMultiBlock(world);
    }
    
    public static void onMemberRemoved(ServerLevel world, BlockPos pos){
        Map<BlockPos, BlockPos> index = MEMBER_TO_MASTER.get(world);
        if (index == null) return;

        BlockPos masterPos = index.get(pos);
        if (masterPos == null) return;

        BlockEntity entity = world.getBlockEntity(masterPos);
        if (entity instanceof MFMasterMultiBlockEntity master){
            master.disassemble();
        } else {
            index.remove(pos);
        }
    }

    public static void queueMasterForValidation(ServerLevel world, BlockPos pos) {
        RELOAD_QUEUE.computeIfAbsent(world, key -> new HashSet<>()).add(pos.immutable());
    }

    public static void onChunkLoaded(ServerLevel world, ChunkPos pos){
        Map<ChunkPos, Set<BlockPos>> index = CHUNK_TO_MASTERS.get(world);
        if (index == null) return;

        Set<BlockPos> masters = index.get(pos);
        if (masters == null) return;

        Set<BlockPos> queue = RELOAD_QUEUE.computeIfAbsent(world, key -> new HashSet<>());
        queue.addAll(masters);
    }

    public static void processReloadQueue(MinecraftServer server) {

        for (ServerLevel world : server.getAllLevels()) {
            Set<BlockPos> queue = RELOAD_QUEUE.get(world);
            if (queue == null || queue.isEmpty()) continue;

            Set<BlockPos> processQueue = new HashSet<>(queue);
            queue.clear();
            for (BlockPos pos : processQueue) {

                BlockEntity entity = world.getBlockEntity(pos);
                if (entity instanceof MFMasterMultiBlockEntity master) master.reloadAsMultiBlocks(world);
            }

            if (queue.isEmpty()) RELOAD_QUEUE.remove(world);
        }
    }

    @Nullable
    public static MFMasterMultiBlockEntity getMaster(ServerLevel world, BlockPos memberPos){

        Map<BlockPos, BlockPos> index = MEMBER_TO_MASTER.get(world);
        if (index == null) return null;

        BlockPos masterPos = index.get(memberPos);
        if (masterPos == null) return null;
        //noinspection deprecation
        if (!world.hasChunkAt(masterPos)) return null;

        BlockEntity be = world.getBlockEntity(masterPos);
        if (!(be instanceof MFMasterMultiBlockEntity master)) return null;
        if (!master.canOperate()) return null;

        return master;
    }
}

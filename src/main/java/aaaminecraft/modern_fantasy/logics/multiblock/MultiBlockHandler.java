package aaaminecraft.modern_fantasy.logics.multiblock;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author Yuyuto - 10.12.2026
 * <br>
 * Modern and Fantasyの全マルチブロックの構築・解除を行うロジッククラス。
 * マルチブロックを登録する際にはクラスにこのインターフェースを実装しなくてはいけない。
 */
public class MultiBlockHandler {

    public interface IMFMultiBlock {

        /**
         * マルチブロックのIDを取得する
         * @return マルチブロックのリソースID
         */
        ResourceLocation getMultiBlockId();

        /**
         * マルチブロックを構築するときの処理。
         * @param world Minecraftのディメンション。
         * @param startPos 構築処理の開始位置を示すBlockPosクラス
         * @param dir 向き
         * @return 正常に作られたならtrue
         */
        boolean createStructure(Level world, BlockPos startPos, Direction dir);

        default Block getBlock(){
            return Blocks.AIR;
        }
    }

    /**
     * マルチブロックの定義Jsonを読み取り、Javaで使えるRecordクラスに情報を変換する
     *
     * @param world サーバーのワールドインスタンス
     * @param id マルチブロックID
     * @return MultiBlockStructure
     * @see MultiBlockStructure
     * @see MultiBlockLayer
     */
    public MultiBlockStructure readStructure(ServerLevel world, ResourceLocation id){

        MinecraftServer server = world.getServer();
        ResourceManager manager = server.getResourceManager();

        try (Reader reader = manager.openAsReader(id)) {
            Gson gson = new Gson();

            JsonObject json = gson.fromJson(reader, JsonObject.class);
            JsonObject legend = json.getAsJsonObject("legend");
            Map<String, String> blockMap = new HashMap<>();

            for (Map.Entry<String, JsonElement> entry : legend.entrySet()){

                String symbol = entry.getKey();
                String blockId = entry.getValue().getAsString();
                ResourceLocation location = ResourceLocation.tryParse(blockId);
                if (location == null){
                    throw new IllegalArgumentException("Invalid block ID format: " + blockId + " in " + id);
                }
                if (!BuiltInRegistries.BLOCK.containsKey(location)) {
                    throw new IllegalArgumentException("Unregistered or invalid ID: " + blockId);
                }
                blockMap.put(symbol, blockId);

            }

            JsonArray layers = json.getAsJsonArray("layers");
            List<MultiBlockLayer> structureLayer = new ArrayList<>();

            for (int i = 0; i < layers.size(); i++){

                JsonObject layer = layers.get(i).getAsJsonObject();

                int y = layer.get("y").getAsInt();
                JsonArray offset = layer.getAsJsonArray("offset");
                JsonArray pattern = layer.getAsJsonArray("pattern");

                int x = offset.get(0).getAsInt();
                int z = offset.get(1).getAsInt();
                List<String> blockLayout = new ArrayList<>();

                for (int n = 0; n < pattern.size(); n++){
                    String patternRow = pattern.get(n).getAsString();
                    for (int j = 0; j < patternRow.length(); j++){
                        char symbol = patternRow.charAt(j);
                        if (!(symbol == ' ') && !blockMap.containsKey(String.valueOf(symbol))){
                            throw new IllegalArgumentException("Unregistered multiblock symbol: " + symbol + " in " + id);
                        }
                    }
                    blockLayout.add(patternRow);
                }

                structureLayer.add(new MultiBlockLayer(y, x, z, blockLayout));
            }

            return new MultiBlockStructure(id, blockMap, structureLayer);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean checkStructure(
            ServerLevel world,
            MultiBlockStructure structure,
            BlockPos startPos,
            Direction direction
    ){
        for (MultiBlockLayer layer : structure.layers()) {
            for (int z = 0; z < layer.pattern().size(); z++){

                String patternRow = layer.pattern().get(z);
                for (int x = 0; x < patternRow.length(); x++){

                    BlockPos checkPos = transformPos(
                            startPos,
                            layer.offsetX() + x,
                            layer.y(),
                            layer.offsetZ() + z,
                            direction
                    );
                    char symbol = patternRow.charAt(x);
                    if (symbol == ' ') continue;
                    String expectedBlockId = structure.blockMap().get(String.valueOf(symbol));
                    Block actualBlock = world.getBlockState(checkPos).getBlock();

                    if (!BuiltInRegistries.BLOCK.getKey(actualBlock).toString().equals(expectedBlockId)) return false;
                }
            }
        }
        return true;
    }

    /**
     * Directionの向きに応じて座標の位置を相対的に求める。
     *
     * @param startPos 原点
     * @param x X方向にずらす量
     * @param y Y座標
     * @param z Z方向にずらす量
     * @param dir Direction(向き)
     * @return 相対変換したBlockPosクラス
     */
    private BlockPos transformPos(
            BlockPos startPos,
            int x,
            int y,
            int z,
            Direction dir
    ) {
        int dx = 0;
        int dz = 0;
        switch (dir) {
            case NORTH -> {
                dx = x;
                dz = z;
            }

            case SOUTH -> {
                dx = -x;
                dz = -z;
            }

            case EAST -> {
                dx = -z;
                dz = x;
            }

            case WEST -> {
                dx = z;
                dz = -x;
            }
        }

        return startPos.offset(dx, y, dz);
    }
}

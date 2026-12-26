package aaaminecraft.modern_fantasy.common.logics.multiblock;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;

import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/**
 * @author Yuyuto - 11.12.2026
 * <br>
 * マルチブロックのリソースを管理する。
 * キャッシュされたRecordクラスのパスはこちらが握る。
 */
public class MultiBlockResourceManager {

    private final Map<ResourceLocation, MultiBlockStructure> structureMap = new HashMap<>();
    private final Predicate<ResourceLocation> predicate = resourceLocation -> resourceLocation.getPath().endsWith(".json");

    public void loadStructure(ResourceManager manager) {
        Map<ResourceLocation, Resource> multiBlockResources = manager.listResources("multiblocks", predicate);
        structureMap.clear();
        for (ResourceLocation id : multiBlockResources.keySet()){
            structureMap.put(id, readStructure(manager, id));
        }
    }

    /**
     * マルチブロックの定義Jsonを読み取り、Javaで使えるRecordクラスに情報を変換する
     *
     * @param manager Forge側のリソースを読み込むクラス
     * @return MultiBlockStructure
     * @see MultiBlockStructure
     * @see MultiBlockStructure.MultiBlockLayer
     */
    public MultiBlockStructure readStructure(ResourceManager manager, ResourceLocation id){

        try (Reader reader = manager.openAsReader(id)) {
            Gson gson = new Gson();

            JsonObject json = gson.fromJson(reader, JsonObject.class);
            JsonObject legend = json.getAsJsonObject("legend");
            Map<String, String> blockMap = new HashMap<>();
            String masterBlockId = null;
            BlockPos masterPos = null;
            for (Map.Entry<String, JsonElement> entry : legend.entrySet()){

                String symbol = entry.getKey();
                String blockId = entry.getValue().getAsString();
                if (symbol.equals("M")) {
                    if (masterBlockId != null) throw new IllegalArgumentException("Multiple Master symbols found in" + id);
                    masterBlockId = blockId;
                }
                ResourceLocation location = ResourceLocation.tryParse(blockId);
                if (location == null){
                    throw new IllegalArgumentException("Invalid block ID format: " + blockId + " in " + id);
                }
                if (!BuiltInRegistries.BLOCK.containsKey(location)) {
                    throw new IllegalArgumentException("Unregistered or invalid ID: " + blockId);
                }
                blockMap.put(symbol, blockId);

            }

            if (masterBlockId == null) throw new IllegalArgumentException("Master symbol 'M' is missing in: " + id);
            JsonArray layers = json.getAsJsonArray("layers");
            List<MultiBlockStructure.MultiBlockLayer> structureLayer = new ArrayList<>();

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
                        if (symbol == 'M'){
                            if (masterPos != null) throw new IllegalArgumentException("There must be only one symbol designated as “Master” in the entire JSON file. We detected two or more “Master” symbols. Please remove one of them: " + id);
                            masterPos = new BlockPos(j + x, y, n + z);
                        }
                    }
                    blockLayout.add(patternRow);
                }

                structureLayer.add(new MultiBlockStructure.MultiBlockLayer(y, x, z, blockLayout));
            }

            return new MultiBlockStructure(id, masterBlockId, masterPos, blockMap, structureLayer);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public MultiBlockStructure getStructureMap(ResourceLocation id) {
        return structureMap.get(id);
    }

    public List<MultiBlockStructure> getStructuresForMaster(String masterBlockId) {
        List<MultiBlockStructure> structures = new ArrayList<>();

        for (MultiBlockStructure structure : structureMap.values()) {
            if (structure.masterBlockId().equals(masterBlockId)) structures.add(structure);
        }

        return structures;
    }
}

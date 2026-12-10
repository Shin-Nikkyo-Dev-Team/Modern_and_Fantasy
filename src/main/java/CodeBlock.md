# Code Assets Block
This section contains code assets that provide the most efficient methods for the various tasks required to create Minecraft mods.
If you still don't understand after reading the documentation, come here to select and use code assets that utilize the Minecraft API from the blocks tailored to your specific needs.

ONLY JAVA USER.

# JSON Read 
## 1.Load a JSON file
```java
// JSONファイルを読み込み、JsonObjectとして返す
public JsonObject readJsonObject(ResourceManager resourceManager, ResourceLocation id) throws IOException {

    // ファイルを読み込む
    try (Reader reader = resourceManager.openAsReader(id)) {

        // JSON文字列をJsonObjectに変換
        Gson gson = new Gson();
        JsonObject json = gson.fromJson(reader, JsonObject.class);

        return json;
    }
}
```

## 2.Reading Dynamic Symbols in JSON
target JSON ↓
```json
"legend": {
    "S": "minecraft:stone",
    "M": "modern_fantasy:primitive_furnace"
}
```
In Java code ↓
```java
for (Map.Entry<String, JsonElement> entry : legend.entrySet()) {

    String symbol = entry.getKey();
    String blockId = entry.getValue().getAsString();

}
```
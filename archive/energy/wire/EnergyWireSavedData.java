package aaaminecraft.modern_fantasy.common.logics.energy.wire;

import aaaminecraft.modern_fantasy.common.logics.energy.core.EnergyConnection;
import aaaminecraft.modern_fantasy.common.logics.energy.core.EnergyConnectionPoint;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.NotNull;

import java.util.*;

/**
 * @author Yuyuto - 22.12.2026
 *
 * ワイヤー情報をワールド単位で保持するクラス。
 */
public class EnergyWireSavedData extends SavedData {

    private static final String DATA_NAME = "MF_energy_wires";
    private static final String TAG_WIRES = "Wires";
    private static final String TAG_UUID = "UUID";
    private static final String TAG_START_POS = "StartPos";
    private static final String TAG_START_INDEX = "StartIndex";
    private static final String TAG_END_POS = "EndPos";
    private static final String TAG_END_INDEX = "EndIndex";
    private static final String TAG_TYPE = "Type";

    private final Map<UUID, EnergyWire> wires = new LinkedHashMap<>();

    public EnergyWireSavedData(){}

    public static SavedData get(ServerLevel world){
        return world.getDataStorage().computeIfAbsent(
                EnergyWireSavedData::load,
                EnergyWireSavedData::new,
                DATA_NAME
        );
    }

    public boolean addWire(EnergyWire wire){
        Objects.requireNonNull(wire);
        if (wires.containsKey(wire.uuid())) return false;

        for (EnergyWire existing : wires.values()){
            if (existing.connection().equals(wire.connection())) return false;
        }

        wires.put(wire.uuid(), wire);
        setDirty();

        return true;
    }

    public boolean removeWire(UUID uuid){
        if (wires.remove(uuid) == null) return false;

        setDirty();
        return true;
    }

    public EnergyWire getWire(UUID uuid){
        return wires.get(uuid);
    }

    public List<EnergyWire> getWireAt(EnergyConnectionPoint point){
        List<EnergyWire> result = new ArrayList<>();

        for (EnergyWire wire : wires.values()) {
            if (wire.connection().isEnd(point)) result.add(wire);
        }

        return Collections.unmodifiableList(result);
    }

    public Collection<EnergyWire> getAllWires(){
        return Collections.unmodifiableCollection(wires.values());
    }

    public boolean containsConnection(EnergyConnection connection) {

        for (EnergyWire wire : wires.values()){
            if (wire.connection().equals(connection)) return true;
        }
        return false;
    }

    @Override
    public @NotNull CompoundTag save(@NotNull CompoundTag tag) {
        ListTag wireList = new ListTag();

        for (EnergyWire wire : wires.values()){
            CompoundTag wireTag = new CompoundTag();
            EnergyConnection connection = wire.connection();

            wireTag.putUUID(TAG_UUID, wire.uuid());
            wireTag.putLong(TAG_START_POS, connection.endA().position().asLong());
            wireTag.putInt(TAG_START_INDEX, connection.endA().index());
            wireTag.putLong(TAG_END_POS, connection.endB().position().asLong());
            wireTag.putInt(TAG_END_INDEX, connection.endB().index());
            wireTag.putString(TAG_WIRES, wire.type().id().toString());
            wireList.add(wireTag);
        }

        tag.put(TAG_WIRES, wireList);
        return tag;
    }

    public static EnergyWireSavedData load(CompoundTag tag) {
        EnergyWireSavedData data = new EnergyWireSavedData();

        ListTag wireList = tag.getList(TAG_WIRES, Tag.TAG_COMPOUND);

        for (int i = 0; i < wireList.size(); i++) {
            CompoundTag wireTag = wireList.getCompound(i);

            try {
                if (!wireTag.hasUUID(TAG_UUID)) continue;

                UUID uuid = wireTag.getUUID(TAG_UUID);
                BlockPos startPos = BlockPos.of(wireTag.getLong(TAG_START_POS));
                int startIndex = wireTag.getInt(TAG_START_INDEX);
                BlockPos endPos = BlockPos.of(wireTag.getLong(TAG_END_POS));
                int endIndex = wireTag.getInt(TAG_END_INDEX);
                ResourceLocation typeId = ResourceLocation.tryParse(wireTag.getString(TAG_TYPE));

                if (typeId == null) continue;

                EnergyWireType type = EnergyWireParamField.getById(typeId);
                if (type == null) continue;
                EnergyConnectionPoint start = new EnergyConnectionPoint(startPos, startIndex);
                EnergyConnectionPoint end = new EnergyConnectionPoint(endPos, endIndex);
                EnergyConnection connection = new EnergyConnection(start, end);
                EnergyWire wire = new EnergyWire(uuid, connection, type);

                // 重複したUUIDは登録しない
                if (!data.wires.containsKey(uuid)) data.wires.put(uuid, wire);
            } catch (RuntimeException e) {
                throw new RuntimeException(e);
            }
        }

        return data;
    }
}

package aaaminecraft.modern_fantasy.logics.energy.wire;

import aaaminecraft.modern_fantasy.logics.energy.core.EnergyConnection;
import aaaminecraft.modern_fantasy.logics.energy.core.EnergyConnectionPoint;
import aaaminecraft.modern_fantasy.logics.energy.core.EnergyNetworkController;

import java.util.*;

/**
 * @author Yuyuto - 22.12.2026
 */
public class EnergyWireManager {

    private final EnergyNetworkController controller;
    private final Map<UUID, EnergyWire> wires = new HashMap<>();

    public EnergyWireManager(EnergyNetworkController controller){
        this.controller = controller;
    }

    /**
     * ワイヤーを接続する
     */
    public boolean addWire(EnergyConnectionPoint start, EnergyConnectionPoint end, EnergyWireType type){
        Objects.requireNonNull(start);
        Objects.requireNonNull(end);
        Objects.requireNonNull(type);

        EnergyConnection connection = new EnergyConnection(start, end);

        // 接続距離を計算
        double distance = Math.sqrt(start.position().distSqr(end.position()));
        if (distance > type.maxLength()) return false;

        // 接続の重複を防止
        for (EnergyWire wire : wires.values()){
            if (wire.connection().equals(connection)) return false;
        }

        // ポート登録を確認して接続
        controller.connect(connection);
        EnergyWire wire = new EnergyWire(UUID.randomUUID(), connection, type);
        wires.put(wire.uuid(), wire);

        return true;
    }

    /**
     * ワイヤーを切断する
     */
    public boolean removeWire(UUID uuid){
        EnergyWire wire = wires.get(uuid);

        if (wire == null) return false;
        if (!controller.disconnect(wire.connection())) return false;

        wires.remove(uuid);
        return true;
    }

    /**
     * 指定ポートに接続されているワイヤーを取得する。
     */
    public List<EnergyWire> getWireAt(EnergyConnectionPoint point){
        List<EnergyWire> wireList = new ArrayList<>();

        for (EnergyWire wire : wires.values()){
            if (wire.connection().isEnd(point)) wireList.add(wire);
        }

        return Collections.unmodifiableList(wireList);
    }

    /**
     * 全ワイヤーを取得する
     */
    public Collection<EnergyWire> getAllWires() {
        return Collections.unmodifiableCollection(wires.values());
    }

    /**
     * 指定ポートに接続されたワイヤーを全て切断する
     */
    public void removeWireAt(EnergyConnectionPoint point){
        List<UUID> targets = new ArrayList<>();

        for (EnergyWire wire : wires.values()) {
            if (wire.connection().isEnd(point)) targets.add(wire.uuid());
        }

        for (UUID id : targets){
            removeWire(id);
        }
    }
}

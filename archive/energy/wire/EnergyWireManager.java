package aaaminecraft.modern_fantasy.common.logics.energy.wire;

import aaaminecraft.modern_fantasy.common.logics.energy.core.*;

import java.util.*;

/**
 * @author Yuyuto - 22.12.2026
 */
public class EnergyWireManager {

    private final EnergyNetworkController controller;
    private final EnergyWireSavedData data;

    public EnergyWireManager(EnergyNetworkController controller, EnergyWireSavedData data){
        this.controller = Objects.requireNonNull(controller);
        this.data = Objects.requireNonNull(data);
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
        if (data.containsConnection(connection)) return false;

        // ポート登録を確認して接続
        EnergyWire wire = new EnergyWire(UUID.randomUUID(), connection, type);

        // ワイヤー情報を生成し、ネットワークへ接続。そのまま保存データへ登録。
        controller.connect(connection);
        if (!data.addWire(wire)){
            controller.disconnect(connection);
            return false;
        }

        return true;
    }

    /**
     * ワイヤーを切断する
     */
    public boolean removeWire(UUID uuid){
        EnergyWire wire = data.getWire(uuid);
        if (wire == null) return false;

        EnergyConnection connection = wire.connection();
        EnergyNetwork network = controller.getNetworkManager().getNetworkAt(connection.endA());

        if (network != null && network.containsConnection(connection)) controller.disconnect(connection);

        return data.removeWire(uuid);
    }

    /**
     * 指定ポートに接続されているワイヤーを取得する。
     */
    public List<EnergyWire> getWireAt(EnergyConnectionPoint point){
        return data.getWireAt(point);
    }

    /**
     * 全ワイヤーを取得する
     */
    public Collection<EnergyWire> getAllWires(){
        return data.getAllWires();
    }

    /**
     * 指定ポートに接続されたワイヤーを全て切断する
     */
    public int removeWireAt(EnergyConnectionPoint point){
        List<UUID> targets = new ArrayList<>();

        for (EnergyWire wire : data.getWireAt(point)) {
            targets.add(wire.uuid());
        }

        int removeCount = 0;
        for (UUID id : targets){
            if (removeWire(id)) removeCount++;
        }

        return removeCount;
    }

    public void registerBlock(EnergyPortAccess access){
        controller.registerBlock(access);

        for (EnergyPort port : access.getEnergyPortManager().getAll()){
            List<EnergyWire> connectedWires = data.getWireAt(port.point());
            for (EnergyWire wire : connectedWires){
                restoreWire(wire);
            }
        }
    }

    private void restoreWire(EnergyWire wire){
        EnergyConnection connection = wire.connection();

        if (!controller.getPortRegistry().contains(connection.endA())) return;
        if (!controller.getPortRegistry().contains(connection.endB())) return;

        EnergyNetwork network = controller.getNetworkManager().getNetworkAt(connection.endA());
        if (network != null && network.containsConnection(connection)) return;

        controller.connect(connection);
    }

    public EnergyWireSavedData getData() {
        return data;
    }
}

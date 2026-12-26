package aaaminecraft.modern_fantasy.common.logics.energy.wire;

import aaaminecraft.modern_fantasy.common.logics.energy.core.EnergyConnection;

import java.util.Objects;
import java.util.UUID;

/**
 * @author Yuyuto - 22.12.2026
 * <br>
 * ワイヤー1本を表現するデータ。
 */
public record EnergyWire(UUID uuid, EnergyConnection connection, EnergyWireType type) {

    public EnergyWire {
        Objects.requireNonNull(uuid, "Wire ID cannot be null.");
        Objects.requireNonNull(connection, "Connection cannot be null.");
        Objects.requireNonNull(type, "Wire type cannot be null.");
    }
}

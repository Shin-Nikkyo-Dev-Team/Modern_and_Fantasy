/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.logics.energy;

import aaaminecraft.modern_fantasy.common.logics.energy.config.EnergyPortConfig;
import net.minecraft.core.Direction;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

public final class EnergyPort {

    private final Map<Direction, EnergyPortConfig> config;

    /**
     * 全方向を未接続状態で初期化する。
     */
    public EnergyPort() {
        config = new EnumMap<>(Direction.class);

        for (Direction dir : Direction.values()){
            config.put(dir, EnergyPortConfig.none());
        }
    }

    public EnergyPort(EnergyPortConfig north, EnergyPortConfig south, EnergyPortConfig east, EnergyPortConfig west, EnergyPortConfig up, EnergyPortConfig down){

        this();
        config.put(Direction.NORTH, north);
        config.put(Direction.SOUTH, south);
        config.put(Direction.EAST, east);
        config.put(Direction.WEST, west);
        config.put(Direction.UP, up);
        config.put(Direction.DOWN, down);
    }

    public void setDirectionConfig(Direction dir, EnergyPortConfig config){
        Objects.requireNonNull(dir, "[MF-ENERGY-002] 'direction' cannot be null. If this error occurs during gameplay, please contact the developers of 'Modern and Fantasy' or the developer of this add-on.");
        Objects.requireNonNull(config, "[MF-ENERGY-003] 'config' cannot be null. If this error occurs during gameplay, please contact the developers of 'Modern and Fantasy' or the developer of this add-on.");

        this.config.put(dir, config);
    }

    public boolean canInput(Direction dir){
        EnergyPortConfig portConfig = getDirectionConfig(dir);
        return portConfig != null && portConfig.allowInput();
    }

    public boolean canOutput(Direction dir){
        EnergyPortConfig portConfig = getDirectionConfig(dir);
        return portConfig != null && portConfig.allowOutput();
    }

    public boolean isConnected(Direction dir){
        EnergyPortConfig portConfig = getDirectionConfig(dir);
        return portConfig != null && portConfig.isConnected();
    }

    public EnergyPortConfig getDirectionConfig(Direction direction){
        if (direction == null) return null;
        return config.get(direction);
    }
}

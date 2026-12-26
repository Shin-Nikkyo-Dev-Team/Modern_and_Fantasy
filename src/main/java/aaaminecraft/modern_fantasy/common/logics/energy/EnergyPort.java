package aaaminecraft.modern_fantasy.common.logics.energy;

import aaaminecraft.modern_fantasy.common.logics.energy.config.EnergyPortConfig;
import net.minecraft.core.Direction;

import java.util.EnumMap;
import java.util.Map;

public final class EnergyPort {

    private final Map<Direction, EnergyPortConfig> config;

    public EnergyPort(EnergyPortConfig north, EnergyPortConfig south, EnergyPortConfig east, EnergyPortConfig west, EnergyPortConfig up, EnergyPortConfig down){
        config = new EnumMap<>(Direction.class);

        config.put(Direction.NORTH, north);
        config.put(Direction.SOUTH, south);
        config.put(Direction.EAST, east);
        config.put(Direction.WEST, west);
        config.put(Direction.UP, up);
        config.put(Direction.DOWN, down);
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

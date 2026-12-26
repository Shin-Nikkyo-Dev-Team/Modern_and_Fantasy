package aaaminecraft.modern_fantasy.common.logics.energy.wire;

import aaaminecraft.modern_fantasy.MainEntrance;
import net.minecraft.resources.ResourceLocation;

import java.util.Map;

/**
 * @author Yuyuto - 22.12.2026
 * <br>
 * ワイヤーの各パラメータの定数フィールドクラス。このクラスの数字を変更することでチューニングができる。
 */
public final class EnergyWireParamField {

    private EnergyWireParamField(){}

    public static final int COPPER_MAX_LENGTH = 16;
    public static final int ELECTRUM_MAX_LENGTH = 32;
    public static final int STEEL_MAX_LENGTH = 64;

    public static final EnergyWireType COPPER = new EnergyWireType(
            new ResourceLocation(MainEntrance.MODID, "copper"),
            COPPER_MAX_LENGTH
    );

    public static final EnergyWireType ELECTRUM = new EnergyWireType(
            new ResourceLocation(MainEntrance.MODID, "electrum"),
            ELECTRUM_MAX_LENGTH
    );

    public static final EnergyWireType STEEL = new EnergyWireType(
            new ResourceLocation(MainEntrance.MODID, "steel"),
            STEEL_MAX_LENGTH
    );

    public static final Map<ResourceLocation, EnergyWireType> TYPES =
            Map.of(
                    COPPER.id(), COPPER,
                    ELECTRUM.id(), ELECTRUM,
                    STEEL.id(), STEEL
            );

    public static EnergyWireType getById(ResourceLocation id){
        return TYPES.get(id);
    }
}

/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.logics.thermal;

/**
 * 火力燃焼器が提供する機能。
 * 外部から燃焼器を操作する場合に使用する。
 */
public interface IThermalBurner {

    /**
     * 現在供給可能な熱量を取得する。
     * @return 供給可能な熱量
     */
    int getAvailableHeat();

    /**
     * 指定量の熱を出力する。
     * @param amount 受け取りを要求する熱量
     * @return 実際に取得した熱量
     */
    int extractHeat(int amount);

    /**
     * 現在燃焼しているか確認する。
     */
    boolean isBurning();
}

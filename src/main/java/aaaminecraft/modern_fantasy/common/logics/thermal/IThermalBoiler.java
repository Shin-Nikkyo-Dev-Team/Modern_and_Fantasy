/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.logics.thermal;

/**
 * 火力ボイラーが提供する機能。
 * 外部からボイラーを操作する場合に使用する。
 */
public interface IThermalBoiler {

    /**
     * 熱量を受け取る
     * @param amount 受け取りを要求する熱量
     * @return 実際に取得した熱量
     */
    int receiveHeat(int amount);

    /**
     * 水と熱を消費して蒸気を生成する。
     *
     * @param requestedAmount 生成を要求する蒸気量(mB)
     * @return 実際に生成した蒸気量(mB)
     */
    int generatorSteam(int requestedAmount);
}

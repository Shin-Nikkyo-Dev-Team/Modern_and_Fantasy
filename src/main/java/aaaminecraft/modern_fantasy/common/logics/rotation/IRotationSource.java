/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.logics.rotation;

/**
 * タービンbブロックが提供する機能。
 * 外部から各タービンを操作する場合に使用する。
 */
public interface IRotationSource {

    /**
     * 蒸気や水力などのエネルギーを消費して回転動力を生成する。
     * @return 実際に成功した回転動力量
     */
    int generatorRotation();

    /**
     * 現在貯蔵されている回転動力を取得する。
     * @return 貯蔵回転動力量
     */
    int getStoredRotation();

    /**
     * 回転動力を取り出す
     * @param amount 取り出しを要求する量
     * @return 実際に取り出した量
     */
    int extractRotation(int amount);
}

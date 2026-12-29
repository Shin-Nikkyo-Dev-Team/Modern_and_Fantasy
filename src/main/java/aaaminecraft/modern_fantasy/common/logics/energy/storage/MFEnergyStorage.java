/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.logics.energy.storage;

import net.minecraftforge.energy.IEnergyStorage;

import java.util.Objects;

public class MFEnergyStorage implements IEnergyStorage {

    private final MFEnergyStorageConfig config;
    private int energyStored;

    public MFEnergyStorage(MFEnergyStorageConfig config){
        this.config = Objects.requireNonNull(config, "[MF-ENERGYSTORAGE-004] Energy storage config cannot be null. If this error occurs during gameplay, please contact the developers of \"Modern and Fantasy\" or the developer of this add-on.");
        this.energyStored = 0;
    }

    /**
     * Adds energy to the storage. Returns quantity of energy that was accepted.
     * <br>
     * ストレージにエネルギーを追加し、受け入れたエネルギー量を返す。
     *
     * @param maxReceive Maximum amount of energy to be inserted.　<br>
     *                   投入されるエネルギーの最大量。
     * @param simulate   If TRUE, the insertion will only be simulated. <br>　
     *                   Trueの場合、挿入はシミュレーションのみで行われる。つまり実際は入れられない。
     * @return Amount of energy that was (or would have been, if simulated) accepted by the storage.　
     * <br>ストレージによって受け入れられた（またはシミュレーションを行った場合には受け入れられたであろう）エネルギー量。
     */
    @Override
    public int receiveEnergy(int maxReceive, boolean simulate) {

        if (!config.canReceive()) return 0;
        if (maxReceive <= 0) return 0;

        int accepted = Math.min(config.maxEnergyStored() - energyStored, Math.min(maxReceive, config.maxReceive()));

        if (!simulate) energyStored += accepted;

        return accepted;
    }

    /**
     * Removes energy from the storage. Returns quantity of energy that was removed.
     * <br>
     * ストレージからエネルギーを取り出す。
     *
     * @param maxExtract Maximum amount of energy to be extracted.<br>取り出すエネルギーの最大量
     * @param simulate   If TRUE, the extraction will only be simulated. <br> trueの場合、挿入はシミュレーションのみで行われる。つまり実際は入れられない。
     * @return Amount of energy that was (or would have been, if simulated) extracted from the storage.
     * <br> ストレージから取り出された(またはシミュレーションを行った場合には取り出さたであろう)エネルギー量。
     */
    @Override
    public int extractEnergy(int maxExtract, boolean simulate) {

        if (!config.canExtract()) return 0;
        if (maxExtract <= 0) return 0;

        int extracted = Math.min(energyStored, Math.min(maxExtract, config.maxExtract()));

        if (!simulate) energyStored -= extracted;
        return extracted;
    }

    /**
     * Returns the amount of energy currently stored.
     * <br> 現在の蓄電量を取得する。
     */
    @Override
    public int getEnergyStored() {
        return energyStored;
    }

    /**
     * Returns the maximum amount of energy that can be stored.
     * 最大蓄積容量を取得する。
     */
    @Override
    public int getMaxEnergyStored() {
        return config.maxEnergyStored();
    }

    /**
     * Returns if this storage can have energy extracted.
     * If this is false, then any calls to extractEnergy will return 0.
     * <br> このストレージからエネルギーを搬出できるかどうか。falseの場合、extractEnergyの呼び出しは全て0を返す。
     */
    @Override
    public boolean canExtract() {
        return config.canExtract() && energyStored < config.maxEnergyStored() && config.maxReceive() > 0;
    }

    /**
     * Used to determine if this storage can receive energy.
     * If this is false, then any calls to receiveEnergy will return 0.
     * <br> このストレージからエネルギーを搬入できるかどうか。falseの場合、receiveEnergyの呼び出しは全て0を返す。
     */
    @Override
    public boolean canReceive() {
        return config.canReceive() && energyStored > 0 && config.maxExtract() > 0;
    }

    public void setEnergyStored(int energy) {
        this.energyStored = Math.max(0, Math.min(energy, config.maxEnergyStored()));
    }

    /**
     * Gets the maximum receiving energy per operation.
     */
    public int getMaxReceive() {
        return config.maxReceive();
    }

    /**
     * Gets the maximum extracting energy per operation.
     */
    public int getMaxExtract() {
        return config.maxExtract();
    }
}

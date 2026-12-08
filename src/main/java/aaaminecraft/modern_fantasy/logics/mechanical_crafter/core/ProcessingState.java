package aaaminecraft.modern_fantasy.logics.mechanical_crafter.core;

/**
 * 機械の処理状態
 */
public enum ProcessingState {

    /**
     * 待機中
     */
    IDLE,

    /**
     * 稼働中
     */
    RUNNING,

    /**
     * 停止中
     */
    STOPPING,

    /**
     * エラー
     */
    ERROR;

    public static ProcessingState fromId(int id){
        ProcessingState[] states = values();

        if (id < 0 || id >= states.length) return IDLE;
        return states[id];
    }
}

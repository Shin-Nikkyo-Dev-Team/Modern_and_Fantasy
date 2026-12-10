package aaaminecraft.modern_fantasy.logics.mechanical_crafter.core;

/**
 * 機械の処理状態
 */
public enum ProcessingState {

    /**
     * 待機中
     */
    IDLE(0),

    /**
     * 稼働中
     */
    RUNNING(1),

    /**
     * 停止中
     */
    STOPPING(2),

    /**
     * エラー
     */
    ERROR(3);

    private final int id;

    ProcessingState(int id){
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public static ProcessingState fromId(int id){
        for (ProcessingState state : values()) {
            if (state.id == id) return state;
        }

        return IDLE;
    }
}

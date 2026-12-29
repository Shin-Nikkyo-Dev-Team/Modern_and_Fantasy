/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.menus.gui.data;

import aaaminecraft.modern_fantasy.common.menus.gui.data.tank.MFTankGroupGuiData;

public interface IMFTankGuiProvider {

    /**
     * Gets all Tank information provided by this BlockEntity.
     * <br> このBlockEntityが提供するすべてのタンク情報を取得する。
     *
     * @return Tank group GUI data
     * <br> タンクのGUIデータ
     */
    MFTankGroupGuiData getTankGuiData();
}

package aaaminecraft.modern_fantasy.logics.mechanical_crafter.core;

import aaaminecraft.modern_fantasy.logics.mechanical_crafter.module.MachineModuleDefinition;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;

/**
 * 機械モジュール専用のインベントリ。
 *
 * <p>
 *     モジュール定義に基づいて入力スロットと出力スロットを生成する。
 * </p>
 *
 * <p>
 *     入力スロットにはアイテムを挿入できるが、
 *     出力スロットには外部から挿入できない。
 * </p>
 *
 * <p>
 *     加工処理による出力アイテムの格納には
 *     setStackInSlot() を使用する。
 * </p>
 */

public class MachineModuleInventory extends ItemStackHandler {

    /** 入力スロット数 */
    private final int inputSlotCount;

    /** 出力スロット数 */
    private final int outputSlotCount;

    /** 使用するモジュール定義 */
    private final MachineModuleDefinition definition;

    /**
     * モジュール定義に基づいてインベントリを生成する。
     *
     * @param definition モジュール定義
     * @throws IllegalArgumentException 定義がnullの場合
     */
    public MachineModuleInventory(MachineModuleDefinition definition) {
        super(validateDefinition(definition).getTotalSlotCount());

        this.definition = definition;
        this.inputSlotCount = definition.inputSlotCount();
        this.outputSlotCount = definition.outputSlotCount();
    }

    /**
     * モジュール定義の入力値を検証する。
     *
     * @param definition モジュール定義
     * @return 検証済みの定義
     */
    private static MachineModuleDefinition validateDefinition(MachineModuleDefinition definition) {
        if (definition == null)
            throw new IllegalArgumentException("Module definition cannot be null.");

        return definition;
    }

    /**
     * スロットにアイテムを挿入できるか確認する。
     *
     * <p>
     *     入力スロットのみ挿入を許可する。
     * </p>
     *
     * @param slot  スロット番号
     * @param stack 挿入するアイテム
     * @return 挿入可能ならtrue
     */
    @Override
    public boolean isItemValid(int slot, @NotNull ItemStack stack) {
        return slot >= 0
                && slot < inputSlotCount
                && !stacks.isEmpty();
    }

    /**
     * 入力スロット数を取得する。
     *
     * @return 入力スロット数
     */
    public int getInputSlotCount() {
        return inputSlotCount;
    }

    /**
     * 出力スロット数を取得する。
     *
     * @return 出力スロット数
     */
    public int getOutputSlotCount() {
        return outputSlotCount;
    }

    /**
     * 出力スロットの開始位置を取得する。
     *
     * @return 最初の出力スロット番号
     */
    public int getOutputSlotStartIndex() {
        return inputSlotCount;
    }

    /**
     * 使用しているモジュール定義を取得する。
     *
     * @return モジュール定義
     */
    public MachineModuleDefinition getDefinition() {
        return definition;
    }
}

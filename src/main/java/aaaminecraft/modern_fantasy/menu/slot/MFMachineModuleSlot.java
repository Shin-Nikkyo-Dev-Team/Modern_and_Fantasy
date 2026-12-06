
package aaaminecraft.modern_fantasy.menu.slot;

import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

import java.util.Objects;

/**
 * 機械モジュール専用のGUIスロット。
 *
 * <p>
 *     入力・出力の役割に応じてアイテム操作を制限する。
 * </p>
 */
public class MFMachineModuleSlot extends SlotItemHandler {

    /** スロットの役割 */
    public enum SlotRole {
        INPUT,
        OUTPUT
    }

    /** スロットの役割 */
    private final SlotRole role;

    /**
     * 機械モジュール用スロットを生成する。
     *
     * @param itemHandler 対象インベントリ
     * @param index インベントリ内のスロット番号
     * @param x GUI上のX座標
     * @param y GUI上のY座標
     * @param role スロットの役割
     */
    public MFMachineModuleSlot(
            IItemHandler itemHandler,
            int index,
            int x,
            int y,
            SlotRole role
    ) {
        super(itemHandler, index, x, y);
        this.role = Objects.requireNonNull(role, "Slot role must not be null.");
    }

    /**
     * アイテムをスロットに配置できるか確認する。
     *
     * @param stack 配置するアイテム
     * @return 入力スロットならtrue
     */
    @Override
    public boolean mayPlace(ItemStack stack) {
        return role == SlotRole.INPUT && super.mayPlace(stack);
    }

    public SlotRole getRole() {
        return role;
    }
}

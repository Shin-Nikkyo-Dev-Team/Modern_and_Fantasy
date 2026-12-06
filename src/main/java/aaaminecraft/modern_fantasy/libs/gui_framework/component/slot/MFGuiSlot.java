package aaaminecraft.modern_fantasy.libs.gui_framework.component.slot;

import aaaminecraft.modern_fantasy.libs.gui_framework.component.MFGuiComponent;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiContext;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiLayout;
import net.minecraft.world.inventory.Slot;

import java.util.Objects;

/**
 * Minecraft標準のSlotと連携するGUIスロットコンポーネント。
 *
 * <p>
 *     アイテムの保持、移動、クリック処理、背景描画は
 *     Minecraft標準のAbstractContainerScreenに委譲する。
 * </p>
 *
 * <p>
 *     ここではSlotの位置情報をGUIフレームワークに提供し、
 *     GUI定義上でスロットを管理するためのコンポーネントでもある。
 * </p>
 */
public final class MFGuiSlot extends MFGuiComponent {

    /**
     * 連携するMinecraft標準スロット
     */
    private final Slot slot;

    /**
     * GUIスロットを生成する。
     *
     * @param id GUIコンポーネントID
     * @param slot 連携対象のMinecraftスロット
     */
    public MFGuiSlot(String id, Slot slot) {
        super(
                id,
                MFGuiLayout.fixed(
                        Objects.requireNonNull(slot, "Slot must not be null.").x,
                        slot.y,
                        18,
                        18
                )
        );
        this.slot = slot;
    }

    /**
     * コンポーネントを描画する。
     *
     * <p>ここでは既にMinecraft側が全描画を行っているので描画を行わない。</p>
     *
     * @param context 描画コンテキスト
     */
    @Override
    public void render(MFGuiContext context) {}

    public Slot getSlot() {
        return slot;
    }
}

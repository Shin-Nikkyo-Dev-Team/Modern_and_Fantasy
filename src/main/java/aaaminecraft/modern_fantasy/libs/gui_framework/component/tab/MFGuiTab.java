package aaaminecraft.modern_fantasy.libs.gui_framework.component.tab;

import aaaminecraft.modern_fantasy.libs.gui_framework.component.MFGuiComponent;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiContext;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiLayout;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.IntConsumer;

/**
 * タブ選択を管理するGUいコンポーネント。
 *
 * <p>複数のタブを横並びに表示し、選択状態を管理する。</p>
 * <p>
 *    タブの選択変更時には登録されたコールバックへ
 *    選択されたタブのインデックスを通知する。
 * </p>
 *
 * <p>各タブに対応するコンテンツの管理や表示切り替えは行わない。</p>
 */
public class MFGuiTab extends MFGuiComponent {

    /**
     * タブの表示内容
     */
    private List<Component> tabs = new ArrayList<>();

    /**
     *  現在選択されているタブのインデックス
     */
    private int selectedIndex = -1;

    /**
     *  通常タブの背景色
     */
    private int normalColor = 0xFF303030;

    /**
     *  選択中タブの背景色
     */
    private int selectedColor = 0xFF505050;

    /**
     * タブの枠線色
     */
    private int borderColor = 0xFF808080;

    /**
     *  タブの文字色
     */
    private int textColor = 0xFFFFFFFF;

    /**
     *  タブ選択変更時のコールバック
     */
    private IntConsumer onSelectionChanged = index -> {};

    public MFGuiTab(
            String id,
            MFGuiLayout layout,
            List<Component> tabs
    ) {
        super(id, Objects.requireNonNull(layout, "layout must not be null."));
        setTabs(tabs);
    }

    /**
     * タブを描画する。
     *
     * @param context 描画コンテキスト
     */
    @Override
    public void render(MFGuiContext context) {
        Objects.requireNonNull(context, "Context must not be null.");
        if (context.graphics() == null || tabs.isEmpty()) return;

        GuiGraphics graphics = context.graphics();
        MFGuiContext.Bounds bounds = context.parentBounds();

        int x = (int)Math.round(bounds.x());
        int y = (int)Math.round(bounds.y());
        int width = (int)Math.max(1, Math.round(bounds.width()));
        int height = (int)Math.max(1, Math.round(bounds.height()));

        int tabCount = tabs.size();

        // 各タブの幅を計算する。
        int tabWidth = width / tabCount;

        for (int i = 0; i < tabCount; i++) {
            int tabX = x + i * tabWidth;

            // 最後のタブは余った幅も使用する
            int currentWidth;
            if (i == tabCount - 1) currentWidth = x + width - tabX;
            else currentWidth = tabWidth;

            // タブ背景
            if (i == selectedIndex) graphics.fill(
                    tabX,
                    y,
                    tabX + currentWidth,
                    y + height,
                    selectedColor
            );
            else graphics.fill(
                    tabX,
                    y,
                    tabX + currentWidth,
                    y + height,
                    normalColor
            );

            // タブ文字
            graphics.drawCenteredString(
                    Minecraft.getInstance().font,
                    tabs.get(i),
                    tabX + currentWidth / 2,
                    y + height / 2 - 4,
                    textColor
            );

            // タブ間の区切り線
            if (i > 0){
                graphics.fill(
                        tabX,
                        y,
                        tabX + 1,
                        y + height,
                        borderColor
                );
            }
        }

        // 外枠
        graphics.fill(x, y, x + width, y + 1,  borderColor);
        graphics.fill(x, y + height - 1, x + width, y + height, borderColor);
        graphics.fill(x, y, x + 1, y + height, borderColor);
        graphics.fill(x + width - 1, y, x + width, y + height, borderColor);
    }

    /**
     * マウスクリックイベントを処理する。
     *
     * @param context 入力コンテキスト
     * @param mouseX  マウスX座標
     * @param mouseY  マウスY座標
     * @param button  マウスボタン番号
     * @return イベントを処理した場合true
     */
    @Override
    public boolean mouseClicked(
            MFGuiContext context,
            double mouseX,
            double mouseY,
            int button
    ) {
        if (!isVisible() || !isEnabled()) return false;
        if (button != 0 || tabs.isEmpty()) return false;

        MFGuiContext.Bounds bounds = context.parentBounds();
        double relativeX = mouseX - bounds.x();

        if (relativeX < 0 || relativeX >= bounds.width()) return false;

        int tabIndex = (int) (relativeX / bounds.width() * tabs.size());
        tabIndex = Math.min(tabIndex, tabs.size() - 1);
        setSelectedIndex(tabIndex);

        return true;
    }

    public void setSelectedIndex(int index) {
        if (index < 0 || index >= tabs.size())
            throw new IndexOutOfBoundsException("Invalid tab index:  " + index);

        if (selectedIndex == index) return;

        selectedIndex = index;
        onSelectionChanged.accept(selectedIndex);
    }

    public int getSelectedIndex() {
        return selectedIndex;
    }

    public void setTabs(List<Component> tabs) {
        Objects.requireNonNull(tabs, "Tabs must not be null.");

        List<Component> newTabs = new ArrayList<>(tabs.size());

        for (Component tab : tabs) {
            newTabs.add(Objects.requireNonNull(tab, "Tab component must not be null."));
        }

        this.tabs = newTabs;
        if (newTabs.isEmpty()) this.selectedIndex = -1;
        else this.selectedIndex = 0;
    }

    public List<Component> getTabs() {
        return List.copyOf(tabs);
    }

    public void setOnSelectionChanged(IntConsumer callback) {
        this.onSelectionChanged = Objects.requireNonNull(callback, "Callback must not be null.");
    }

    public void setNormalColor(int normalColor) {
        this.normalColor = normalColor;
    }

    public void setSelectedColor(int selectedColor) {
        this.selectedColor = selectedColor;
    }

    public void setBorderColor(int borderColor) {
        this.borderColor = borderColor;
    }

    public void setTextColor(int textColor) {
        this.textColor = textColor;
    }
}

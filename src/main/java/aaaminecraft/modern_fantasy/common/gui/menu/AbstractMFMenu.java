/**
 * Yuyuto
 * Copyright (c) 2026
 */
package aaaminecraft.modern_fantasy.common.gui.menu;

import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import org.jetbrains.annotations.Nullable;

/**
 * Base class for Moder and Fantasy Menus.
 * <br>
 * MFメニューの基底クラス。
 *
 * <p>
 *     Provides a common foundation for machine and multiblock menus.
 * </p>
 * <p>
 *     機械およびマルチブロックメニューの共通基盤を提供する。
 * </p>
 *
 * @author Yuyuto - 29.12.2026
 */
public abstract class AbstractMFMenu extends AbstractContainerMenu {
    protected AbstractMFMenu(@Nullable MenuType<?> menuType, int containerId) {
        super(menuType, containerId);
    }
}

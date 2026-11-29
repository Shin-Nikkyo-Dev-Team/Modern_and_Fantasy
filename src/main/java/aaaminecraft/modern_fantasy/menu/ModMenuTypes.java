package aaaminecraft.modern_fantasy.menu;

import aaaminecraft.modern_fantasy.MainEntrance;
import aaaminecraft.modern_fantasy.block.blockentity.MechanicalCrafterBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * <h1>ModMenuTypesクラス</h1>
 *
 * <p>MODで使用するMenuTypeを登録・管理する。</p>
 */
public final class ModMenuTypes {

    /** MenuTypeのDeferredRegister */
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(
                    ForgeRegistries.MENU_TYPES,
                    MainEntrance.MODID
            );

    /** Mechanical CrafterのMenuType */
    public static final RegistryObject<MenuType<MechanicalCrafterMenu>>
            MECHANICAL_CRAFTER = MENUS.register("mechanical_crafter",
                    () -> IForgeMenuType.create(
                            (windowId, inventory, data) -> {

                                // サーバーから送られたブロック座標
                                BlockPos pos = data.readBlockPos();

                                // プレイヤーのワールドからBlockEntityを取得
                                BlockEntity blockEntity =
                                        inventory.player.level().getBlockEntity(pos);

                                if (!(blockEntity instanceof MechanicalCrafterBlockEntity crafter))
                                    throw new IllegalStateException("Mechanical Crafter BlockEntity not found at " + pos);

                                return new MechanicalCrafterMenu(
                                        getMechanicalCrafterMenu(),
                                        windowId, inventory, crafter
                                );
                            }
                    )
            );

    private static MenuType<MechanicalCrafterMenu> getMechanicalCrafterMenu() {
        return MECHANICAL_CRAFTER.get();
    }

    /**
     * 外部からのインスタンス化を禁止する
     */
    private ModMenuTypes() {}

    public static void register(IEventBus bus) {
        MENUS.register(bus);
    }
}

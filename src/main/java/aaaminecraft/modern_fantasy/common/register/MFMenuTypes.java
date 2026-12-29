package aaaminecraft.modern_fantasy.common.register;

import aaaminecraft.modern_fantasy.MainEntrance;
import aaaminecraft.modern_fantasy.common.gui.menu.MFMultiblockMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class MFMenuTypes {

    public static final DeferredRegister<MenuType<?>> REGISTER =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, MainEntrance.MODID);

    public static final RegistryObject<MenuType<MFMultiblockMenu>> MULTIBLOCK =
            REGISTER.register("multiblock", () -> IForgeMenuType.create(MFMultiblockMenu::new));

    private MFMenuTypes(){}
}

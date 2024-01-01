
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package woowz.ebrn.init;

import woowz.ebrn.world.inventory.NutritionalWindowMenu;
import woowz.ebrn.EbrMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.common.extensions.IForgeMenuType;

import net.minecraft.world.inventory.MenuType;

public class EbrModMenus {
	public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.MENU_TYPES, EbrMod.MODID);
	public static final RegistryObject<MenuType<NutritionalWindowMenu>> NUTRITIONAL_WINDOW = REGISTRY.register("nutritional_window", () -> IForgeMenuType.create(NutritionalWindowMenu::new));
}

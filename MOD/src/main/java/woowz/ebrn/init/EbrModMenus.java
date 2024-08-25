
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package woowz.ebrn.init;

import woowz.ebrn.world.inventory.NutritionalWindowMenu;
import woowz.ebrn.world.inventory.GUIGeneratorRandomBlockMenu;
import woowz.ebrn.world.inventory.CraftingScreenMenu;
import woowz.ebrn.world.inventory.ActionsWindowMenu;
import woowz.ebrn.EbrMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.common.extensions.IForgeMenuType;

import net.minecraft.world.inventory.MenuType;

public class EbrModMenus {
	public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.MENU_TYPES, EbrMod.MODID);
	public static final RegistryObject<MenuType<NutritionalWindowMenu>> NUTRITIONAL_WINDOW = REGISTRY.register("nutritional_window", () -> IForgeMenuType.create(NutritionalWindowMenu::new));
	public static final RegistryObject<MenuType<GUIGeneratorRandomBlockMenu>> GUI_GENERATOR_RANDOM_BLOCK = REGISTRY.register("gui_generator_random_block", () -> IForgeMenuType.create(GUIGeneratorRandomBlockMenu::new));
	public static final RegistryObject<MenuType<CraftingScreenMenu>> CRAFTING_SCREEN = REGISTRY.register("crafting_screen", () -> IForgeMenuType.create(CraftingScreenMenu::new));
	public static final RegistryObject<MenuType<ActionsWindowMenu>> ACTIONS_WINDOW = REGISTRY.register("actions_window", () -> IForgeMenuType.create(ActionsWindowMenu::new));
}

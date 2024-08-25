
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package woowz.ebrn.init;

import woowz.ebrn.client.gui.NutritionalWindowScreen;
import woowz.ebrn.client.gui.GUIGeneratorRandomBlockScreen;
import woowz.ebrn.client.gui.CraftingScreenScreen;
import woowz.ebrn.client.gui.ActionsWindowScreen;

import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.gui.screens.MenuScreens;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class EbrModScreens {
	@SubscribeEvent
	public static void clientLoad(FMLClientSetupEvent event) {
		event.enqueueWork(() -> {
			MenuScreens.register(EbrModMenus.NUTRITIONAL_WINDOW.get(), NutritionalWindowScreen::new);
			MenuScreens.register(EbrModMenus.GUI_GENERATOR_RANDOM_BLOCK.get(), GUIGeneratorRandomBlockScreen::new);
			MenuScreens.register(EbrModMenus.CRAFTING_SCREEN.get(), CraftingScreenScreen::new);
			MenuScreens.register(EbrModMenus.ACTIONS_WINDOW.get(), ActionsWindowScreen::new);
		});
	}
}

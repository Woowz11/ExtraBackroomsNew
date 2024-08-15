//package woowz.ebrn;
/* EbrMod.LOGGER.info(""); */

/*import net.minecraft.client.Minecraft;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import java.util.List;
import java.util.ArrayList;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.events.GuiEventListener;

import net.minecraft.core.NonNullList;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraftforge.api.distmarker.Dist;

@Mod.EventBusSubscriber(modid = "ebr", bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class RemoveMainMenuDetails {

	private static boolean Enable = false;

	public RemoveMainMenuDetails() {
		MinecraftForge.EVENT_BUS.register(this);
	}

	private static boolean isMainMenuOpen() {
		Screen screen = Minecraft.getInstance().screen;
		return screen != null && screen instanceof TitleScreen;
	}

	@SubscribeEvent
	public static void onDrawScreen(TickEvent.RenderTickEvent event) {
		if (event.phase == TickEvent.Phase.START && isMainMenuOpen()) {
			Screen screen = Minecraft.getInstance().screen;

			if (screen != null & Enable) {
				if (screen instanceof TitleScreen) {
					TitleScreen ts = (TitleScreen) screen;

					List<GuiEventListener> childrenList = (List<GuiEventListener>) ts.children();
					for (int i = 0; i < childrenList.size(); i++) {
						if (childrenList.get(i) instanceof AbstractWidget) {
							if (i == 0 || i == 2 || i == 3 || i == 7 || i == 8) {
								AbstractWidget aw = (AbstractWidget) childrenList.get(i);
								aw.visible = false;
								aw.active = false;
							}
						}
					}
				}
			}
		}
	}
}*/
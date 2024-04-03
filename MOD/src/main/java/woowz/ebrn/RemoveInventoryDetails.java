package woowz.ebrn;

import net.minecraft.client.Minecraft;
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
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.Container;

import net.minecraft.core.NonNullList;
import net.minecraftforge.api.distmarker.Dist;

@Mod.EventBusSubscriber(modid = "ebr", bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class RemoveInventoryDetails {

	private static boolean isInventoryOpen;

	public RemoveInventoryDetails() {
		MinecraftForge.EVENT_BUS.register(this);
	}

	@SubscribeEvent
	public static void onClientTick(TickEvent.ClientTickEvent event) {
		if (event.phase == TickEvent.Phase.START) {
			Minecraft minecraft = Minecraft.getInstance();
			if (minecraft.player != null && minecraft.screen != null) {
				if (minecraft.screen instanceof InventoryScreen) {
					isInventoryOpen = true;
				} else {
					isInventoryOpen = false;
				}
			}
		}
	}

	@SubscribeEvent
	public static void onDrawScreen(TickEvent.RenderTickEvent event) {
		if (event.phase == TickEvent.Phase.START && isInventoryOpen) {
			Screen screen_obj = Minecraft.getInstance().screen;

			if (screen_obj != null) {
					if (screen_obj instanceof InventoryScreen) {
						InventoryScreen inventoryScreen = (InventoryScreen) screen_obj;
						InventoryMenu inventoryMenu = inventoryScreen.getMenu();
						//try {
							List<GuiEventListener> childrenList = (List<GuiEventListener>) inventoryScreen.children();
							if (childrenList != null) {
								/*NonNullList<Slot> slots = inventoryMenu.slots;
								List<Slot> slotsToRemove = new ArrayList<>(slots);
								Field f_y = Slot.class.getDeclaredField("y");
								f_y.setAccessible(true);
								for (int i = 0; i < slotsToRemove.size(); i++) {
									if (i == 1 || i == 2 || i == 3 || i == 4 || i == 0) {
										Slot slot = slotsToRemove.get(i);
										f_y.set(slot, -1000);
									}
								}*/
								for (int i = 0; i < childrenList.size(); i++) {
									if (childrenList.get(i) instanceof AbstractWidget) {
										AbstractWidget aw = (AbstractWidget) childrenList.get(i);
										aw.visible = false;
										aw.active = false;
									}
								}
							}
						/*} catch (NoSuchFieldException | IllegalAccessException e) {
							e.printStackTrace();
						}*/
					}
			}
		}
	}
}
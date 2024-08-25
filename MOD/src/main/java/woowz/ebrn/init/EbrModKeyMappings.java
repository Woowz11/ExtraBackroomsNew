
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package woowz.ebrn.init;

import woowz.ebrn.network.SitMessage;
import woowz.ebrn.network.ShiftMessage;
import woowz.ebrn.network.OpenNutritionalWindowMessage;
import woowz.ebrn.network.OpenCraftingWindowMessage;
import woowz.ebrn.network.OpenActionsWindowMessage;
import woowz.ebrn.network.LayMessage;
import woowz.ebrn.EbrMod;

import org.lwjgl.glfw.GLFW;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = {Dist.CLIENT})
public class EbrModKeyMappings {
	public static final KeyMapping OPEN_NUTRITIONAL_WINDOW = new KeyMapping("key.ebr.open_nutritional_window", GLFW.GLFW_KEY_N, "key.categories.ui") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				EbrMod.PACKET_HANDLER.sendToServer(new OpenNutritionalWindowMessage(0, 0));
				OpenNutritionalWindowMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping SHIFT = new KeyMapping("key.ebr.shift", GLFW.GLFW_KEY_LEFT_SHIFT, "key.categories.gameplay") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				EbrMod.PACKET_HANDLER.sendToServer(new ShiftMessage(0, 0));
				ShiftMessage.pressAction(Minecraft.getInstance().player, 0, 0);
				SHIFT_LASTPRESS = System.currentTimeMillis();
			} else if (isDownOld != isDown && !isDown) {
				int dt = (int) (System.currentTimeMillis() - SHIFT_LASTPRESS);
				EbrMod.PACKET_HANDLER.sendToServer(new ShiftMessage(1, dt));
				ShiftMessage.pressAction(Minecraft.getInstance().player, 1, dt);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping OPEN_CRAFTING_WINDOW = new KeyMapping("key.ebr.open_crafting_window", GLFW.GLFW_KEY_R, "key.categories.ui") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				EbrMod.PACKET_HANDLER.sendToServer(new OpenCraftingWindowMessage(0, 0));
				OpenCraftingWindowMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping LAY = new KeyMapping("key.ebr.lay", GLFW.GLFW_KEY_C, "key.categories.movement") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				EbrMod.PACKET_HANDLER.sendToServer(new LayMessage(0, 0));
				LayMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping SIT = new KeyMapping("key.ebr.sit", GLFW.GLFW_KEY_Z, "key.categories.movement") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				EbrMod.PACKET_HANDLER.sendToServer(new SitMessage(0, 0));
				SitMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping OPEN_ACTIONS_WINDOW = new KeyMapping("key.ebr.open_actions_window", GLFW.GLFW_KEY_X, "key.categories.ui") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				EbrMod.PACKET_HANDLER.sendToServer(new OpenActionsWindowMessage(0, 0));
				OpenActionsWindowMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	private static long SHIFT_LASTPRESS = 0;

	@SubscribeEvent
	public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
		event.register(OPEN_NUTRITIONAL_WINDOW);
		event.register(SHIFT);
		event.register(OPEN_CRAFTING_WINDOW);
		event.register(LAY);
		event.register(SIT);
		event.register(OPEN_ACTIONS_WINDOW);
	}

	@Mod.EventBusSubscriber({Dist.CLIENT})
	public static class KeyEventListener {
		@SubscribeEvent
		public static void onClientTick(TickEvent.ClientTickEvent event) {
			if (Minecraft.getInstance().screen == null) {
				OPEN_NUTRITIONAL_WINDOW.consumeClick();
				SHIFT.consumeClick();
				OPEN_CRAFTING_WINDOW.consumeClick();
				LAY.consumeClick();
				SIT.consumeClick();
				OPEN_ACTIONS_WINDOW.consumeClick();
			}
		}
	}
}

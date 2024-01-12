package woowz.ebrn.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.entity.Entity;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.Minecraft;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber(value = {Dist.CLIENT})
public class CustomFOVProcedure {
	@SubscribeEvent
	public static void computeFOV(ViewportEvent.ComputeFov event) {
		try {
			ClientLevel clientLevel = Minecraft.getInstance().level;
			Entity entity = event.getCamera().getEntity();
			execute(event, event);
		} catch (Exception e) {
		}
	}

	public static void execute(ViewportEvent viewport) {
		execute(null, viewport);
	}

	private static void execute(@Nullable Event event, ViewportEvent viewport) {
		if (viewport == null)
			return;
		if (viewport instanceof ViewportEvent.ComputeFov _computeFov) {
			_computeFov.setFOV(70);
		}
	}
}

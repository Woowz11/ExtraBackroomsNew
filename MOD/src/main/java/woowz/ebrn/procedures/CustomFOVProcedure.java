package woowz.ebrn.procedures;

import org.checkerframework.checker.units.qual.min;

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
			execute(event, entity, event.getFOV(), event);
		} catch (Exception e) {
		}
	}

	public static void execute(Entity entity, double fov, ViewportEvent viewport) {
		execute(null, entity, fov, viewport);
	}

	private static void execute(@Nullable Event event, Entity entity, double fov, ViewportEvent viewport) {
		if (entity == null || viewport == null)
			return;
		double result = 0;
		double min = 0;
		double saved_fov = 0;
		result = Math.max(Math.min(fov, 75), 65);
		if (entity.isUnderWater()) {
			result = result - 10;
		}
		if (viewport instanceof ViewportEvent.ComputeFov _computeFov) {
			_computeFov.setFOV(result);
		}
	}
}

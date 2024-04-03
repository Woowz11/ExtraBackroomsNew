package woowz.ebrn.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.Entity;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.Minecraft;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber(value = Dist.CLIENT)
public class CustomFOVProcedure {
	private static ViewportEvent.ComputeFov _provider = null;

	private static void setFOV(double fov) {
		_provider.setFOV(fov);
	}

	@SubscribeEvent
	public static void computeFOV(ViewportEvent.ComputeFov event) {
		_provider = event;
		ClientLevel level = Minecraft.getInstance().level;
		Entity entity = _provider.getCamera().getEntity();
		if (level != null && entity != null) {
			Vec3 entPos = entity.getPosition((float) _provider.getPartialTick());
			execute(_provider, entity, _provider.getFOV());
		}
	}

	public static void execute(Entity entity, double fov) {
		execute(null, entity, fov);
	}

	private static void execute(@Nullable Event event, Entity entity, double fov) {
		if (entity == null)
			return;
		double result = 0;
		result = Math.min(Math.max(60, fov), 80);
		if (entity.isUnderWater()) {
			result = result - 15;
		}
		setFOV(result);
	}
}

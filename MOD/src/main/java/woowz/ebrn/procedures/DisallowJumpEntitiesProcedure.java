package woowz.ebrn.procedures;

import woowz.ebrn.entity.SpiderEntity;
import woowz.ebrn.entity.CockroachEntity;
import woowz.ebrn.entity.CentipedeEntity;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingEvent;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.Entity;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class DisallowJumpEntitiesProcedure {
	@SubscribeEvent
	public static void onEntityJump(LivingEvent.LivingJumpEvent event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof CockroachEntity || entity instanceof SpiderEntity || entity instanceof CentipedeEntity) {
			entity.setDeltaMovement(new Vec3(0, (-1), 0));
		}
	}
}

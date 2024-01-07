package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModParticleTypes;
import woowz.ebrn.init.EbrModMobEffects;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.TickEvent;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.core.particles.SimpleParticleType;

import javax.annotation.Nullable;

import java.util.ArrayList;

@Mod.EventBusSubscriber
public class PlayerUpdateProcedure {
	@SubscribeEvent
	public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
		if (event.phase == TickEvent.Phase.END) {
			execute(event, event.player.level, event.player);
		}
	}

	public static void execute(LevelAccessor world, Entity entity) {
		execute(null, world, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (world.isClientSide()) {
			LookedPositionProcedure.execute(entity);
			for (Entity entityiterator : new ArrayList<>(world.players())) {
				if (entityiterator instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(EbrModMobEffects.BLEEDING.get())) {
					world.addParticle((SimpleParticleType) (EbrModParticleTypes.BLOOD.get()), (entityiterator.getX()), (entityiterator.getY() + 1), (entityiterator.getZ()), (Mth.nextDouble(RandomSource.create(), -0.025, 0.025)), 0,
							(Mth.nextDouble(RandomSource.create(), -0.025, 0.025)));
				}
				PlayerShadersProcedure.execute(world, entityiterator);
			}
		}
	}
}

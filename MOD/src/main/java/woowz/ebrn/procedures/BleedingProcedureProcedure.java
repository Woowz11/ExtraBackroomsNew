package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;
import woowz.ebrn.init.EbrModParticleTypes;
import woowz.ebrn.init.EbrModMobEffects;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.SimpleParticleType;

public class BleedingProcedureProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).survival) {
			world.addParticle((SimpleParticleType) (EbrModParticleTypes.BLOOD.get()), x, (y + 1), z, (Mth.nextDouble(RandomSource.create(), -0.025, 0.025)), 0, (Mth.nextDouble(RandomSource.create(), -0.025, 0.025)));
			if ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) <= 6) {
				if (!(entity instanceof LivingEntity _livEnt4 && _livEnt4.hasEffect(EbrModMobEffects.BLURRED_EYES.get()))) {
					if (entity instanceof LivingEntity _entity && !_entity.level.isClientSide())
						_entity.addEffect(new MobEffectInstance(EbrModMobEffects.BLURRED_EYES.get(), 100, 0, false, false));
				}
			}
			if (Math.random() > 0.97) {
				entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("ebr:damage_bleeding")))), 1);
			}
		}
	}
}

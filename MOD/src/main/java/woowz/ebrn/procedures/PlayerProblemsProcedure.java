package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;
import woowz.ebrn.init.EbrModParticleTypes;
import woowz.ebrn.init.EbrModMobEffects;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.SimpleParticleType;

public class PlayerProblemsProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(EbrModMobEffects.BLEEDING.get())) {
			if ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) <= 6) {
				if (!(entity instanceof LivingEntity _livEnt2 && _livEnt2.hasEffect(EbrModMobEffects.BLURRED_EYES.get()))) {
					if (entity instanceof LivingEntity _entity && !_entity.level.isClientSide())
						_entity.addEffect(new MobEffectInstance(EbrModMobEffects.BLURRED_EYES.get(), 100, 0, false, false));
				}
			}
			if (Math.random() > 0.3) {
				world.addParticle((SimpleParticleType) (EbrModParticleTypes.BLOOD.get()), x, (y + 1), z, (Mth.nextDouble(RandomSource.create(), -0.5, 0.5)), 0, (Mth.nextDouble(RandomSource.create(), -0.5, 0.5)));
			}
			if (Math.random() > 0.97) {
				entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.GENERIC)), 1);
			}
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).sick_myopic) {
			if (!(entity instanceof LivingEntity _livEnt9 && _livEnt9.hasEffect(EbrModMobEffects.BLURRED_EYES.get()))) {
				if (entity instanceof LivingEntity _entity && !_entity.level.isClientSide())
					_entity.addEffect(new MobEffectInstance(EbrModMobEffects.BLURRED_EYES.get(), 100, 0, false, false));
			}
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).sick_fat) {
			if (!(entity instanceof LivingEntity _livEnt11 && _livEnt11.hasEffect(MobEffects.MOVEMENT_SLOWDOWN))) {
				if (entity instanceof LivingEntity _entity && !_entity.level.isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 0, false, false));
			}
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).sick_nutallergy
				&& (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).Eat_Nuts) {
			if ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) > 10) {
				if (Math.random() > 0.95 || Math.random() > 0.95 && 20 < entity.getAirSupply()) {
					entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.GENERIC)), 1);
				}
			} else {
				if (!entity.isInWater()) {
					entity.setAirSupply((int) (entity.getAirSupply() - 6));
				}
			}
		}
		LiquidPainProcedure.execute(world, x, y, z, entity);
	}
}

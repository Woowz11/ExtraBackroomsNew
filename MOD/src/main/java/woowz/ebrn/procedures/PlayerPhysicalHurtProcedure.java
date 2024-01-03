package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModParticleTypes;
import woowz.ebrn.init.EbrModMobEffects;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.core.particles.SimpleParticleType;

public class PlayerPhysicalHurtProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (Math.random() > 0.95 && !(entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(EbrModMobEffects.BLEEDING.get()))) {
			if (entity instanceof LivingEntity _entity && !_entity.level.isClientSide())
				_entity.addEffect(new MobEffectInstance(EbrModMobEffects.BLEEDING.get(), Mth.nextInt(RandomSource.create(), 200, 600), 0, false, false));
		}
		if (RandomProcedure.execute() > 0.6) {
			for (int index0 = 0; index0 < Mth.nextInt(RandomSource.create(), 5, 20); index0++) {
				world.addParticle((SimpleParticleType) (EbrModParticleTypes.BLOOD.get()), x, (y + 1), z, (Mth.nextDouble(RandomSource.create(), -2, 2)), (Mth.nextDouble(RandomSource.create(), -1, 1)), (Mth.nextDouble(RandomSource.create(), -2, 2)));
			}
		}
	}
}

package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModMobEffects;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;

public class PlayerPhysicalHurtProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (Math.random() > 0.95 && !(entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(EbrModMobEffects.BLEEDING.get()))) {
			if (entity instanceof LivingEntity _entity && !_entity.level.isClientSide())
				_entity.addEffect(new MobEffectInstance(EbrModMobEffects.BLEEDING.get(), Mth.nextInt(RandomSource.create(), 200, 600), 0, false, false));
		}
	}
}

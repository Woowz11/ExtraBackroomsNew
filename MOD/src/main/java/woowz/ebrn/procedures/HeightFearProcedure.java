package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModMobEffects;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.core.BlockPos;

public class HeightFearProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double x_pos = 0;
		double z_pos = 0;
		boolean fear = false;
		boolean power2 = false;
		x_pos = x - 1;
		for (int index0 = 0; index0 < 2; index0++) {
			z_pos = z - 1;
			for (int index1 = 0; index1 < 2; index1++) {
				if (!world.getBlockState(BlockPos.containing(x_pos, y, z_pos)).canOcclude() && !world.getBlockState(BlockPos.containing(x_pos, y - 1, z_pos)).canOcclude() && !world.getBlockState(BlockPos.containing(x_pos, y - 2, z_pos)).canOcclude()
						&& !world.getBlockState(BlockPos.containing(x_pos, y - 3, z_pos)).canOcclude() && !world.getBlockState(BlockPos.containing(x_pos, y - 4, z_pos)).canOcclude()) {
					fear = true;
					if (!world.getBlockState(BlockPos.containing(x_pos, y - 5, z_pos)).canOcclude() && !world.getBlockState(BlockPos.containing(x_pos, y - 6, z_pos)).canOcclude()
							&& !world.getBlockState(BlockPos.containing(x_pos, y - 7, z_pos)).canOcclude() && !world.getBlockState(BlockPos.containing(x_pos, y - 8, z_pos)).canOcclude()
							&& !world.getBlockState(BlockPos.containing(x_pos, y - 9, z_pos)).canOcclude()) {
						power2 = true;
					}
				}
				z_pos = z_pos + 1;
			}
			x_pos = x_pos + 1;
		}
		if (fear && !entity.isInWater()) {
			if (!(entity instanceof LivingEntity _livEnt11 && _livEnt11.hasEffect(EbrModMobEffects.SHAKING.get()))) {
				if (power2) {
					if (entity instanceof LivingEntity _entity && !_entity.level.isClientSide())
						_entity.addEffect(new MobEffectInstance(EbrModMobEffects.SHAKING.get(), 100, 1, false, false));
				} else {
					if (entity instanceof LivingEntity _entity && !_entity.level.isClientSide())
						_entity.addEffect(new MobEffectInstance(EbrModMobEffects.SHAKING.get(), 100, 0, false, false));
				}
			}
			if (!(entity instanceof LivingEntity _livEnt14 && _livEnt14.hasEffect(MobEffects.MOVEMENT_SLOWDOWN))) {
				if (entity instanceof LivingEntity _entity && !_entity.level.isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 0, false, false));
			}
		}
	}
}

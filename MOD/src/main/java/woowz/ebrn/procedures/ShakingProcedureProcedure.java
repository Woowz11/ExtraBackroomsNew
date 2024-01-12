package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;
import woowz.ebrn.init.EbrModMobEffects;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;

public class ShakingProcedureProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).survival) {
			{
				Entity _ent = entity;
				_ent.setYRot((float) (entity.getYRot() + Mth.nextDouble(RandomSource.create(), -1, 1)
						* Math.pow(2, Math.min(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(EbrModMobEffects.SHAKING.get()) ? _livEnt.getEffect(EbrModMobEffects.SHAKING.get()).getAmplifier() : 0, 5))));
				_ent.setXRot((float) (entity.getXRot() + Mth.nextDouble(RandomSource.create(), -1, 1)
						* Math.pow(2, Math.min(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(EbrModMobEffects.SHAKING.get()) ? _livEnt.getEffect(EbrModMobEffects.SHAKING.get()).getAmplifier() : 0, 5))));
				_ent.setYBodyRot(_ent.getYRot());
				_ent.setYHeadRot(_ent.getYRot());
				_ent.yRotO = _ent.getYRot();
				_ent.xRotO = _ent.getXRot();
				if (_ent instanceof LivingEntity _entity) {
					_entity.yBodyRotO = _entity.getYRot();
					_entity.yHeadRotO = _entity.getYRot();
				}
			}
		}
	}
}

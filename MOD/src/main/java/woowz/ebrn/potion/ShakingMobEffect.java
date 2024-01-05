
package woowz.ebrn.potion;

import woowz.ebrn.procedures.ShakingProcedureProcedure;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

public class ShakingMobEffect extends MobEffect {
	public ShakingMobEffect() {
		super(MobEffectCategory.NEUTRAL, -1);
	}

	@Override
	public String getDescriptionId() {
		return "effect.ebr.shaking";
	}

	@Override
	public void applyEffectTick(LivingEntity entity, int amplifier) {
		ShakingProcedureProcedure.execute(entity);
	}

	@Override
	public boolean isDurationEffectTick(int duration, int amplifier) {
		return true;
	}
}

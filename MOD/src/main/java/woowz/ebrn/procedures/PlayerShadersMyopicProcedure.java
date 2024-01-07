package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModMobEffects;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;

public class PlayerShadersMyopicProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		boolean Reset = false;
		if (!(entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(EbrModMobEffects.BLURRED_EYES.get()) && Reset != true)) {
			if (!(Minecraft.getInstance().gameRenderer.currentEffect() == null)) {
				Minecraft.getInstance().gameRenderer.shutdownEffect();
				Reset = false;
			}
		}
		if (entity instanceof LivingEntity _livEnt4 && _livEnt4.hasEffect(EbrModMobEffects.BLURRED_EYES.get())) {
			if (!(Minecraft.getInstance().gameRenderer.currentEffect() != null)) {
				Minecraft.getInstance().gameRenderer.loadEffect(new ResourceLocation("ebr:shaders/myopic.json"));
				Reset = true;
			}
		}
	}
}

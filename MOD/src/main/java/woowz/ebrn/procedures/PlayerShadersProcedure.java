package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;
import woowz.ebrn.init.EbrModMobEffects;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;

public class PlayerShadersProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		boolean Reset = false;
		if (world.isClientSide() && entity instanceof Player) {
			if (Minecraft.getInstance().gameRenderer.currentEffect() != null) {
				Minecraft.getInstance().gameRenderer.shutdownEffect();
			}
			Minecraft.getInstance().gameRenderer.loadEffect(new ResourceLocation("ebr:shaders/noise.json"));
			if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).survival) {
				if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).sick_myopic
						|| entity instanceof LivingEntity _livEnt6 && _livEnt6.hasEffect(EbrModMobEffects.BLURRED_EYES.get())) {
					Minecraft.getInstance().gameRenderer.loadEffect(new ResourceLocation("ebr:shaders/myopic.json"));
				}
			}
		}
	}
}

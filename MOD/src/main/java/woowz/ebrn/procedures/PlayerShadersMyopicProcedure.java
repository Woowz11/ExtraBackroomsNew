package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;
import woowz.ebrn.init.EbrModMobEffects;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;

public class PlayerShadersMyopicProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		String ShaderName = "";
		boolean Reset = false;
		boolean EffectOneAndEffectTwo = false;
		boolean EffectOneOrEffectTwo = false;
		if (world.isClientSide() && entity instanceof Player) {
			if (!(((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).sick_myopic
					|| entity instanceof LivingEntity _livEnt2 && _livEnt2.hasEffect(EbrModMobEffects.BLURRED_EYES.get())) && Reset != true)) {
				if (!(Minecraft.getInstance().gameRenderer.currentEffect() == null)) {
					Minecraft.getInstance().gameRenderer.shutdownEffect();
					Reset = false;
				}
			}
			if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).sick_myopic
					|| entity instanceof LivingEntity _livEnt6 && _livEnt6.hasEffect(EbrModMobEffects.BLURRED_EYES.get())) {
				if (!(Minecraft.getInstance().gameRenderer.currentEffect() != null)) {
					Minecraft.getInstance().gameRenderer.loadEffect(new ResourceLocation("ebr:shaders/myopic.json"));
					Reset = true;
				}
			}
		}
	}
}

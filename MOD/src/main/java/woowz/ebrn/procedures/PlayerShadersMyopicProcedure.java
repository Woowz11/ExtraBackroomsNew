package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;

public class PlayerShadersMyopicProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		boolean Reset = false;
		if (world.isClientSide() && entity instanceof Player) {
			if (!((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).sick_myopic
					&& (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).survival && Reset != true)) {
				if (!(Minecraft.getInstance().gameRenderer.currentEffect() == null)) {
					Minecraft.getInstance().gameRenderer.shutdownEffect();
					Reset = false;
				}
			}
			if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).sick_myopic
					&& (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).survival) {
				if (!(Minecraft.getInstance().gameRenderer.currentEffect() != null)) {
					Minecraft.getInstance().gameRenderer.loadEffect(new ResourceLocation("ebr:shaders/myopic.json"));
					Reset = true;
				}
			}
		}
	}
}

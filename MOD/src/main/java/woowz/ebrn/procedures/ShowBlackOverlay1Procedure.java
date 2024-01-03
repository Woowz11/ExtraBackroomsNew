package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class ShowBlackOverlay1Procedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		return entity.getAirSupply() <= 50 && (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).survival;
	}
}

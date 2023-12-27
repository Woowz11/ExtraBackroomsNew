package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class ReturnPlayerValueDebugOverlayWaterProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "\u0412\u043E\u0434\u0430: " + Math.round((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).food * 100) / 100;
	}
}

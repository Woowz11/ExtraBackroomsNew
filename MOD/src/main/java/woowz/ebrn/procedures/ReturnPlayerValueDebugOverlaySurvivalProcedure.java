package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class ReturnPlayerValueDebugOverlaySurvivalProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "\u0412\u044B\u0436\u0438\u0432\u0430\u043D\u0438\u0435: " + (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).Survival;
	}
}

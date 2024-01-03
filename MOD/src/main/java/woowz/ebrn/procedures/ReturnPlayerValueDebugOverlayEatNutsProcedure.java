package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class ReturnPlayerValueDebugOverlayEatNutsProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "\u0421\u044A\u0435\u043B \u043E\u0440\u0435\u0445\u0438: " + (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).Eat_Nuts;
	}
}

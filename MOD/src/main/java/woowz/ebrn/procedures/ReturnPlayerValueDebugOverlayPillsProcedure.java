package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class ReturnPlayerValueDebugOverlayPillsProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "\u041F\u0435\u0440\u0435\u0434\u043E\u0437 \u0442\u0430\u0431\u043B\u0435\u0442\u043A\u0430\u043C\u0438: "
				+ Math.round((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).PillsEaten);
	}
}

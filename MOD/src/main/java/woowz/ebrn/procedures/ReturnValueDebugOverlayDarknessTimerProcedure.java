package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class ReturnValueDebugOverlayDarknessTimerProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "\u0412\u0440\u0435\u043C\u044F \u0432 \u0442\u044C\u043C\u0435: "
				+ new java.text.DecimalFormat("####").format((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).DarkTimer);
	}
}

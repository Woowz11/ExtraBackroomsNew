package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class ReturnPlayerValueDebugOverlayLiquidPainTimerProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "\u0416\u0438\u0434\u043A\u0430\u044F \u0431\u043E\u043B\u044C \u0442\u0430\u0439\u043C\u0435\u0440: "
				+ new java.text.DecimalFormat("####").format((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).Liquid_Pain_Timer);
	}
}

package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class ReturnPlayerValueDebugOverlayTemperatureProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "\u041E\u043A\u0440. \u0442\u0435\u043C\u043F\u0435\u0440\u0430\u0442\u0443\u0440\u0430: "
				+ new java.text.DecimalFormat("###.#").format((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).temperature);
	}
}

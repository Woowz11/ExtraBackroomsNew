package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class ReturnPlayerValueDebugOverlayPressShiftProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		double n = 0;
		return "\u0417\u0430\u0436\u0430\u0442 \u0448\u0438\u0444\u0442: " + (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).ShiftPressed;
	}
}

package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class ReturnPlayerValueDebugOverlayFoodProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "\u0415\u0434\u0430: " + new java.text.DecimalFormat("###.##").format((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).food);
	}
}

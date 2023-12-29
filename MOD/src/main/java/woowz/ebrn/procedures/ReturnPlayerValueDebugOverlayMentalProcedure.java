package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class ReturnPlayerValueDebugOverlayMentalProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "\u041F\u0441\u0438\u0445. \u0437\u0434\u043E\u0440\u043E\u0432\u044C\u0435: "
				+ new java.text.DecimalFormat("###.##").format((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).mental);
	}
}

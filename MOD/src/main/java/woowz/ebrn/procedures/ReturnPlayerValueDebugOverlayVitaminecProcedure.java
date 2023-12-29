package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class ReturnPlayerValueDebugOverlayVitaminecProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "\u0412\u0438\u0442\u0430\u043C\u0438\u043D \u0421: " + new java.text.DecimalFormat("###.##").format((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).vitamine_c);
	}
}

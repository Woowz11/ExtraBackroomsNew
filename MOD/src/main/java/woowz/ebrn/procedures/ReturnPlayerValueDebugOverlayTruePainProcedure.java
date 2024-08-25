package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class ReturnPlayerValueDebugOverlayTruePainProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "\u0411\u043E\u043B\u044C: " + new java.text.DecimalFormat("###.##").format((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).pain_level);
	}
}

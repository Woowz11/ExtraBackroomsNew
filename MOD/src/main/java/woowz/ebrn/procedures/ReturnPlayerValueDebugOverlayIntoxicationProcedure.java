package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class ReturnPlayerValueDebugOverlayIntoxicationProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "\u0422\u043E\u043A\u0441\u0438\u043D\u044B: " + new java.text.DecimalFormat("###.##").format((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).intoxication);
	}
}

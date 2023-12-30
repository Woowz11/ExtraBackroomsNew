package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class ReturnPlayerValueDebugOverlayLookedPositionProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "\u041F\u043E\u0437\u0438\u0446\u0438\u044F \u0431\u043B\u043E\u043A\u0430: ["
				+ new java.text.DecimalFormat("##.##").format(((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).LookedPosition).x()) + " , "
				+ new java.text.DecimalFormat("##.##").format(((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).LookedPosition).y()) + " , "
				+ new java.text.DecimalFormat("##.##").format(((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).LookedPosition).z()) + " ]";
	}
}

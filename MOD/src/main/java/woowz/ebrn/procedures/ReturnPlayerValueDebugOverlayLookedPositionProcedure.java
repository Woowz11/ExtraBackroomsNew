package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

public class ReturnPlayerValueDebugOverlayLookedPositionProcedure {
	public static String execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return "";
		return (world.isClientSide())
				? ("\u041F\u043E\u0437\u0438\u0446\u0438\u044F \u0431\u043B\u043E\u043A\u0430: ["
						+ new java.text.DecimalFormat("##.##").format(((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).LookedPosition).x()) + " , "
						+ new java.text.DecimalFormat("##.##").format(((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).LookedPosition).y()) + " , "
						+ new java.text.DecimalFormat("##.##").format(((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).LookedPosition).z()) + " ]")
				: "\u042D\u0422\u041E \u0421\u0415\u0420\u0412\u0415\u0420!!!!!!!!";
	}
}

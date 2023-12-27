package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class ReturnDebugOverlayIdProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "\u041E\u0442\u043A\u043B\u0430\u0434\u043A\u0430 ID [" + ("" + (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).debug_overlay_id).replace(".0", "") + "]";
	}
}

package woowz.ebrn.procedures;

import net.minecraft.world.entity.Entity;

public class ReturnPlayerValueDebugOverlayOxygenProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "\u041A\u0438\u0441\u043B\u043E\u0440\u043E\u0434: " + entity.getAirSupply() + "/300";
	}
}

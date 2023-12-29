package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class ReturnPlayerValueDebugOverlayDrinkPainProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "\u0416\u0438\u0434\u043A\u0430\u044F \u0431\u043E\u043B\u044C: " + (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).Drinked_Liquid_Pain;
	}
}

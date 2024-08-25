package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class NutritionalWindowReturnFoodProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		String result = "";
		result = ": \u042F \u0441\u044B\u0442\u044B\u0439";
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).food > 120) {
			result = ": \u042F \u043F\u0435\u0440\u0435\u0435\u043B!";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).food < 80) {
			result = ": \u041D\u043E\u0440\u043C\u0430\u043B\u044C\u043D\u043E";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).food < 60) {
			result = ": \u042F \u0431\u044B \u0447\u0435\u0433\u043E \u043D\u0438\u0431\u0443\u0434\u044C \u043F\u0435\u0440\u0435\u043A\u0443\u0441\u0438\u043B";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).food < 40) {
			result = ": \u042F \u0445\u043E\u0447\u0443 \u0435\u0441\u0442\u044C";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).food < 20) {
			result = ": \u0423\u043C\u0438\u0440\u0430\u044E \u0441 \u0433\u043E\u043B\u043E\u0434\u0430!";
		}
		return result;
	}
}

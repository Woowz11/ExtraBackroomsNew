package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class NurtitionalWindowReturnWaterProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		String result = "";
		result = ": \u042F \u043D\u0435 \u0445\u043E\u0447\u0443 \u043F\u0438\u0442\u044C";
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).water > 120) {
			result = ": \u042F \u043F\u0435\u0440\u0435\u043F\u0438\u043B!";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).water < 80) {
			result = ": \u041D\u043E\u0440\u043C\u0430\u043B\u044C\u043D\u043E";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).water < 60) {
			result = ": \u0412 \u0433\u043E\u0440\u043B\u0435 \u043F\u0435\u0440\u0448\u0438\u0442";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).water < 40) {
			result = ": \u042F \u0445\u043E\u0447\u0443 \u043F\u0438\u0442\u044C";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).water < 20) {
			result = ": \u0423 \u043C\u0435\u043D\u044F \u0441\u0438\u043B\u044C\u043D\u0430\u044F \u0436\u0430\u0436\u0434\u0430!";
		}
		return result;
	}
}

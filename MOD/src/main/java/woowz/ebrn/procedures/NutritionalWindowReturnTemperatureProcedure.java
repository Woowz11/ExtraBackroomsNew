package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class NutritionalWindowReturnTemperatureProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		String result = "";
		result = ": \u041A\u0410\u041A \u0416\u0415 \u0422\u0423\u0422 \u0425\u041E\u041B\u041E\u0414\u041D\u041E!!!";
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).temperature >= -20) {
			result = ": \u0425\u043E\u043B\u043E\u0434\u043D\u043E \u0442\u0443\u0442!!";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).temperature >= -5) {
			result = ": \u041F\u0440\u043E\u0441\u0442\u0443\u0434\u0438\u0442\u044C\u0441\u044F \u043C\u043E\u0436\u043D\u043E!";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).temperature >= 0) {
			result = ": \u041F\u0440\u043E\u0445\u043B\u0430\u0434\u043D\u043E \u0442\u0443\u0442";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).temperature >= 20) {
			result = ": \u041D\u043E\u0440\u043C\u0430\u043B\u044C\u043D\u0430\u044F \u0442\u0435\u043C\u043F\u0435\u0440\u0430\u0442\u0443\u0440\u0430";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).temperature >= 30) {
			result = ": \u0416\u0430\u0440\u043A\u043E\u0432\u0430\u0442\u043E \u0442\u0443\u0442";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).temperature >= 45) {
			result = ": \u041E\u0447\u0435\u043D\u044C \u0436\u0430\u0440\u043A\u043E \u0442\u0443\u0442!";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).temperature >= 60) {
			result = ": \u041A\u0430\u043A \u0432 \u0441\u0430\u0443\u043D\u0435!!";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).temperature >= 100) {
			result = ": \u041C\u041D\u0415 \u041A\u041E\u0416\u0423 \u041E\u0411\u0416\u0418\u0413\u0410\u0415\u0422!!!";
		}
		return result;
	}
}

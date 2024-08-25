package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class NutritionalWindowReturnSickProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		String result = "";
		String result2 = "";
		boolean alrhas = false;
		boolean alrhas2 = false;
		result = "\u0423 \u0432\u0430\u0448\u0435\u0433\u043E \u043F\u0435\u0440\u0441\u043E\u043D\u0430\u0436\u0430 \u043D\u0435\u0442 \u043F\u0440\u043E\u0431\u043B\u0435\u043C";
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).sick_nutallergy) {
			result = "\u0423 \u0432\u0430\u0448\u0435\u0433\u043E \u043F\u0435\u0440\u0441\u043E\u043D\u0430\u0436\u0430 \u0430\u043B\u043B\u0435\u0440\u0433\u0438\u044F \u043D\u0430 \u043E\u0440\u0435\u0445\u0438!";
			result2 = "\u0410\u043B\u0435\u0440\u0433.";
			alrhas = true;
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).sick_fat) {
			result = "\u0412\u0430\u0448 \u043F\u0435\u0440\u0441\u043E\u043D\u0430\u0436 \u0442\u043E\u043B\u0441\u0442\u044B\u0439!";
			if (alrhas) {
				alrhas2 = true;
			}
			result2 = result2 + "" + (alrhas ? ", " : "") + "\u0422\u043E\u043B\u0441\u0442.";
			alrhas = true;
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).sick_diabetes) {
			result = "\u0423 \u0432\u0430\u0448\u0435\u0433\u043E \u043F\u0435\u0440\u0441\u043E\u043D\u0430\u0436\u0430 \u0434\u0438\u0430\u0431\u0435\u0442!";
			if (alrhas) {
				alrhas2 = true;
			}
			result2 = result2 + "" + (alrhas ? ", " : "") + "\u0414\u0438\u0430\u0431.";
			alrhas = true;
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).sick_myopic) {
			result = "\u0412\u0430\u0448 \u043F\u0435\u0440\u0441\u043E\u043D\u0430\u0436 \u0431\u043B\u0438\u0437\u043E\u0440\u0443\u043A\u0438\u0439!";
			if (alrhas) {
				alrhas2 = true;
			}
			result2 = result2 + "" + (alrhas ? ", " : "") + "\u0411\u043B\u0438\u0437.";
			alrhas = true;
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).sick_heightfear) {
			result = "\u0412\u0430\u0448 \u043F\u0435\u0440\u0441\u043E\u043D\u0430\u0436 \u0431\u043E\u0438\u0442\u0441\u044F \u0432\u044B\u0441\u043E\u0442\u044B!";
			if (alrhas) {
				alrhas2 = true;
			}
			result2 = result2 + "" + (alrhas ? ", " : "") + "\u0411\u0412\u044B\u0441\u043E\u0442.";
			alrhas = true;
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).sick_nicotine) {
			result = "\u0412\u0430\u0448 \u043F\u0435\u0440\u0441\u043E\u043D\u0430\u0436 \u0437\u0430\u0432\u0438\u0441\u0438\u043C \u043A \u043D\u0438\u043A\u043E\u0442\u0438\u043D\u0443!";
			if (alrhas) {
				alrhas2 = true;
			}
			result2 = result2 + "" + (alrhas ? ", " : "") + "\u041A\u0443\u0440\u0438\u043B.";
			alrhas = true;
		}
		return alrhas2 ? "\u0412\u0430\u0448 \u043F\u0435\u0440\u0441\u043E\u043D\u0430\u0436 (" + result2 + ")" : result;
	}
}

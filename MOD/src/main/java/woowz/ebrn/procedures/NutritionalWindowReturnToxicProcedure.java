package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class NutritionalWindowReturnToxicProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		String result = "";
		result = ": \u042F \u043D\u0435 \u043C\u043E\u0433\u0443 \u0442\u0430\u043A \u0431\u043E\u043B\u044C\u0448\u0435!";
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).intoxication < 80) {
			result = ": \u041C\u043D\u0435 \u043D\u0443\u0436\u043D\u044B \u043B\u0435\u043A\u0430\u0440\u0441\u0442\u0432\u0430...";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).intoxication < 60) {
			result = ": \u041C\u0435\u043D\u044F \u0441\u0435\u0439\u0447\u0430\u0441 \u0432\u044B\u0440\u0432\u0435\u0442!";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).intoxication < 40) {
			result = ": \u0416\u0438\u0432\u043E\u0442 \u0431\u043E\u043B\u0438\u0442...";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).intoxication < 20) {
			result = ": \u042F \u0437\u0434\u043E\u0440\u043E\u0432";
		}
		return result;
	}
}

package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class NutritionalWindowReturnVitamineProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		String result = "";
		result = ": \u041D\u0430 \u043C\u043D\u0435 \u043B\u0435\u0436\u0438\u0442 \u043B\u0451\u0433\u043A\u0438\u0439 \u0437\u0430\u0433\u0430\u0440";
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).vitamine_c < 80) {
			result = ": \u042F \u0441\u043A\u0443\u0447\u0430\u044E \u043F\u043E \u0441\u043E\u043B\u043D\u0435\u0447\u043D\u043E\u043C\u0443 \u0441\u0432\u0435\u0442\u0443(";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).vitamine_c < 60) {
			result = ": \u042F \u043A\u0430\u043A\u043E\u0439-\u0442\u043E \u0431\u043B\u0435\u0434\u043D\u044B\u0439";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).vitamine_c < 40) {
			result = ": \u0427\u0443\u0432\u0441\u0442\u0432\u0443\u044E \u0441\u0435\u0431\u044F \u043F\u043B\u043E\u0445\u043E...";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).vitamine_c < 20) {
			result = ": \u041F\u041E\u0427\u0415\u041C\u0423 \u0423 \u041C\u0415\u041D\u042F \u041A\u041E\u0416\u0410 \u0416\u0401\u041B\u0422\u0410\u042F?!";
		}
		return result;
	}
}

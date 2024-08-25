package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class NutritionalWindowReturnMentalProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		String result = "";
		result = ": \u042F \u0447\u0443\u0432\u0441\u0442\u0432\u0443\u044E \u0441\u0435\u0431\u044F \u043D\u043E\u0440\u043C\u0430\u043B\u044C\u043D\u043E";
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).mental < 80) {
			result = ": \u0427\u0442\u043E-\u0442\u043E \u0437\u0434\u0435\u0441\u044C \u043D\u0435 \u0442\u0430\u043A...";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).mental < 60) {
			result = ": \u041C\u043D\u0435 \u043E\u0434\u0438\u043D\u043E\u043A\u043E \u0438 \u0433\u0440\u0443\u0441\u0442\u043D\u043E...";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).mental < 40) {
			result = ": \u041A\u0430\u043A \u043C\u0435\u043D\u044F \u0432\u0441\u0451 \u0437\u0430\u0435\u0431\u0430\u043B\u043E...";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).mental < 20) {
			result = ": \u00A71\u00A7k\u041F\u0421\u0418\u0425\u041E\u041B\u041E\u0413\u0418\u0427\u0415\u0421\u041A\u0418\u0419_\u0425\u041E\u0420\u0420\u041E\u0420";
		}
		return result;
	}
}

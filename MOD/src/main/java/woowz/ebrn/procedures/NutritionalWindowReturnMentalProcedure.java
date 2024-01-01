package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class NutritionalWindowReturnMentalProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		String result = "";
		result = ": \u042F \u0437\u0434\u043E\u0440\u043E\u0432";
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).mental < 80) {
			result = ": \u041C\u043D\u0435 \u0433\u0440\u0443\u0441\u0442\u043D\u043E...";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).mental < 60) {
			result = ": \u042F \u0441\u043B\u044B\u0448\u0430\u043B \u043A\u0430\u043A\u043E\u0439-\u0442\u043E \u0437\u0432\u0443\u043A!";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).mental < 40) {
			result = ": \u0413\u0434\u0435 \u044F!!!";
		}
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).mental < 20) {
			result = ": \u041E\u041D\u0418 \u0417\u0414\u0415\u0421\u042C, \u042F \u0418\u0425 \u0421\u041B\u042B\u0428\u0423!";
		}
		return result;
	}
}

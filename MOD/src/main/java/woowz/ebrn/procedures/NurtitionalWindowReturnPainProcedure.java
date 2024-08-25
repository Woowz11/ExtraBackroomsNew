package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class NurtitionalWindowReturnPainProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		double pain = 0;
		pain = (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).pain_level;
		return ": " + (pain <= 0
				? "\u0427\u0443\u0432\u0441\u0442\u0432\u0443\u044E \u0441\u0435\u0431\u044F \u0445\u043E\u0440\u043E\u0448\u043E"
				: (pain <= 10)
						? "\u0421\u043B\u0435\u0433\u043A\u0430 \u0449\u0438\u043F\u0438\u0442"
						: (pain <= 20)
								? "\u0421\u043B\u0435\u0433\u043A\u0430 \u043F\u043E\u0431\u0430\u043B\u0438\u0432\u0430\u0435\u0442"
								: (pain <= 30)
										? "\u041F\u043E\u0431\u0430\u043B\u0438\u0432\u0430\u0435\u0442"
										: (pain <= 40)
												? "\u0411\u043E\u043B\u0438\u0442"
												: (pain <= 50)
														? "\u041E\u0447\u0435\u043D\u044C \u0431\u043E\u043B\u044C\u043D\u043E"
														: (pain <= 60)
																? "\u041E\u0447\u0435\u043D\u044C \u0441\u0438\u043B\u044C\u043D\u043E \u0431\u043E\u043B\u0438\u0442"
																: (pain <= 70)
																		? "\u041D\u0435\u0432\u044B\u043D\u043E\u0441\u0438\u043C\u0430\u044F \u0431\u043E\u043B\u044C"
																		: (pain <= 80)
																				? "\u041E\u0427\u0415\u041D\u042C \u0421\u0418\u041B\u042C\u041D\u041E \u0412\u0421\u0401 \u0411\u041E\u041B\u0418\u0422"
																				: (pain <= 90)
																						? "\u042F \u041D\u0415 \u041C\u041E\u0413\u0423 \u0422\u0410\u041A! \u041E\u0427\u0415\u041D\u042C \u0412\u0421\u0401 \u0411\u041E\u041B\u0418\u0422"
																						: (pain < 100)
																								? "\u041E\u0427\u0415\u041D\u042C \u0421\u0418\u041B\u042C\u041D\u041E \u0411\u041E\u041B\u0418\u0422! \u042F \u0421\u0415\u0419\u0427\u0410\u0421 \u0421\u041E\u0417\u041D\u0410\u041D\u0418\u0415 \u041F\u041E\u0422\u0415\u0420\u042F\u042E"
																								: "\u0423\u0411\u0415\u0419\u0422\u0415 \u041C\u0415\u041D\u042F!!!");
	}
}

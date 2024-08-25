package woowz.ebrn.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

public class NutritionalWindowReturnHealthProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		String result = "";
		double health = 0;
		health = ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) / (entity instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1)) * 100;
		result = ": \u042F \u043F\u043E\u043B\u043E\u043D \u0441\u0438\u043B";
		if (health < 80) {
			result = ": \u0427\u0443\u0432\u0441\u0442\u0432\u0443\u044E \u0441\u0435\u0431\u044F \u0443\u0441\u0442\u0430\u0432\u0448\u0438\u043C";
		}
		if (health < 60) {
			result = ": \u041C\u043D\u0435 \u043F\u043B\u043E\u0445\u043E!";
		}
		if (health < 40) {
			result = ": \u041C\u043D\u0435 \u043A\u0430\u0436\u0435\u0442\u0441\u044F \u044F \u0442\u0430\u043A \u043D\u0435 \u043F\u0440\u043E\u0442\u044F\u043D\u0443";
		}
		if (health < 20) {
			result = ": \u042F \u0434\u0443\u043C\u0430\u044E \u044F \u0443\u043C\u0440\u0443...";
		}
		return result;
	}
}

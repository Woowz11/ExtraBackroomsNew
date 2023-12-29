package woowz.ebrn.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

public class ReturnPlayerValueDebugOverlayHealthProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "\u0417\u0434\u043E\u0440\u043E\u0432\u044C\u0435: " + Math.round(entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) + "/" + Math.round(entity instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1);
	}
}

package woowz.ebrn.procedures;

import net.minecraft.world.entity.Entity;

public class ReturnGPSCordsProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "Coordinates: " + new java.text.DecimalFormat("########").format(entity.getX()) + ":" + new java.text.DecimalFormat("########").format(entity.getY()) + ":" + new java.text.DecimalFormat("########").format(entity.getZ());
	}
}

package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

public class ReturnGPSCordsProcedure {
	public static String execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return "";
		return "Coordinates: " + new java.text.DecimalFormat("########").format(entity.getX() + EbrModVariables.MapVariables.get(world).GPS_Random) + ":"
				+ new java.text.DecimalFormat("########").format(entity.getY() + EbrModVariables.MapVariables.get(world).GPS_Random) + ":"
				+ new java.text.DecimalFormat("########").format(entity.getZ() + EbrModVariables.MapVariables.get(world).GPS_Random);
	}
}

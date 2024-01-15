package woowz.ebrn.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class ReturnPlayerValueDebugOverlayLightPowerProcedure {
	public static String execute(LevelAccessor world, double x, double y, double z) {
		return "\u041E\u0441\u0432\u0435\u0449\u0430\u0435\u043C\u043E\u0441\u0442\u044C: " + world.getMaxLocalRawBrightness(BlockPos.containing(Math.round(x), Math.round(y) + 1, Math.round(z)));
	}
}

package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.level.LevelAccessor;

public class OverlayWarningTexturePackProcedure {
	public static boolean execute(LevelAccessor world) {
		return EbrModVariables.MapVariables.get(world).ShowOvelayWarnings;
	}
}

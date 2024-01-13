package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraftforge.fml.ModList;

import net.minecraft.world.level.LevelAccessor;

public class OverlayWarningOptifineProcedure {
	public static boolean execute(LevelAccessor world) {
		return !ModList.get().isLoaded("optifine") && EbrModVariables.MapVariables.get(world).ShowOvelayWarnings;
	}
}

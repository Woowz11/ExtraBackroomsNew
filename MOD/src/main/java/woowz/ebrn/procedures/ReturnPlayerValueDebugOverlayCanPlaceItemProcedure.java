package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.entity.Entity;

public class ReturnPlayerValueDebugOverlayCanPlaceItemProcedure {
	public static String execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return "";
		double n = 0;
		n = ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).LookedPosition).x();
		n = (world.getLevelData().getGameRules().getInt(GameRules.RULE_RANDOMTICKING));
		return "\u041C\u043E\u0436\u043D\u043E \u043A\u043B\u0430\u0441\u0442\u044C \u043F\u0440\u0435\u0434\u043C\u0435\u0442: "
				+ CanPlaceItemReturnProcedure.execute(world, ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).LookedPosition).x(),
						((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).LookedPosition).y(),
						((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).LookedPosition).z());
	}
}

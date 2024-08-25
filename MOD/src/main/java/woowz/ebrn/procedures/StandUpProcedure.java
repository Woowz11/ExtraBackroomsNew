package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class StandUpProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		{
			boolean _setval = false;
			entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
				capability.pose_lay = _setval;
				capability.syncPlayerVariables(entity);
			});
		}
		{
			boolean _setval = false;
			entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
				capability.pose_sit = _setval;
				capability.syncPlayerVariables(entity);
			});
		}
	}
}

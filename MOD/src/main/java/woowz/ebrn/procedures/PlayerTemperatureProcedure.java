package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;

public class PlayerTemperatureProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		double result = 0;
		result = 20;
		{
			double _setval = result;
			entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
				capability.temperature = _setval;
				capability.syncPlayerVariables(entity);
			});
		}
	}
}

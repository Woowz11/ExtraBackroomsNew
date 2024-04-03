package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;

public class PillProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		double rand = 0;
		rand = Mth.nextInt(RandomSource.create(), 0, 3);
		if (rand == 0) {
			if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).survival) {
				{
					double _setval = (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).PillsEaten + 200;
					entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
						capability.PillsEaten = _setval;
						capability.syncPlayerVariables(entity);
					});
				}
			}
		} else if (rand == 1) {
			PillBrownProcedure.execute(entity);
		} else if (rand == 2) {
			PillOrangeProcedure.execute(entity);
		} else if (rand == 3) {
			PillRedProcedure.execute(entity);
		}
	}
}

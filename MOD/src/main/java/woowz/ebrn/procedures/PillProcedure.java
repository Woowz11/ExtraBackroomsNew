package woowz.ebrn.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;

public class PillProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		double rand = 0;
		rand = Mth.nextInt(RandomSource.create(), 0, 2);
		if (rand == 1) {
			PillBrownProcedure.execute(entity);
		} else if (rand == 2) {
			PillOrangeProcedure.execute(entity);
		}
	}
}

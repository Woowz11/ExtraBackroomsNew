package woowz.ebrn.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;

public class EntitiesSpawnProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		double x_pos = 0;
		double y_pos = 0;
		double z_pos = 0;
		boolean spawn = false;
		boolean find_floor = false;
		if (!world.isClientSide()) {
			for (int index0 = 0; index0 < 32; index0++) {
				x_pos = Math.round(x) + Mth.nextInt(RandomSource.create(), -30, 30);
				y_pos = Math.round(y) + Mth.nextInt(RandomSource.create(), -30, 30);
				z_pos = Math.round(z) + Mth.nextInt(RandomSource.create(), -30, 30);
				if (!(y_pos <= 0 || y_pos >= 255)) {
					for (int index1 = 0; index1 < 10; index1++) {
						if (!find_floor) {
							if (CheckEntitiesFloorProcedure.execute(world, x_pos, y_pos - 1, z_pos)) {
								SpawnEntityProcedure.execute(world, x_pos, y_pos, z_pos);
								find_floor = true;
								spawn = true;
								break;
							} else {
								y_pos = y - 1;
							}
						}
					}
					if (spawn) {
						break;
					}
				}
			}
		}
	}
}

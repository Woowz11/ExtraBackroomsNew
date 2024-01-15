package woowz.ebrn.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

public class SpawnEntitiesCommandProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		EntitiesSpawnProcedure.execute(world, (entity.getX()), (entity.getY()), (entity.getZ()));
	}
}

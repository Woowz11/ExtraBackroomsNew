package woowz.ebrn.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

public class UpdateInventoryProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		UpdatePlayerInventoryItemsProcedure.execute(world, x, y, z, entity);
	}
}

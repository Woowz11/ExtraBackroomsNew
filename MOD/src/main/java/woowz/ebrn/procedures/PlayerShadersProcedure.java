package woowz.ebrn.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

public class PlayerShadersProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		PlayerShadersMyopicProcedure.execute(world, entity);
	}
}

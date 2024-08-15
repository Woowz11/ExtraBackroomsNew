package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.Entity;

public class PlayerPosesProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).pose_lay) {
			entity.setPose(Pose.SWIMMING);
		}
	}
}

package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;
import woowz.ebrn.init.EbrModMobEffects;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

public class PlayerSurvivalUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof Player _player)
			_player.getFoodData().setSaturation(10);
		if (entity instanceof Player _player)
			_player.getFoodData()
					.setFoodLevel((int) ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).mental > 20
							&& ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).food < 30
									|| (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).water < 30
									|| (entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) / (entity instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1) < 0.3
									|| (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).vitamine_c < 30
									|| (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).temperature > 60
									|| (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).temperature < -20
									|| (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).intoxication > 70
									|| (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).pain_level > 80
									|| entity instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(EbrModMobEffects.DYSPNEA.get())
									|| (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).broken_leg
									|| entity instanceof LivingEntity _livEnt4 && _livEnt4.hasEffect(EbrModMobEffects.BROKEN_LEG.get())) ? 4 : 10));
		PlayerTemperatureProcedure.execute(world, y, entity);
		PlayerProblemsProcedure.execute(world, x, y, z, entity);
		PlayerNutritionalProcedure.execute(world, x, y, z, entity);
		NutritionalDebaffsProcedure.execute(world, x, y, z, entity);
		PainDebaffsProcedure.execute(world, x, y, z, entity);
		UpdateInventoryProcedure.execute(world, x, y, z, entity);
		PlayerPosesProcedure.execute(world, x, y, z, entity);
		PlayerFallToWaterProcedure.execute(world, x, y, z, entity);
		BrokenLegProcedureProcedure.execute(world, x, y, z, entity);
	}
}

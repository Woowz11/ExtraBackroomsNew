package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;
import woowz.ebrn.init.EbrModMobEffects;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

public class BrokenLegProcedureProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(EbrModMobEffects.BROKEN_LEG.get())) {
			if (!entity.isVisuallySwimming()) {
				if (Math.random() > 0.9 && (Math.abs((entity.getDeltaMovement()).x()) > 0.0025 || Math.max(entity.getDeltaMovement().y(), 0) > 0.0025 || Math.abs((entity.getDeltaMovement()).z()) > 0.0025)) {
					{
						double _setval = (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).pain_level + 5;
						entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.pain_level = _setval;
							capability.syncPlayerVariables(entity);
						});
					}
				}
				if (!(entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).pose_sit) {
					if (RandomProcedure.execute() > 0.99) {
						{
							boolean _setval = true;
							entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
								capability.pose_lay = _setval;
								capability.syncPlayerVariables(entity);
							});
						}
						if (world instanceof ServerLevel _level)
							_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
									"title @p actionbar [\"\u042F \u0443\u043F\u0430\u043B!\"]");
					}
				}
			}
		}
	}
}

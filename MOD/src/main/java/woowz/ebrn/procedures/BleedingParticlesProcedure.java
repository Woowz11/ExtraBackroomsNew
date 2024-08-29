package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

public class BleedingParticlesProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (!world.isClientSide()) {
			if (entity instanceof Player) {
				if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).survival) {
					if ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) != 0) {
						if (Math.random() > 0.5) {
							if (world instanceof ServerLevel _level)
								_level.getServer().getCommands().performPrefixedCommand(
										new CommandSourceStack(CommandSource.NULL,
												new Vec3((entity.getX() + Mth.nextDouble(RandomSource.create(), -0.1, 0.1)), (entity.getY() + (entity.isVisuallySwimming() ? 0.25 : 1) + Mth.nextDouble(RandomSource.create(), -0.25, 0.25)),
														(entity.getZ() + Mth.nextDouble(RandomSource.create(), -0.1, 0.1))),
												Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
										"particle ebr:blood ~ ~ ~ 0 0 0 0.025 1");
						}
					}
				}
			}
		}
	}
}

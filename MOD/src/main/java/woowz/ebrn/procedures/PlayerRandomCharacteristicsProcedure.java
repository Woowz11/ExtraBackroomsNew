package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

public class PlayerRandomCharacteristicsProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		String result = "";
		double rand = 0;
		if (!world.isClientSide()) {
			result = "normal";
			if (Math.random() > 0.7) {
				rand = Mth.nextInt(RandomSource.create(), 1, 6);
				if (rand == 1) {
					result = "nut_allergy";
					if (world instanceof ServerLevel _level)
						_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
								"title @p actionbar [\"\u0423 \u0432\u0430\u0448\u0435\u0433\u043E \u043F\u0435\u0440\u0441\u043E\u043D\u0430\u0436\u0430 \u0430\u043B\u043B\u0435\u0440\u0433\u0438\u044F \u043D\u0430 \u043E\u0440\u0435\u0445\u0438!\"]");
					{
						boolean _setval = true;
						entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.sick_nutallergy = _setval;
							capability.syncPlayerVariables(entity);
						});
					}
				} else if (rand == 2) {
					result = "fat";
					if (world instanceof ServerLevel _level)
						_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
								"title @p actionbar [\"\u0412\u0430\u0448 \u043F\u0435\u0440\u0441\u043E\u043D\u0430\u0436 \u0438\u043C\u0435\u0435\u0442 \u043F\u0440\u043E\u0431\u043B\u0435\u043C\u044B \u0441 \u0432\u0435\u0441\u043E\u043C!\"]");
					{
						boolean _setval = true;
						entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.sick_fat = _setval;
							capability.syncPlayerVariables(entity);
						});
					}
				} else if (rand == 3) {
					result = "diabetes";
					if (world instanceof ServerLevel _level)
						_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
								"title @p actionbar [\"\u0423 \u0432\u0430\u0448\u0435\u0433\u043E \u043F\u0435\u0440\u0441\u043E\u043D\u0430\u0436\u0430 \u0434\u0438\u0430\u0431\u0435\u0442!\"]");
					{
						boolean _setval = true;
						entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.sick_diabetes = _setval;
							capability.syncPlayerVariables(entity);
						});
					}
				} else if (rand == 4) {
					result = "myopic";
					if (world instanceof ServerLevel _level)
						_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
								"title @p actionbar [\"\u0412\u0430\u0448 \u043F\u0435\u0440\u0441\u043E\u043D\u0430\u0436 \u0431\u043B\u0438\u0437\u043E\u0440\u0443\u043A\u0438\u0439!\"]");
					{
						boolean _setval = true;
						entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.sick_myopic = _setval;
							capability.syncPlayerVariables(entity);
						});
					}
				} else if (rand == 5) {
					result = "hightfear";
					if (world instanceof ServerLevel _level)
						_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
								"title @p actionbar [\"\u0412\u0430\u0448 \u043F\u0435\u0440\u0441\u043E\u043D\u0430\u0436 \u0431\u043E\u0438\u0442\u0441\u044F \u0432\u044B\u0441\u043E\u0442\u044B!\"]");
					{
						boolean _setval = true;
						entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.sick_heightfear = _setval;
							capability.syncPlayerVariables(entity);
						});
					}
				} else {
					result = "nicotine";
					if (world instanceof ServerLevel _level)
						_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
								"title @p actionbar [\"\u0423 \u0432\u0430\u0448\u0435\u0433\u043E \u043F\u0435\u0440\u0441\u043E\u043D\u0430\u0436\u0430 \u0437\u0430\u0432\u0438\u0441\u0438\u043C\u043E\u0441\u0442\u044C \u043A \u043D\u0438\u043A\u043E\u0442\u0438\u043D\u0443!\"]");
					{
						boolean _setval = true;
						entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.sick_nicotine = _setval;
							capability.syncPlayerVariables(entity);
						});
					}
				}
			}
			if ((result).equals("normal")) {
				if (world instanceof ServerLevel _level)
					_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
							"title @p actionbar [\"\u0412\u0430\u0448 \u043F\u0435\u0440\u0441\u043E\u043D\u0430\u0436 \u0437\u0434\u043E\u0440\u043E\u0432\u044B\u0439!\"]");
			}
		}
	}
}

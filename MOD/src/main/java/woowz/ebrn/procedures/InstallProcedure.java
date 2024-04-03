package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import java.util.ArrayList;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.BoolArgumentType;

public class InstallProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		if (world instanceof ServerLevel _level)
			_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
					"/xp @a set 0 levels");
		world.getLevelData().getGameRules().getRule(GameRules.RULE_DOMOBLOOT).set(false, world.getServer());
		if (world instanceof ServerLevel _level)
			_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
					"/kill @e[type=!minecraft:player]");
		world.getLevelData().getGameRules().getRule(GameRules.RULE_DOMOBLOOT).set(true, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_DOMOBSPAWNING).set(false, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_ANNOUNCE_ADVANCEMENTS).set(false, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_COMMANDBLOCKOUTPUT).set(false, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_DISABLE_RAIDS).set(true, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_DOFIRETICK).set(false, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_DOINSOMNIA).set(false, world.getServer());
		world.getLevelData().setRaining(false);
		world.getLevelData().getGameRules().getRule(GameRules.RULE_WEATHER_CYCLE).set(false, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_MOBGRIEFING).set(false, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_MAX_ENTITY_CRAMMING).set(0, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_NATURAL_REGENERATION).set(false, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_RANDOMTICKING).set((int) (BoolArgumentType.getBool(arguments, "build") ? 0 : 128), world.getServer());
		EbrModVariables.MapVariables.get(world).public_ebr = !BoolArgumentType.getBool(arguments, "build");
		EbrModVariables.MapVariables.get(world).syncData(world);
		world.getLevelData().getGameRules().getRule(GameRules.RULE_REDUCEDDEBUGINFO).set((BoolArgumentType.getBool(arguments, "public") && !BoolArgumentType.getBool(arguments, "build")), world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_SHOWDEATHMESSAGES).set((!BoolArgumentType.getBool(arguments, "public")), world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_SPAWN_RADIUS).set(0, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_SPECTATORSGENERATECHUNKS).set(true, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_DO_TRADER_SPAWNING).set(false, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_DO_PATROL_SPAWNING).set(false, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_DO_PATROL_SPAWNING).set(false, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_UNIVERSAL_ANGER).set(true, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_WATER_SOURCE_CONVERSION).set(false, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_DO_VINES_SPREAD).set(false, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_DO_WARDEN_SPAWNING).set(false, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_LAVA_SOURCE_CONVERSION).set(false, world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_COMMAND_MODIFICATION_BLOCK_LIMIT).set((int) (BoolArgumentType.getBool(arguments, "build") ? 2000000 : 64000), world.getServer());
		world.getLevelData().getGameRules().getRule(GameRules.RULE_SNOW_ACCUMULATION_HEIGHT).set(0, world.getServer());
		if (world instanceof ServerLevel _level)
			_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "difficulty hard");
		if (world instanceof Level _level) {
			PlayerTeam _pt = _level.getScoreboard().getPlayerTeam("ebr");
			if (_pt != null)
				_level.getScoreboard().removePlayerTeam(_pt);
		}
		if (world instanceof Level _level)
			_level.getScoreboard().addPlayerTeam("ebr");
		if (world instanceof ServerLevel _level)
			_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
					"team modify ebr displayName Survivalist");
		if (world instanceof ServerLevel _level)
			_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
					"team modify ebr friendlyFire true");
		if (world instanceof ServerLevel _level)
			_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
					"team modify ebr seeFriendlyInvisibles false");
		if (world instanceof ServerLevel _level)
			_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
					"team modify ebr nametagVisibility never");
		if (world instanceof ServerLevel _level)
			_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
					"team modify ebr deathMessageVisibility never");
		if (world instanceof ServerLevel _level)
			_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
					"team modify ebr collisionRule always");
		if (world instanceof ServerLevel _level)
			_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
					"team modify ebr color gold");
		for (Entity entityiterator : new ArrayList<>(world.players())) {
			{
				Entity _entityTeam = entityiterator;
				PlayerTeam _pt = _entityTeam.level.getScoreboard().getPlayerTeam("ebr");
				if (_pt != null) {
					if (_entityTeam instanceof Player _player)
						_entityTeam.level.getScoreboard().addPlayerToTeam(_player.getGameProfile().getName(), _pt);
					else
						_entityTeam.level.getScoreboard().addPlayerToTeam(_entityTeam.getStringUUID(), _pt);
				}
			}
		}
		EbrModVariables.MapVariables.get(world).Installed = true;
		EbrModVariables.MapVariables.get(world).syncData(world);
		EbrModVariables.MapVariables.get(world).ShowOvelayWarnings = !BoolArgumentType.getBool(arguments, "build");
		EbrModVariables.MapVariables.get(world).syncData(world);
		EbrModVariables.MapVariables.get(world).GPS_Random = Mth.nextInt(RandomSource.create(), -1000, 1000);
		EbrModVariables.MapVariables.get(world).syncData(world);
		if (entity instanceof Player _player && !_player.level.isClientSide())
			_player.displayClientMessage(Component.literal("\u00A7aExtraBackrooms \u0443\u0441\u043F\u0435\u0448\u043D\u043E \u0443\u0441\u0442\u0430\u043D\u043E\u0432\u043B\u0435\u043D \u0432 \u043C\u0438\u0440!"), false);
	}
}

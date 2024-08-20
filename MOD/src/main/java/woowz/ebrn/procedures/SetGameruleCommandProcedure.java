package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.arguments.BoolArgumentType;

public class SetGameruleCommandProcedure {
	public static void execute(LevelAccessor world, CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		String gamerule = "";
		boolean bool = false;
		boolean found = false;
		bool = BoolArgumentType.getBool(arguments, "bool");
		gamerule = (StringArgumentType.getString(arguments, "gamerule")).toLowerCase();
		if ((gamerule).equals("accessitems")) {
			EbrModVariables.MapVariables.get(world).GAMERULE_ACCESSITEMS = bool;
			EbrModVariables.MapVariables.get(world).syncData(world);
			found = true;
		}
		if (found) {
			if (bool) {
				if (entity instanceof Player _player && !_player.level.isClientSide())
					_player.displayClientMessage(Component.literal(
							("\u00A7a\u0423\u0441\u043F\u0435\u0448\u043D\u043E \u0443\u0441\u0442\u0430\u043D\u043E\u0432\u043B\u0435\u043D\u043E [true] \u043D\u0430 \u0438\u0433\u0440\u043E\u0432\u043E\u0435 \u043F\u0440\u0430\u0432\u0438\u043B\u043E [\u00A72"
									+ StringArgumentType.getString(arguments, "gamerule") + "\u00A7a]")),
							false);
			} else {
				if (entity instanceof Player _player && !_player.level.isClientSide())
					_player.displayClientMessage(Component.literal(
							("\u00A7a\u0423\u0441\u043F\u0435\u0448\u043D\u043E \u0443\u0441\u0442\u0430\u043D\u043E\u0432\u043B\u0435\u043D\u043E [false] \u043D\u0430 \u0438\u0433\u0440\u043E\u0432\u043E\u0435 \u043F\u0440\u0430\u0432\u0438\u043B\u043E [\u00A72"
									+ StringArgumentType.getString(arguments, "gamerule") + "\u00A7a]")),
							false);
			}
		} else {
			if (entity instanceof Player _player && !_player.level.isClientSide())
				_player.displayClientMessage(Component.literal(
						("\u00A7c\u041D\u0435 \u043F\u043E\u043B\u0443\u0447\u0438\u043B\u043E\u0441\u044C \u0443\u0441\u0442\u0430\u043D\u043E\u0432\u0438\u0442\u044C \u0438\u0433\u0440\u043E\u0432\u043E\u0435 \u043F\u0440\u0430\u0432\u0438\u043B\u043E [\u00A74"
								+ StringArgumentType.getString(arguments, "gamerule") + "\u00A7c], \u043F\u043E\u0442\u043E\u043C\u0443-\u0447\u0442\u043E \u043E\u043D\u043E \u043D\u0435 \u043D\u0430\u0439\u0434\u0435\u043D\u043E!")),
						false);
		}
	}
}

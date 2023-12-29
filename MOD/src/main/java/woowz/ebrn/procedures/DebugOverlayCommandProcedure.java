package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.DoubleArgumentType;

public class DebugOverlayCommandProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).debug_overlay_id == Math.round(DoubleArgumentType.getDouble(arguments, "id"))) {
			if (entity instanceof Player _player && !_player.level.isClientSide())
				_player.displayClientMessage(Component.literal("\u00A7c\u0423\u0436\u0435 \u0432\u044B\u0431\u0440\u0430\u043D \u044D\u0442\u043E\u0442 \u0430\u0439\u0434\u0438!"), false);
		} else {
			if (Math.round(DoubleArgumentType.getDouble(arguments, "id")) == -1) {
				if (entity instanceof Player _player && !_player.level.isClientSide())
					_player.displayClientMessage(
							Component.literal(
									"\u00A7a\u041E\u0442\u043A\u043B\u0430\u0434\u043A\u0430 \u0438\u043D\u0442\u0435\u0440\u0444\u0435\u0439\u0441 \u0443\u0441\u043F\u0435\u0448\u043D\u043E \u0432\u044B\u043A\u043B\u044E\u0447\u0435\u043D\u0430!"),
							false);
			} else {
				if (entity instanceof Player _player && !_player.level.isClientSide())
					_player.displayClientMessage(Component.literal("\u00A7a\u0423\u0441\u043F\u0435\u0448\u043D\u043E \u0438\u0437\u043C\u0435\u043D\u0435\u043D\u043E!"), false);
			}
		}
		{
			double _setval = Math.round(DoubleArgumentType.getDouble(arguments, "id"));
			entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
				capability.debug_overlay_id = _setval;
				capability.syncPlayerVariables(entity);
			});
		}
	}
}

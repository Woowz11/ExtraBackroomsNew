package woowz.ebrn.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.CommandSourceStack;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.DoubleArgumentType;

public class SetHealthCommandProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		try {
			for (Entity entityiterator : EntityArgument.getEntities(arguments, "plr")) {
				if (entity instanceof Player _player && !_player.level.isClientSide())
					_player.displayClientMessage(Component.literal(("\u00A7a\u0418\u0433\u0440\u043E\u043A\u0443 [\u00A72" + entityiterator.getDisplayName().getString()
							+ "\u00A7a] \u0437\u0434\u043E\u0440\u043E\u0432\u044C\u0435 \u0443\u0441\u0442\u0430\u043D\u043E\u0432\u043B\u0435\u043D\u043E \u043D\u0430 [\u00A72" + Math.round(DoubleArgumentType.getDouble(arguments, "health"))
							+ "\u00A7a]!")), false);
				if (entityiterator instanceof LivingEntity _entity)
					_entity.setHealth(Math.round(DoubleArgumentType.getDouble(arguments, "health")));
			}
		} catch (CommandSyntaxException e) {
			e.printStackTrace();
		}
	}
}

package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.CommandSourceStack;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;

public class SetPlayerValueFWMVIProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		String type = "";
		boolean found = false;
		if (("food").equals((StringArgumentType.getString(arguments, "type")).toLowerCase()) || ("f").equals((StringArgumentType.getString(arguments, "type")).toLowerCase())) {
			found = true;
			type = "f";
		}
		if (("water").equals((StringArgumentType.getString(arguments, "type")).toLowerCase()) || ("w").equals((StringArgumentType.getString(arguments, "type")).toLowerCase())) {
			found = true;
			type = "w";
		}
		if (("mental").equals((StringArgumentType.getString(arguments, "type")).toLowerCase()) || ("m").equals((StringArgumentType.getString(arguments, "type")).toLowerCase())) {
			found = true;
			type = "m";
		}
		if (("vitamine_c").equals((StringArgumentType.getString(arguments, "type")).toLowerCase()) || ("vitaminec").equals((StringArgumentType.getString(arguments, "type")).toLowerCase())
				|| ("vitamine").equals((StringArgumentType.getString(arguments, "type")).toLowerCase()) || ("c").equals((StringArgumentType.getString(arguments, "type")).toLowerCase())
				|| ("v").equals((StringArgumentType.getString(arguments, "type")).toLowerCase())) {
			found = true;
			type = "v";
		}
		if (("intoxication").equals((StringArgumentType.getString(arguments, "type")).toLowerCase()) || ("toxic").equals((StringArgumentType.getString(arguments, "type")).toLowerCase())
				|| ("t").equals((StringArgumentType.getString(arguments, "type")).toLowerCase()) || ("i").equals((StringArgumentType.getString(arguments, "type")).toLowerCase())) {
			found = true;
			type = "i";
		}
		if (("pain").equals((StringArgumentType.getString(arguments, "type")).toLowerCase()) || ("p").equals((StringArgumentType.getString(arguments, "type")).toLowerCase())) {
			found = true;
			type = "p";
		}
		if (found) {
			try {
				for (Entity entityiterator : EntityArgument.getEntities(arguments, "plr")) {
					if (("f").equals(type)) {
						if (entity instanceof Player _player && !_player.level.isClientSide())
							_player.displayClientMessage(Component.literal(("\u00A7a\u0418\u0433\u0440\u043E\u043A\u0443 [\u00A72" + entityiterator.getDisplayName().getString()
									+ "\u00A7a] \u043F\u0435\u0440\u0435\u043C\u0435\u043D\u043D\u0430\u044F [\u00A72\u0415\u0434\u0430\u00A7a] \u043F\u043E\u0441\u0442\u0430\u0432\u043B\u0435\u043D\u0430 \u043D\u0430 [\u00A72"
									+ DoubleArgumentType.getDouble(arguments, "value") + "\u00A7a]!")), false);
						{
							double _setval = DoubleArgumentType.getDouble(arguments, "value");
							entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
								capability.food = _setval;
								capability.syncPlayerVariables(entityiterator);
							});
						}
					} else if (("w").equals(type)) {
						if (entity instanceof Player _player && !_player.level.isClientSide())
							_player.displayClientMessage(Component.literal(("\u00A7a\u0418\u0433\u0440\u043E\u043A\u0443 [\u00A72" + entityiterator.getDisplayName().getString()
									+ "\u00A7a] \u043F\u0435\u0440\u0435\u043C\u0435\u043D\u043D\u0430\u044F [\u00A72\u0412\u043E\u0434\u0430\u00A7a] \u043F\u043E\u0441\u0442\u0430\u0432\u043B\u0435\u043D\u0430 \u043D\u0430 [\u00A72"
									+ DoubleArgumentType.getDouble(arguments, "value") + "\u00A7a]!")), false);
						{
							double _setval = DoubleArgumentType.getDouble(arguments, "value");
							entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
								capability.water = _setval;
								capability.syncPlayerVariables(entityiterator);
							});
						}
					} else if (("v").equals(type)) {
						if (entity instanceof Player _player && !_player.level.isClientSide())
							_player.displayClientMessage(Component.literal(("\u00A7a\u0418\u0433\u0440\u043E\u043A\u0443 [\u00A72" + entityiterator.getDisplayName().getString()
									+ "\u00A7a] \u043F\u0435\u0440\u0435\u043C\u0435\u043D\u043D\u0430\u044F [\u00A72\u0412\u0438\u0442\u0430\u043C\u0438\u043D \u0421\u00A7a] \u043F\u043E\u0441\u0442\u0430\u0432\u043B\u0435\u043D\u0430 \u043D\u0430 [\u00A72"
									+ DoubleArgumentType.getDouble(arguments, "value") + "\u00A7a]!")), false);
						{
							double _setval = DoubleArgumentType.getDouble(arguments, "value");
							entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
								capability.vitamine_c = _setval;
								capability.syncPlayerVariables(entityiterator);
							});
						}
					} else if (("m").equals(type)) {
						if (entity instanceof Player _player && !_player.level.isClientSide())
							_player.displayClientMessage(Component.literal(("\u00A7a\u0418\u0433\u0440\u043E\u043A\u0443 [\u00A72" + entityiterator.getDisplayName().getString()
									+ "\u00A7a] \u043F\u0435\u0440\u0435\u043C\u0435\u043D\u043D\u0430\u044F [\u00A72\u041F\u0441\u0438\u0445. \u0417\u0434\u043E\u0440\u043E\u0432\u044C\u0435\u00A7a] \u043F\u043E\u0441\u0442\u0430\u0432\u043B\u0435\u043D\u0430 \u043D\u0430 [\u00A72"
									+ DoubleArgumentType.getDouble(arguments, "value") + "\u00A7a]!")), false);
						{
							double _setval = DoubleArgumentType.getDouble(arguments, "value");
							entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
								capability.mental = _setval;
								capability.syncPlayerVariables(entityiterator);
							});
						}
					} else if (("i").equals(type)) {
						if (entity instanceof Player _player && !_player.level.isClientSide())
							_player.displayClientMessage(Component.literal(("\u00A7a\u0418\u0433\u0440\u043E\u043A\u0443 [\u00A72" + entityiterator.getDisplayName().getString()
									+ "\u00A7a] \u043F\u0435\u0440\u0435\u043C\u0435\u043D\u043D\u0430\u044F [\u00A72\u0422\u043E\u043A\u0441\u0438\u043D\u044B\u00A7a] \u043F\u043E\u0441\u0442\u0430\u0432\u043B\u0435\u043D\u0430 \u043D\u0430 [\u00A72"
									+ DoubleArgumentType.getDouble(arguments, "value") + "\u00A7a]!")), false);
						{
							double _setval = DoubleArgumentType.getDouble(arguments, "value");
							entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
								capability.intoxication = _setval;
								capability.syncPlayerVariables(entityiterator);
							});
						}
					} else {
						if (entity instanceof Player _player && !_player.level.isClientSide())
							_player.displayClientMessage(Component.literal(("\u00A7a\u0418\u0433\u0440\u043E\u043A\u0443 [\u00A72" + entityiterator.getDisplayName().getString()
									+ "\u00A7a] \u043F\u0435\u0440\u0435\u043C\u0435\u043D\u043D\u0430\u044F [\u00A72\u0411\u043E\u043B\u044C\u00A7a] \u043F\u043E\u0441\u0442\u0430\u0432\u043B\u0435\u043D\u0430 \u043D\u0430 [\u00A72"
									+ DoubleArgumentType.getDouble(arguments, "value") + "\u00A7a]!")), false);
						{
							double _setval = DoubleArgumentType.getDouble(arguments, "value");
							entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
								capability.pain_level = _setval;
								capability.syncPlayerVariables(entityiterator);
							});
						}
					}
				}
			} catch (CommandSyntaxException e) {
				e.printStackTrace();
			}
		} else {
			if (entity instanceof Player _player && !_player.level.isClientSide())
				_player.displayClientMessage(Component.literal(("\u00A7c\u041F\u043E\u0442\u0440\u0435\u0431\u043D\u043E\u0441\u0442\u044C \u043F\u043E\u0434 \u043D\u0430\u0437\u0432\u0430\u043D\u0438\u0435\u043C [\u00A74"
						+ (StringArgumentType.getString(arguments, "type")).toLowerCase() + "\u00A7c] \u043D\u0435 \u043D\u0430\u0439\u0434\u0435\u043D\u0430!")), false);
		}
	}
}

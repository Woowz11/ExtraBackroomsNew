package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;
import woowz.ebrn.init.EbrModMobEffects;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.CommandSourceStack;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.arguments.BoolArgumentType;

public class CommandSickProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		String result = "";
		boolean find = false;
		if (("all").equals((StringArgumentType.getString(arguments, "sick")).toLowerCase()) || ("*").equals((StringArgumentType.getString(arguments, "sick")).toLowerCase())) {
			result = "*";
			find = true;
		}
		if (("myopic").equals((StringArgumentType.getString(arguments, "sick")).toLowerCase()) || ("m").equals((StringArgumentType.getString(arguments, "sick")).toLowerCase())) {
			result = "m";
			find = true;
		}
		if (("allergy").equals((StringArgumentType.getString(arguments, "sick")).toLowerCase()) || ("nuts").equals((StringArgumentType.getString(arguments, "sick")).toLowerCase())
				|| ("a").equals((StringArgumentType.getString(arguments, "sick")).toLowerCase())) {
			result = "a";
			find = true;
		}
		if (("fat").equals((StringArgumentType.getString(arguments, "sick")).toLowerCase()) || ("f").equals((StringArgumentType.getString(arguments, "sick")).toLowerCase())) {
			result = "f";
			find = true;
		}
		if (("diabetes").equals((StringArgumentType.getString(arguments, "sick")).toLowerCase()) || ("d").equals((StringArgumentType.getString(arguments, "sick")).toLowerCase())) {
			result = "d";
			find = true;
		}
		if (("nicotine").equals((StringArgumentType.getString(arguments, "sick")).toLowerCase()) || ("n").equals((StringArgumentType.getString(arguments, "sick")).toLowerCase())) {
			result = "n";
			find = true;
		}
		if (("fear").equals((StringArgumentType.getString(arguments, "sick")).toLowerCase()) || ("height").equals((StringArgumentType.getString(arguments, "sick")).toLowerCase())
				|| ("h").equals((StringArgumentType.getString(arguments, "sick")).toLowerCase()) || ("heightfear").equals((StringArgumentType.getString(arguments, "sick")).toLowerCase())) {
			result = "h";
			find = true;
		}
		if (find) {
			if ((result).equals("m") || (result).equals("*")) {
				try {
					for (Entity entityiterator : EntityArgument.getEntities(arguments, "plr")) {
						{
							boolean _setval = BoolArgumentType.getBool(arguments, "bool");
							entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
								capability.sick_myopic = _setval;
								capability.syncPlayerVariables(entityiterator);
							});
						}
						if (BoolArgumentType.getBool(arguments, "bool")) {
							if (entity instanceof Player _player && !_player.level.isClientSide())
								_player.displayClientMessage(Component.literal(("\u00A7a\u0422\u0435\u043F\u0435\u0440\u044C \u0443 \u0438\u0433\u0440\u043E\u043A\u0430 [\u00A72" + entityiterator.getDisplayName().getString()
										+ "\u00A7a] \u0431\u043B\u0438\u0437\u043E\u0440\u0443\u043A\u043E\u0441\u0442\u044C!")), false);
						} else {
							if (entity instanceof Player _player && !_player.level.isClientSide())
								_player.displayClientMessage(Component.literal(("\u00A7a\u0422\u0435\u043F\u0435\u0440\u044C \u0443 \u0438\u0433\u0440\u043E\u043A\u0430 [\u00A72" + entityiterator.getDisplayName().getString()
										+ "\u00A7a] \u043D\u0435\u0442 \u0431\u043B\u0438\u0437\u043E\u0440\u0443\u043A\u043E\u0441\u0442\u0438!")), false);
							if (entity instanceof LivingEntity _entity)
								_entity.removeEffect(EbrModMobEffects.BLURRED_EYES.get());
						}
					}
				} catch (CommandSyntaxException e) {
					e.printStackTrace();
				}
			}
			if ((result).equals("a") || (result).equals("*")) {
				try {
					for (Entity entityiterator : EntityArgument.getEntities(arguments, "plr")) {
						{
							boolean _setval = BoolArgumentType.getBool(arguments, "bool");
							entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
								capability.sick_nutallergy = _setval;
								capability.syncPlayerVariables(entityiterator);
							});
						}
						{
							boolean _setval = false;
							entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
								capability.Eat_Nuts = _setval;
								capability.syncPlayerVariables(entityiterator);
							});
						}
						if (BoolArgumentType.getBool(arguments, "bool")) {
							if (entity instanceof Player _player && !_player.level.isClientSide())
								_player.displayClientMessage(Component.literal(("\u00A7a\u0422\u0435\u043F\u0435\u0440\u044C \u0443 \u0438\u0433\u0440\u043E\u043A\u0430 [\u00A72" + entityiterator.getDisplayName().getString()
										+ "\u00A7a] \u0435\u0441\u0442\u044C \u0430\u043B\u043B\u0435\u0440\u0433\u0438\u044F \u043D\u0430 \u043E\u0440\u0435\u0445\u0438!")), false);
						} else {
							if (entity instanceof Player _player && !_player.level.isClientSide())
								_player.displayClientMessage(Component.literal(("\u00A7a\u0422\u0435\u043F\u0435\u0440\u044C \u0443 \u0438\u0433\u0440\u043E\u043A\u0430 [\u00A72" + entityiterator.getDisplayName().getString()
										+ "\u00A7a] \u043D\u0435\u0442 \u0430\u043B\u043B\u0435\u0440\u0433\u0438\u0438 \u043D\u0430 \u043E\u0440\u0435\u0445\u0438!")), false);
						}
					}
				} catch (CommandSyntaxException e) {
					e.printStackTrace();
				}
			}
			if ((result).equals("f") || (result).equals("*")) {
				try {
					for (Entity entityiterator : EntityArgument.getEntities(arguments, "plr")) {
						{
							boolean _setval = BoolArgumentType.getBool(arguments, "bool");
							entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
								capability.sick_fat = _setval;
								capability.syncPlayerVariables(entityiterator);
							});
						}
						if (BoolArgumentType.getBool(arguments, "bool")) {
							if (entity instanceof Player _player && !_player.level.isClientSide())
								_player.displayClientMessage(Component.literal(("\u00A7a\u0422\u0435\u043F\u0435\u0440\u044C \u0443 \u0438\u0433\u0440\u043E\u043A\u0430 [\u00A72" + entityiterator.getDisplayName().getString()
										+ "\u00A7a] \u043B\u0438\u0448\u043D\u0438\u0439 \u0432\u0435\u0441!")), false);
						} else {
							if (entity instanceof Player _player && !_player.level.isClientSide())
								_player.displayClientMessage(Component.literal(("\u00A7a\u0422\u0435\u043F\u0435\u0440\u044C \u0443 \u0438\u0433\u0440\u043E\u043A\u0430 [\u00A72" + entityiterator.getDisplayName().getString()
										+ "\u00A7a] \u043D\u0435\u0442 \u043B\u0438\u0448\u043D\u0435\u0433\u043E \u0432\u0435\u0441\u0430!")), false);
							if (entity instanceof LivingEntity _entity)
								_entity.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
						}
					}
				} catch (CommandSyntaxException e) {
					e.printStackTrace();
				}
			}
			if ((result).equals("n") || (result).equals("*")) {
				try {
					for (Entity entityiterator : EntityArgument.getEntities(arguments, "plr")) {
						{
							boolean _setval = BoolArgumentType.getBool(arguments, "bool");
							entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
								capability.sick_nicotine = _setval;
								capability.syncPlayerVariables(entityiterator);
							});
						}
						if (BoolArgumentType.getBool(arguments, "bool")) {
							if (entity instanceof Player _player && !_player.level.isClientSide())
								_player.displayClientMessage(Component.literal(("\u00A7a\u0422\u0435\u043F\u0435\u0440\u044C \u0443 \u0438\u0433\u0440\u043E\u043A\u0430 [\u00A72" + entityiterator.getDisplayName().getString()
										+ "\u00A7a] \u0437\u0430\u0432\u0438\u0441\u0438\u043C\u043E\u0441\u0442\u044C \u043E\u0442 \u043D\u0438\u043A\u043E\u0442\u0438\u043D\u0430!")), false);
						} else {
							if (entity instanceof Player _player && !_player.level.isClientSide())
								_player.displayClientMessage(Component.literal(("\u00A7a\u0422\u0435\u043F\u0435\u0440\u044C \u0443 \u0438\u0433\u0440\u043E\u043A\u0430 [\u00A72" + entityiterator.getDisplayName().getString()
										+ "\u00A7a] \u043D\u0435\u0442 \u0437\u0430\u0432\u0438\u0441\u0438\u043C\u043E\u0441\u0442\u0438 \u043E\u0442 \u043D\u0438\u043A\u043E\u0442\u0438\u043D\u0430!")), false);
						}
					}
				} catch (CommandSyntaxException e) {
					e.printStackTrace();
				}
			}
			if ((result).equals("h") || (result).equals("*")) {
				try {
					for (Entity entityiterator : EntityArgument.getEntities(arguments, "plr")) {
						{
							boolean _setval = BoolArgumentType.getBool(arguments, "bool");
							entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
								capability.sick_heightfear = _setval;
								capability.syncPlayerVariables(entityiterator);
							});
						}
						if (BoolArgumentType.getBool(arguments, "bool")) {
							if (entity instanceof Player _player && !_player.level.isClientSide())
								_player.displayClientMessage(Component.literal(("\u00A7a\u0422\u0435\u043F\u0435\u0440\u044C \u0443 \u0438\u0433\u0440\u043E\u043A\u0430 [\u00A72" + entityiterator.getDisplayName().getString()
										+ "\u00A7a] \u0435\u0441\u0442\u044C \u0431\u043E\u044F\u0437\u043D\u044C \u0432\u044B\u0441\u043E\u0442\u044B!")), false);
						} else {
							if (entity instanceof Player _player && !_player.level.isClientSide())
								_player.displayClientMessage(Component.literal(("\u00A7a\u0422\u0435\u043F\u0435\u0440\u044C \u0443 \u0438\u0433\u0440\u043E\u043A\u0430 [\u00A72" + entityiterator.getDisplayName().getString()
										+ "\u00A7a] \u043D\u0435\u0442 \u0431\u043E\u044F\u0437\u043D\u0438 \u0432\u044B\u0441\u043E\u0442\u044B!")), false);
						}
					}
				} catch (CommandSyntaxException e) {
					e.printStackTrace();
				}
			}
			if ((result).equals("d") || (result).equals("*")) {
				try {
					for (Entity entityiterator : EntityArgument.getEntities(arguments, "plr")) {
						{
							boolean _setval = BoolArgumentType.getBool(arguments, "bool");
							entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
								capability.sick_diabetes = _setval;
								capability.syncPlayerVariables(entityiterator);
							});
						}
						if (BoolArgumentType.getBool(arguments, "bool")) {
							if (entity instanceof Player _player && !_player.level.isClientSide())
								_player.displayClientMessage(Component.literal(("\u00A7a\u0422\u0435\u043F\u0435\u0440\u044C \u0443 \u0438\u0433\u0440\u043E\u043A\u0430 [\u00A72" + entityiterator.getDisplayName().getString()
										+ "\u00A7a] \u0435\u0441\u0442\u044C \u0434\u0438\u0430\u0431\u0435\u0442!")), false);
						} else {
							if (entity instanceof Player _player && !_player.level.isClientSide())
								_player.displayClientMessage(Component.literal(("\u00A7a\u0422\u0435\u043F\u0435\u0440\u044C \u0443 \u0438\u0433\u0440\u043E\u043A\u0430 [\u00A72" + entityiterator.getDisplayName().getString()
										+ "\u00A7a] \u043D\u0435\u0442 \u0434\u0438\u0430\u0431\u0435\u0442\u0430!")), false);
						}
					}
				} catch (CommandSyntaxException e) {
					e.printStackTrace();
				}
			}
		} else {
			if (entity instanceof Player _player && !_player.level.isClientSide())
				_player.displayClientMessage(
						Component.literal(("\u00A7c\u0411\u043E\u043B\u0435\u0437\u043D\u044C \u043F\u043E\u0434 \u043D\u0430\u0437\u0432\u0430\u043D\u0438\u0435\u043C [\u00A74" + (StringArgumentType.getString(arguments, "sick")).toLowerCase()
								+ "\u00A7c] \u043D\u0435 \u043D\u0430\u0439\u0434\u0435\u043D\u0430! \u041F\u043E\u043F\u0440\u043E\u0431\u0443\u0439\u0442\u0435 [\u00A74m, f, a, d, n, h\u00A7c]")),
						false);
		}
	}
}

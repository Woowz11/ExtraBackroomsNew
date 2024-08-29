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

public class FullUpPlayerValuesProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		try {
			for (Entity entityiterator : EntityArgument.getEntities(arguments, "plr")) {
				if ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) > 0) {
					if (entity instanceof Player _player && !_player.level.isClientSide())
						_player.displayClientMessage(Component.literal(
								("\u00A7a\u0423\u0441\u043F\u0435\u0448\u043D\u043E \u0432\u043E\u0441\u0442\u0430\u043D\u043E\u0432\u043B\u0435\u043D\u044B \u043F\u043E\u0442\u0440\u0435\u0431\u043D\u043E\u0441\u0442\u0438 \u0438\u0433\u0440\u043E\u043A\u0430 [\u00A72"
										+ entityiterator.getDisplayName().getString() + "\u00A7a]!")),
								false);
					{
						boolean _setval = false;
						entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.Drinked_Liquid_Pain = _setval;
							capability.syncPlayerVariables(entity);
						});
					}
					{
						boolean _setval = false;
						entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.Eat_Nuts = _setval;
							capability.syncPlayerVariables(entity);
						});
					}
					{
						double _setval = 0;
						entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.Liquid_Pain_Timer = _setval;
							capability.syncPlayerVariables(entityiterator);
						});
					}
					{
						double _setval = 0;
						entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.PillsEaten = _setval;
							capability.syncPlayerVariables(entityiterator);
						});
					}
					if (entityiterator instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(EbrModMobEffects.BLEEDING.get())) {
						if (entityiterator instanceof LivingEntity _entity)
							_entity.removeEffect(EbrModMobEffects.BLEEDING.get());
					}
					if (entityiterator instanceof LivingEntity _livEnt5 && _livEnt5.hasEffect(EbrModMobEffects.BROKEN_LEG.get())) {
						if (entityiterator instanceof LivingEntity _entity)
							_entity.removeEffect(EbrModMobEffects.BROKEN_LEG.get());
					}
					if (entityiterator instanceof LivingEntity _livEnt7 && _livEnt7.hasEffect(MobEffects.MOVEMENT_SLOWDOWN)) {
						if (entityiterator instanceof LivingEntity _entity)
							_entity.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
					}
					if (entityiterator instanceof LivingEntity _livEnt9 && _livEnt9.hasEffect(EbrModMobEffects.BLURRED_EYES.get())) {
						if (entityiterator instanceof LivingEntity _entity)
							_entity.removeEffect(EbrModMobEffects.BLURRED_EYES.get());
					}
					if (entityiterator instanceof LivingEntity _livEnt11 && _livEnt11.hasEffect(EbrModMobEffects.SHAKING.get())) {
						if (entityiterator instanceof LivingEntity _entity)
							_entity.removeEffect(EbrModMobEffects.SHAKING.get());
					}
					{
						boolean _setval = false;
						entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.broken_leg = _setval;
							capability.syncPlayerVariables(entity);
						});
					}
					{
						double _setval = 100;
						entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.food = _setval;
							capability.syncPlayerVariables(entityiterator);
						});
					}
					{
						double _setval = 100;
						entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.water = _setval;
							capability.syncPlayerVariables(entityiterator);
						});
					}
					{
						double _setval = 100;
						entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.mental = _setval;
							capability.syncPlayerVariables(entityiterator);
						});
					}
					{
						double _setval = 100;
						entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.vitamine_c = _setval;
							capability.syncPlayerVariables(entityiterator);
						});
					}
					{
						double _setval = 0;
						entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.intoxication = _setval;
							capability.syncPlayerVariables(entityiterator);
						});
					}
					{
						double _setval = 0;
						entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.pain_level = _setval;
							capability.syncPlayerVariables(entityiterator);
						});
					}
					entity.setSecondsOnFire(0);
					if (entityiterator instanceof LivingEntity _entity)
						_entity.setHealth(entityiterator instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1);
				} else {
					if (entity instanceof Player _player && !_player.level.isClientSide())
						_player.displayClientMessage(Component.literal(
								("\u00A7c\u041D\u0435\u043F\u043E\u043B\u0443\u0447\u0438\u043B\u043E\u0441\u044C \u0432\u043E\u0441\u0442\u0430\u043D\u043E\u0432\u0438\u0442\u044C \u043F\u043E\u0442\u0440\u0435\u0431\u043D\u043E\u0441\u0442\u0438 \u0438\u0433\u0440\u043E\u043A\u0430 [\u00A74"
										+ entityiterator.getDisplayName().getString() + "\u00A7c], \u043F\u043E\u0442\u043E\u043C\u0443-\u0447\u0442\u043E \u043E\u043D \u043C\u0451\u0440\u0442\u0432!")),
								false);
				}
			}
		} catch (CommandSyntaxException e) {
			e.printStackTrace();
		}
	}
}

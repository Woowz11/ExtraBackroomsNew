package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;
import woowz.ebrn.init.EbrModMobEffects;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

public class LiquidPainProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).Drinked_Liquid_Pain) {
			{
				double _setval = (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).Liquid_Pain_Timer + 1;
				entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
					capability.Liquid_Pain_Timer = _setval;
					capability.syncPlayerVariables(entity);
				});
			}
			if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).Liquid_Pain_Timer > 300) {
				if (RandomProcedure.execute() > 0.995) {
					entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("ebr:damage_liquid_pain")))), 1);
					if (world instanceof ServerLevel _level)
						_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
								"title @p actionbar [\"\u0416\u0438\u0432\u043E\u0442 \u0441\u0438\u043B\u044C\u043D\u043E \u0431\u043E\u043B\u0438\u0442!\"]");
				}
			}
			if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).Liquid_Pain_Timer > 1000) {
				if (RandomProcedure.execute() > 0.9995) {
					entity.setSecondsOnFire(Mth.nextInt(RandomSource.create(), 3, 15));
				}
				if (RandomProcedure.execute() > 0.99) {
					entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("ebr:damage_liquid_pain")))), 1);
					if (world instanceof ServerLevel _level)
						_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
								"title @p actionbar [\"\u041E\u0431\u0436\u0438\u0433\u0430\u0435\u0442 \u0432\u0441\u0451 \u0432\u043D\u0443\u0442\u0440\u0438!\"]");
				}
			}
			if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).Liquid_Pain_Timer > 2000) {
				if (RandomProcedure.execute() > 0.9) {
					entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("ebr:damage_liquid_pain")))), 1);
					if (world instanceof ServerLevel _level)
						_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
								"title @p actionbar [\"\u042F \u0413\u041E\u0420\u042E \u0418\u0417\u041D\u0423\u0422\u0420\u0418!\"]");
				}
				if (RandomProcedure.execute() > 0.99) {
					if (!(entity instanceof LivingEntity _livEnt11 && _livEnt11.hasEffect(EbrModMobEffects.BLURRED_EYES.get()))) {
						if (entity instanceof LivingEntity _entity && !_entity.level.isClientSide())
							_entity.addEffect(new MobEffectInstance(EbrModMobEffects.BLURRED_EYES.get(), 200, 0, false, false));
						if (world instanceof ServerLevel _level)
							_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
									"title @p actionbar [\"\u0412 \u0433\u043B\u0430\u0437\u0430\u0445 \u0432\u0441\u0451 \u043F\u043B\u044B\u0432\u0451\u0442...\"]");
					}
				}
				if (RandomProcedure.execute() > 0.99) {
					if (!(entity instanceof LivingEntity _livEnt14 && _livEnt14.hasEffect(MobEffects.CONFUSION))) {
						if (entity instanceof LivingEntity _entity && !_entity.level.isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 3, false, false));
						if (world instanceof ServerLevel _level)
							_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
									"title @p actionbar [\"\u041C\u0435\u043D\u044F \u0441\u0435\u0439\u0447\u0430\u0441 \u0432\u044B\u0440\u0432\u0435\u0442 \u043A\u0440\u043E\u0432\u044C\u044E!\"]");
					}
				}
				if (RandomProcedure.execute() > 0.99) {
					if (!(entity instanceof LivingEntity _livEnt17 && _livEnt17.hasEffect(MobEffects.BLINDNESS))) {
						if (entity instanceof LivingEntity _entity && !_entity.level.isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 200, 0, false, false));
						if (world instanceof ServerLevel _level)
							_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
									"title @p actionbar [\"\u042F \u041E\u0421\u041B\u0415\u041F!\"]");
					}
				}
				if (!(entity instanceof LivingEntity _livEnt20 && _livEnt20.hasEffect(MobEffects.MOVEMENT_SLOWDOWN))) {
					if (entity instanceof LivingEntity _entity && !_entity.level.isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 1, false, false));
				}
				{
					double _setval = (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).pain_level + 0.1;
					entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
						capability.pain_level = _setval;
						capability.syncPlayerVariables(entity);
					});
				}
			}
		} else {
			{
				double _setval = 0;
				entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
					capability.Liquid_Pain_Timer = _setval;
					capability.syncPlayerVariables(entity);
				});
			}
		}
	}
}

package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.GameType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;
import net.minecraft.client.Minecraft;

import java.util.ArrayList;

public class PlayerForeachProcedure {
	public static void execute(LevelAccessor world) {
		for (Entity entityiterator : new ArrayList<>(world.players())) {
			{
				boolean _setval = new Object() {
					public boolean checkGamemode(Entity _ent) {
						if (_ent instanceof ServerPlayer _serverPlayer) {
							return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.SURVIVAL;
						} else if (_ent.level.isClientSide() && _ent instanceof Player _player) {
							return Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
									&& Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode() == GameType.SURVIVAL;
						}
						return false;
					}
				}.checkGamemode(entityiterator) || new Object() {
					public boolean checkGamemode(Entity _ent) {
						if (_ent instanceof ServerPlayer _serverPlayer) {
							return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.ADVENTURE;
						} else if (_ent.level.isClientSide() && _ent instanceof Player _player) {
							return Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
									&& Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode() == GameType.ADVENTURE;
						}
						return false;
					}
				}.checkGamemode(entityiterator);
				entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
					capability.survival = _setval;
					capability.syncPlayerVariables(entityiterator);
				});
			}
			if ((entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).survival) {
				{
					double _setval = Math.max(0, (entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).PillsEaten - 1);
					entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
						capability.PillsEaten = _setval;
						capability.syncPlayerVariables(entityiterator);
					});
				}
				PlayerSurvivalUpdateProcedure.execute(world, entityiterator.getX(), entityiterator.getY(), entityiterator.getZ(), entityiterator);
				if (EbrModVariables.MapVariables.get(world).public_ebr) {
					if (Math.random() > 0.99) {
						EntitiesSpawnProcedure.execute(world, (entityiterator.getX()), (entityiterator.getY()), (entityiterator.getZ()));
					}
				}
				if (world.getMaxLocalRawBrightness(BlockPos.containing(entityiterator.getX(), entityiterator.getY() + 1, entityiterator.getZ())) <= 2) {
					{
						double _setval = (entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).DarkTimer + 1;
						entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.DarkTimer = _setval;
							capability.syncPlayerVariables(entityiterator);
						});
					}
					if ((entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).DarkTimer >= 300) {
						if (!(entityiterator instanceof LivingEntity _livEnt6 && _livEnt6.hasEffect(MobEffects.NIGHT_VISION))) {
							if (world instanceof ServerLevel _level)
								_level.getServer().getCommands().performPrefixedCommand(
										new CommandSourceStack(CommandSource.NULL, new Vec3((entityiterator.getX()), (entityiterator.getY()), (entityiterator.getZ())), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null)
												.withSuppressedOutput(),
										"effect give @p minecraft:night_vision infinite 0 true");
						}
					}
				} else {
					if (entityiterator instanceof LivingEntity _livEnt11 && _livEnt11.hasEffect(MobEffects.NIGHT_VISION)) {
						if (entityiterator instanceof LivingEntity _entity)
							_entity.removeEffect(MobEffects.NIGHT_VISION);
						if (entityiterator instanceof LivingEntity _entity && !_entity.level.isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, Mth.nextInt(RandomSource.create(), 20, 80), 0, false, false));
						if (entityiterator instanceof LivingEntity _entity && !_entity.level.isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.DARKNESS, Mth.nextInt(RandomSource.create(), 20, 80), 0, false, false));
					}
					{
						double _setval = 0;
						entityiterator.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
							capability.DarkTimer = _setval;
							capability.syncPlayerVariables(entityiterator);
						});
					}
				}
			}
		}
	}
}

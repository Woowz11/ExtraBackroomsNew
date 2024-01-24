package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.commands.arguments.coordinates.BlockPosArgument;
import net.minecraft.commands.CommandSourceStack;

import java.util.List;
import java.util.ArrayList;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.BoolArgumentType;

public class SetSpawnpointCommandProcedure {
	public static void execute(LevelAccessor world, CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		List<Vec3> list = new ArrayList<>();
		Vec3 position = Vec3.ZERO;
		boolean dont_find_dimension = false;
		boolean find_vector = false;
		if ((ResourceKey.create(Registries.DIMENSION, new ResourceLocation("ebr:ebr_darkness"))) == (world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD)) {
			list = EbrModVariables.MapVariables.get(world).SpawnPointsDarkness;
		} else {
			dont_find_dimension = true;
		}
		if (dont_find_dimension) {
			if (entity instanceof Player _player && !_player.level.isClientSide())
				_player.displayClientMessage(
						Component.literal(("\u00A7c\u0412 \u0438\u0437\u043C\u0435\u0440\u0435\u043D\u0438 [\u00A74" + (world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD)
								+ "\u00A7c] \u043D\u0435 \u043C\u043E\u0433\u0443\u0442 \u0431\u044B\u0442\u044C \u043F\u043E\u0441\u0442\u0430\u0432\u043B\u0435\u043D\u044B \u0441\u043F\u0430\u0432\u043D\u043F\u043E\u0438\u043D\u0442\u044B!")),
						false);
		} else {
			position = new Vec3((new Object() {
				public double getX() {
					try {
						return BlockPosArgument.getLoadedBlockPos(arguments, "position").getX();
					} catch (CommandSyntaxException e) {
						e.printStackTrace();
						return 0;
					}
				}
			}.getX()), (new Object() {
				public double getY() {
					try {
						return BlockPosArgument.getLoadedBlockPos(arguments, "position").getY();
					} catch (CommandSyntaxException e) {
						e.printStackTrace();
						return 0;
					}
				}
			}.getY()), (new Object() {
				public double getZ() {
					try {
						return BlockPosArgument.getLoadedBlockPos(arguments, "position").getZ();
					} catch (CommandSyntaxException e) {
						e.printStackTrace();
						return 0;
					}
				}
			}.getZ()));
			for (Vec3 vectoriterator : list) {
				if (position.equals((vectoriterator))) {
					find_vector = true;
				}
			}
			if (BoolArgumentType.getBool(arguments, "create")) {
				if (find_vector) {
					if (entity instanceof Player _player && !_player.level.isClientSide())
						_player.displayClientMessage(
								Component.literal(("\u00A7c\u041F\u043E\u0437\u0438\u0446\u0438\u044F (\u00A74" + position.x() + ", " + position.y() + ", " + position.z() + "\u00A7c) \u0443\u0436\u0435 \u0437\u0430\u043D\u044F\u0442\u0430!")),
								false);
				} else {
					if (entity instanceof Player _player && !_player.level.isClientSide())
						_player.displayClientMessage(Component.literal(("\u00A7a\u041F\u043E\u0437\u0438\u0446\u0438\u044F (\u00A72" + position.x() + ", " + position.y() + ", " + position.z()
								+ "\u00A7a) \u0443\u0441\u043F\u0435\u0448\u043D\u043E \u0442\u0435\u043F\u0435\u0440\u044C \u0437\u0430\u043D\u044F\u0442\u0430!")), false);
					list.add(position);
				}
			} else {
				if (find_vector) {
					if (entity instanceof Player _player && !_player.level.isClientSide())
						_player.displayClientMessage(Component.literal(("\u00A7a\u041F\u043E\u0437\u0438\u0446\u0438\u044F (\u00A72" + position.x() + ", " + position.y() + ", " + position.z()
								+ "\u00A7a) \u0442\u0435\u043F\u0435\u0440\u044C \u0443\u0441\u043F\u0435\u0448\u043D\u043E \u0442\u0435\u043F\u0435\u0440\u044C \u043E\u0447\u0438\u0449\u0435\u043D\u0430!")), false);
					{
						List<Vec3> _list = list;
						Vec3 _vec3 = position;
						while (_list.indexOf(_vec3) != -1) {
							_list.remove(_vec3);
						}
					}
				} else {
					if (entity instanceof Player _player && !_player.level.isClientSide())
						_player.displayClientMessage(Component.literal(
								("\u00A7c\u041F\u043E\u0437\u0438\u0446\u0438\u044F (\u00A74" + position.x() + ", " + position.y() + ", " + position.z() + "\u00A7c) \u043D\u0438\u0447\u0435\u043C \u043D\u0435 \u0437\u0430\u043D\u044F\u0442\u0430!")),
								false);
				}
			}
			if ((ResourceKey.create(Registries.DIMENSION, new ResourceLocation("ebr:ebr_darkness"))) == (world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD)) {
				EbrModVariables.MapVariables.get(world).SpawnPointsDarkness = list;
				EbrModVariables.MapVariables.get(world).syncData(world);
			}
		}
	}
}

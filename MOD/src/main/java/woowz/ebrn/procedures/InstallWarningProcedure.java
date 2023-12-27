package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.player.PlayerEvent;

import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class InstallWarningProcedure {
	@SubscribeEvent
	public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
		execute(event, event.getEntity().level, event.getEntity());
	}

	public static void execute(LevelAccessor world, Entity entity) {
		execute(null, world, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (!EbrModVariables.MapVariables.get(world).Installed) {
			if (entity instanceof Player _player && !_player.level.isClientSide())
				_player.displayClientMessage(Component.literal(
						"\u00A7c\u0427\u0442\u043E-\u0431\u044B ExtraBackrooms \u0440\u0430\u0431\u043E\u0442\u0430\u043B, \u0435\u0433\u043E \u043D\u0443\u0436\u043D\u043E \u0443\u0441\u0442\u0430\u043D\u043E\u0432\u0438\u0442\u044C \u0432 \u043C\u0438\u0440. \u041F\u0440\u043E\u043F\u0438\u0448\u0438\u0442\u0435 \u043A\u043E\u043C\u0430\u043D\u0434\u0443 \u00A74/ebr_install\u00A7c, \u0447\u0442\u043E-\u0431\u044B \u043C\u043E\u0434 \u0440\u0430\u0431\u043E\u0442\u0430\u043B."),
						false);
		} else {
			{
				Entity _entityTeam = entity;
				PlayerTeam _pt = _entityTeam.level.getScoreboard().getPlayerTeam("ebr");
				if (_pt != null) {
					if (_entityTeam instanceof Player _player)
						_entityTeam.level.getScoreboard().addPlayerToTeam(_player.getGameProfile().getName(), _pt);
					else
						_entityTeam.level.getScoreboard().addPlayerToTeam(_entityTeam.getStringUUID(), _pt);
				}
			}
		}
	}
}

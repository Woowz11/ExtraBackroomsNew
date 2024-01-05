package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;
import woowz.ebrn.init.EbrModMobEffects;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.TickEvent;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class PlayerShadersMyopicProcedure {
	@SubscribeEvent
	public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
		if (event.phase == TickEvent.Phase.END) {
			execute(event, event.player.level, event.player);
		}
	}

	public static void execute(LevelAccessor world, Entity entity) {
		execute(null, world, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		boolean Reset = false;
		if (world.isClientSide() && entity instanceof Player) {
			if (!(entity instanceof LivingEntity _livEnt2 && _livEnt2.hasEffect(EbrModMobEffects.BLURRED_EYES.get()) && (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).survival
					&& Reset != true)) {
				if (!(Minecraft.getInstance().gameRenderer.currentEffect() == null)) {
					Minecraft.getInstance().gameRenderer.shutdownEffect();
					Reset = false;
				}
			}
			if (entity instanceof LivingEntity _livEnt6 && _livEnt6.hasEffect(EbrModMobEffects.BLURRED_EYES.get()) && (entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).survival) {
				if (!(Minecraft.getInstance().gameRenderer.currentEffect() != null)) {
					Minecraft.getInstance().gameRenderer.loadEffect(new ResourceLocation("ebr:shaders/myopic.json"));
					Reset = true;
				}
			}
		}
	}
}

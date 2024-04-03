
package woowz.ebrn.client.screens;

import woowz.ebrn.procedures.ShowDebugOverlay2Procedure;
import woowz.ebrn.procedures.ReturnValueDebugOverlayDarknessTimerProcedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlayPillsProcedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlayLiquidPainTimerProcedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlayLightPowerProcedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlayEatNutsProcedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlayDrinkPainProcedure;

import org.checkerframework.checker.units.qual.h;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.client.Minecraft;

@Mod.EventBusSubscriber({Dist.CLIENT})
public class DebugOverlay2Overlay {
	@SubscribeEvent(priority = EventPriority.HIGHEST)
	public static void eventHandler(RenderGuiEvent.Pre event) {
		int w = event.getWindow().getGuiScaledWidth();
		int h = event.getWindow().getGuiScaledHeight();
		Level world = null;
		double x = 0;
		double y = 0;
		double z = 0;
		Player entity = Minecraft.getInstance().player;
		if (entity != null) {
			world = entity.level;
			x = entity.getX();
			y = entity.getY();
			z = entity.getZ();
		}
		if (ShowDebugOverlay2Procedure.execute(entity)) {
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlayDrinkPainProcedure.execute(entity), 15, 8, -3355444);
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlayLiquidPainTimerProcedure.execute(entity), 15, 26, -3355444);
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlayEatNutsProcedure.execute(entity), 15, 44, -3355444);
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlayLightPowerProcedure.execute(world, x, y, z), 15, 62, -3355444);
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnValueDebugOverlayDarknessTimerProcedure.execute(entity), 15, 80, -3355444);
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlayPillsProcedure.execute(entity), 15, 98, -3355444);
		}
	}
}

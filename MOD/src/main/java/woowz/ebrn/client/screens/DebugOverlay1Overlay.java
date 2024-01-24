
package woowz.ebrn.client.screens;

import woowz.ebrn.procedures.ShowDebugOverlay1Procedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlaySolidBlockProcedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlayLookedPositionProcedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlayLookedBlockNameProcedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlayCanPlaceItemProcedure;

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
public class DebugOverlay1Overlay {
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
		if (ShowDebugOverlay1Procedure.execute(entity)) {
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlaySolidBlockProcedure.execute(world, entity), 15, 44, -3355444);
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlayLookedBlockNameProcedure.execute(world, entity), 15, 26, -3355444);
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlayLookedPositionProcedure.execute(world, entity), 15, 8, -3355444);
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlayCanPlaceItemProcedure.execute(world, entity), 15, 62, -3355444);
		}
	}
}

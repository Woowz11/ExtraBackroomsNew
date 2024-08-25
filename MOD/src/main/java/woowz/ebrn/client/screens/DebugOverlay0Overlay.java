
package woowz.ebrn.client.screens;

import woowz.ebrn.procedures.ShowDebugOverlay0Procedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlayWaterProcedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlayVitaminecProcedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlayTruePainProcedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlayTemperatureProcedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlaySurvivalProcedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlayPressShiftProcedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlayOxygenProcedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlayMentalProcedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlayIntoxicationProcedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlayHealthProcedure;
import woowz.ebrn.procedures.ReturnPlayerValueDebugOverlayFoodProcedure;
import woowz.ebrn.procedures.ReturnPlayerProcedure;

import org.checkerframework.checker.units.qual.h;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.Minecraft;

@Mod.EventBusSubscriber({Dist.CLIENT})
public class DebugOverlay0Overlay {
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
		if (ShowDebugOverlay0Procedure.execute(entity)) {
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlayFoodProcedure.execute(entity), 15, 35, -3355444);
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlayWaterProcedure.execute(entity), 15, 53, -3355444);
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlayMentalProcedure.execute(entity), 15, 71, -3355444);
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlayVitaminecProcedure.execute(entity), 15, 89, -3355444);
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlayIntoxicationProcedure.execute(entity), 15, 107, -3355444);
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlaySurvivalProcedure.execute(entity), 15, 143, -3355444);
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlayTemperatureProcedure.execute(entity), 15, 125, -3355444);
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlayHealthProcedure.execute(entity), 15, 17, -3355444);
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlayPressShiftProcedure.execute(entity), 15, 161, -3355444);
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlayOxygenProcedure.execute(entity), 15, 179, -3355444);
			Minecraft.getInstance().font.draw(event.getPoseStack(),

					ReturnPlayerValueDebugOverlayTruePainProcedure.execute(entity), 15, 197, -3355444);
			if (ReturnPlayerProcedure.execute(entity) instanceof LivingEntity livingEntity) {
				InventoryScreen.renderEntityInInventoryFollowsAngle(event.getPoseStack(), w - 33, 82, 30, 0.75f, 0, livingEntity);
			}
		}
	}
}

package woowz.ebrn.client.gui;

import woowz.ebrn.world.inventory.NutritionalWindowMenu;
import woowz.ebrn.procedures.NutritionalWindowReturnVitamineProcedure;
import woowz.ebrn.procedures.NutritionalWindowReturnToxicProcedure;
import woowz.ebrn.procedures.NutritionalWindowReturnTemperatureProcedure;
import woowz.ebrn.procedures.NutritionalWindowReturnSickProcedure;
import woowz.ebrn.procedures.NutritionalWindowReturnMentalProcedure;
import woowz.ebrn.procedures.NutritionalWindowReturnHealthProcedure;
import woowz.ebrn.procedures.NutritionalWindowReturnFoodProcedure;
import woowz.ebrn.procedures.NurtitionalWindowReturnWaterProcedure;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;

import java.util.HashMap;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.systems.RenderSystem;

public class NutritionalWindowScreen extends AbstractContainerScreen<NutritionalWindowMenu> {
	private final static HashMap<String, Object> guistate = NutritionalWindowMenu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;

	public NutritionalWindowScreen(NutritionalWindowMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 217;
		this.imageHeight = 200;
	}

	private static final ResourceLocation texture = new ResourceLocation("ebr:textures/screens/nutritional_window.png");

	@Override
	public void render(PoseStack ms, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(ms);
		super.render(ms, mouseX, mouseY, partialTicks);
		this.renderTooltip(ms, mouseX, mouseY);
		if (mouseX > leftPos + 7 && mouseX < leftPos + 31 && mouseY > topPos + 22 && mouseY < topPos + 46)
			this.renderTooltip(ms, Component.translatable("gui.ebr.nutritional_window.tooltip_pokazatiel_zhazhdy"), mouseX, mouseY);
		if (mouseX > leftPos + 7 && mouseX < leftPos + 31 && mouseY > topPos + 46 && mouseY < topPos + 70)
			this.renderTooltip(ms, Component.translatable("gui.ebr.nutritional_window.tooltip_pokazatiel_gholoda"), mouseX, mouseY);
		if (mouseX > leftPos + 7 && mouseX < leftPos + 31 && mouseY > topPos + 70 && mouseY < topPos + 94)
			this.renderTooltip(ms, Component.translatable("gui.ebr.nutritional_window.tooltip_pokazatiel_rassudka"), mouseX, mouseY);
		if (mouseX > leftPos + 7 && mouseX < leftPos + 31 && mouseY > topPos + 94 && mouseY < topPos + 118)
			this.renderTooltip(ms, Component.translatable("gui.ebr.nutritional_window.tooltip_pokazatiel_otravlieniia"), mouseX, mouseY);
		if (mouseX > leftPos + 7 && mouseX < leftPos + 31 && mouseY > topPos + 118 && mouseY < topPos + 142)
			this.renderTooltip(ms, Component.translatable("gui.ebr.nutritional_window.tooltip_pokazatiel_tiempieratury"), mouseX, mouseY);
		if (mouseX > leftPos + 7 && mouseX < leftPos + 31 && mouseY > topPos + 142 && mouseY < topPos + 166)
			this.renderTooltip(ms, Component.translatable("gui.ebr.nutritional_window.tooltip_pokazatiel_vitamina_s"), mouseX, mouseY);
		if (mouseX > leftPos + 7 && mouseX < leftPos + 31 && mouseY > topPos + 166 && mouseY < topPos + 190)
			this.renderTooltip(ms, Component.translatable("gui.ebr.nutritional_window.tooltip_pokazatiel_zdorovia"), mouseX, mouseY);
	}

	@Override
	protected void renderBg(PoseStack ms, float partialTicks, int gx, int gy) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		RenderSystem.setShaderTexture(0, texture);
		this.blit(ms, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);

		RenderSystem.setShaderTexture(0, new ResourceLocation("ebr:textures/screens/nutritional_window_icon_water.png"));
		this.blit(ms, this.leftPos + 11, this.topPos + 28, 0, 0, 16, 16, 16, 16);

		RenderSystem.setShaderTexture(0, new ResourceLocation("ebr:textures/screens/nutritional_window_icon_food.png"));
		this.blit(ms, this.leftPos + 11, this.topPos + 53, 0, 0, 16, 16, 16, 16);

		RenderSystem.setShaderTexture(0, new ResourceLocation("ebr:textures/screens/nutritional_window_icon_mental.png"));
		this.blit(ms, this.leftPos + 11, this.topPos + 78, 0, 0, 16, 16, 16, 16);

		RenderSystem.setShaderTexture(0, new ResourceLocation("ebr:textures/screens/nutritional_window_icon_toxic.png"));
		this.blit(ms, this.leftPos + 11, this.topPos + 101, 0, 0, 16, 16, 16, 16);

		RenderSystem.setShaderTexture(0, new ResourceLocation("ebr:textures/screens/nutritional_window_icon_vitamine.png"));
		this.blit(ms, this.leftPos + 11, this.topPos + 151, 0, 0, 16, 16, 16, 16);

		RenderSystem.setShaderTexture(0, new ResourceLocation("ebr:textures/screens/nutritional_window_icon_temperature.png"));
		this.blit(ms, this.leftPos + 12, this.topPos + 126, 0, 0, 16, 16, 16, 16);

		RenderSystem.setShaderTexture(0, new ResourceLocation("ebr:textures/screens/nutritional_window_icon_health.png"));
		this.blit(ms, this.leftPos + 11, this.topPos + 173, 0, 0, 16, 16, 16, 16);

		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(key, b, c);
	}

	@Override
	public void containerTick() {
		super.containerTick();
	}

	@Override
	protected void renderLabels(PoseStack poseStack, int mouseX, int mouseY) {
		this.font.draw(poseStack, Component.translatable("gui.ebr.nutritional_window.label_okno_potriebnostiei"), 63, 2, -12829636);
		this.font.draw(poseStack,

				NurtitionalWindowReturnWaterProcedure.execute(entity), 37, 32, -12829636);
		this.font.draw(poseStack,

				NutritionalWindowReturnFoodProcedure.execute(entity), 38, 56, -12829636);
		this.font.draw(poseStack,

				NutritionalWindowReturnMentalProcedure.execute(entity), 37, 81, -12829636);
		this.font.draw(poseStack,

				NutritionalWindowReturnToxicProcedure.execute(entity), 37, 106, -12829636);
		this.font.draw(poseStack,

				NutritionalWindowReturnTemperatureProcedure.execute(entity), 37, 128, -12829636);
		this.font.draw(poseStack,

				NutritionalWindowReturnVitamineProcedure.execute(entity), 37, 153, -12829636);
		this.font.draw(poseStack,

				NutritionalWindowReturnHealthProcedure.execute(entity), 36, 175, -12829636);
		this.font.draw(poseStack,

				NutritionalWindowReturnSickProcedure.execute(entity), 7, 12, -12829636);
	}

	@Override
	public void onClose() {
		super.onClose();
	}

	@Override
	public void init() {
		super.init();
	}
}

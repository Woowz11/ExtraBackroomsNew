package woowz.ebrn.client.gui;

import woowz.ebrn.world.inventory.CraftingScreenMenu;
import woowz.ebrn.procedures.DisplayReprodusingCraftProcedureProcedure;
import woowz.ebrn.procedures.DisplayCraftButtonProcedureProcedure;
import woowz.ebrn.network.CraftingScreenButtonMessage;
import woowz.ebrn.EbrMod;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.Button;

import java.util.HashMap;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.systems.RenderSystem;

public class CraftingScreenScreen extends AbstractContainerScreen<CraftingScreenMenu> {
	private final static HashMap<String, Object> guistate = CraftingScreenMenu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	Button button_craft;
	Button button_break;

	public CraftingScreenScreen(CraftingScreenMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 176;
		this.imageHeight = 166;
	}

	private static final ResourceLocation texture = new ResourceLocation("ebr:textures/screens/crafting_screen.png");

	@Override
	public void render(PoseStack ms, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(ms);
		super.render(ms, mouseX, mouseY, partialTicks);
		this.renderTooltip(ms, mouseX, mouseY);
	}

	@Override
	protected void renderBg(PoseStack ms, float partialTicks, int gx, int gy) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		RenderSystem.setShaderTexture(0, texture);
		this.blit(ms, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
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
		this.font.draw(poseStack, Component.translatable("gui.ebr.crafting_screen.label_crafting_result"), 60, 7, -12829636);
	}

	@Override
	public void onClose() {
		super.onClose();
	}

	@Override
	public void init() {
		super.init();
		button_craft = Button.builder(Component.translatable("gui.ebr.crafting_screen.button_craft"), e -> {
			if (DisplayCraftButtonProcedureProcedure.execute(entity)) {
				EbrMod.PACKET_HANDLER.sendToServer(new CraftingScreenButtonMessage(0, x, y, z));
				CraftingScreenButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 105, this.topPos + 25, 51, 20).build(builder -> new Button(builder) {
			@Override
			public void render(PoseStack ms, int gx, int gy, float ticks) {
				if (DisplayCraftButtonProcedureProcedure.execute(entity))
					super.render(ms, gx, gy, ticks);
			}
		});
		guistate.put("button:button_craft", button_craft);
		this.addRenderableWidget(button_craft);
		button_break = Button.builder(Component.translatable("gui.ebr.crafting_screen.button_break"), e -> {
			if (DisplayReprodusingCraftProcedureProcedure.execute(entity)) {
				EbrMod.PACKET_HANDLER.sendToServer(new CraftingScreenButtonMessage(1, x, y, z));
				CraftingScreenButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 105, this.topPos + 52, 51, 20).build(builder -> new Button(builder) {
			@Override
			public void render(PoseStack ms, int gx, int gy, float ticks) {
				if (DisplayReprodusingCraftProcedureProcedure.execute(entity))
					super.render(ms, gx, gy, ticks);
			}
		});
		guistate.put("button:button_break", button_break);
		this.addRenderableWidget(button_break);
	}
}

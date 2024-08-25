package woowz.ebrn.client.gui;

import woowz.ebrn.world.inventory.ActionsWindowMenu;
import woowz.ebrn.network.ActionsWindowButtonMessage;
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

public class ActionsWindowScreen extends AbstractContainerScreen<ActionsWindowMenu> {
	private final static HashMap<String, Object> guistate = ActionsWindowMenu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	Button button_svistnut;
	Button button_vyzvat_rvotu;
	Button button_siest;
	Button button_liech;
	Button button_mieditsirovat;
	Button button_kriknut;
	Button button_pomolitsia;
	Button button_vstat;
	Button button_kraftit;
	Button button_sostoianiie;

	public ActionsWindowScreen(ActionsWindowMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 250;
		this.imageHeight = 200;
	}

	private static final ResourceLocation texture = new ResourceLocation("ebr:textures/screens/actions_window.png");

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
		this.font.draw(poseStack, Component.translatable("gui.ebr.actions_window.label_okno_dieistvii"), 84, 2, -1);
		this.font.draw(poseStack, Component.translatable("gui.ebr.actions_window.label_ia_nie_moghu_eto_sdielat"), 106, 177, -1);
		this.font.draw(poseStack, Component.translatable("gui.ebr.actions_window.label_u_mienia_otdyshka"), 156, 42, -1);
		this.font.draw(poseStack, Component.translatable("gui.ebr.actions_window.label_ia_nie_khochu_eto_dielat"), 93, 155, -1);
		this.font.draw(poseStack, Component.translatable("gui.ebr.actions_window.label_ia_nie_khochu_eto_dielat1"), 102, 132, -1);
	}

	@Override
	public void onClose() {
		super.onClose();
	}

	@Override
	public void init() {
		super.init();
		button_svistnut = Button.builder(Component.translatable("gui.ebr.actions_window.button_svistnut"), e -> {
		}).bounds(this.leftPos + 7, this.topPos + 38, 72, 20).build();
		guistate.put("button:button_svistnut", button_svistnut);
		this.addRenderableWidget(button_svistnut);
		button_vyzvat_rvotu = Button.builder(Component.translatable("gui.ebr.actions_window.button_vyzvat_rvotu"), e -> {
		}).bounds(this.leftPos + 7, this.topPos + 173, 93, 20).build();
		guistate.put("button:button_vyzvat_rvotu", button_vyzvat_rvotu);
		this.addRenderableWidget(button_vyzvat_rvotu);
		button_siest = Button.builder(Component.translatable("gui.ebr.actions_window.button_siest"), e -> {
			if (true) {
				EbrMod.PACKET_HANDLER.sendToServer(new ActionsWindowButtonMessage(2, x, y, z));
				ActionsWindowButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 66, this.topPos + 15, 51, 20).build();
		guistate.put("button:button_siest", button_siest);
		this.addRenderableWidget(button_siest);
		button_liech = Button.builder(Component.translatable("gui.ebr.actions_window.button_liech"), e -> {
			if (true) {
				EbrMod.PACKET_HANDLER.sendToServer(new ActionsWindowButtonMessage(3, x, y, z));
				ActionsWindowButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		}).bounds(this.leftPos + 120, this.topPos + 15, 46, 20).build();
		guistate.put("button:button_liech", button_liech);
		this.addRenderableWidget(button_liech);
		button_mieditsirovat = Button.builder(Component.translatable("gui.ebr.actions_window.button_mieditsirovat"), e -> {
		}).bounds(this.leftPos + 7, this.topPos + 128, 88, 20).build();
		guistate.put("button:button_mieditsirovat", button_mieditsirovat);
		this.addRenderableWidget(button_mieditsirovat);
		button_kriknut = Button.builder(Component.translatable("gui.ebr.actions_window.button_kriknut"), e -> {
		}).bounds(this.leftPos + 84, this.topPos + 38, 67, 20).build();
		guistate.put("button:button_kriknut", button_kriknut);
		this.addRenderableWidget(button_kriknut);
		button_pomolitsia = Button.builder(Component.translatable("gui.ebr.actions_window.button_pomolitsia"), e -> {
		}).bounds(this.leftPos + 7, this.topPos + 150, 77, 20).build();
		guistate.put("button:button_pomolitsia", button_pomolitsia);
		this.addRenderableWidget(button_pomolitsia);
		button_vstat = Button.builder(Component.translatable("gui.ebr.actions_window.button_vstat"), e -> {
			if (true) {
				EbrMod.PACKET_HANDLER.sendToServer(new ActionsWindowButtonMessage(7, x, y, z));
				ActionsWindowButtonMessage.handleButtonAction(entity, 7, x, y, z);
			}
		}).bounds(this.leftPos + 7, this.topPos + 15, 56, 20).build();
		guistate.put("button:button_vstat", button_vstat);
		this.addRenderableWidget(button_vstat);
		button_kraftit = Button.builder(Component.translatable("gui.ebr.actions_window.button_kraftit"), e -> {
			if (true) {
				EbrMod.PACKET_HANDLER.sendToServer(new ActionsWindowButtonMessage(8, x, y, z));
				ActionsWindowButtonMessage.handleButtonAction(entity, 8, x, y, z);
			}
		}).bounds(this.leftPos + 39, this.topPos + 83, 67, 20).build();
		guistate.put("button:button_kraftit", button_kraftit);
		this.addRenderableWidget(button_kraftit);
		button_sostoianiie = Button.builder(Component.translatable("gui.ebr.actions_window.button_sostoianiie"), e -> {
			if (true) {
				EbrMod.PACKET_HANDLER.sendToServer(new ActionsWindowButtonMessage(9, x, y, z));
				ActionsWindowButtonMessage.handleButtonAction(entity, 9, x, y, z);
			}
		}).bounds(this.leftPos + 129, this.topPos + 83, 72, 20).build();
		guistate.put("button:button_sostoianiie", button_sostoianiie);
		this.addRenderableWidget(button_sostoianiie);
	}
}

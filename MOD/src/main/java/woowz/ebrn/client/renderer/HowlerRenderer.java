
package woowz.ebrn.client.renderer;

import woowz.ebrn.entity.HowlerEntity;
import woowz.ebrn.client.model.Modelhowler;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.Minecraft;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

public class HowlerRenderer extends MobRenderer<HowlerEntity, Modelhowler<HowlerEntity>> {
	public HowlerRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelhowler(context.bakeLayer(Modelhowler.LAYER_LOCATION)), 0f);
		this.addLayer(new RenderLayer<HowlerEntity, Modelhowler<HowlerEntity>>(this) {
			final ResourceLocation LAYER_TEXTURE = new ResourceLocation("ebr:textures/entities/howler_e.png");

			@Override
			public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, HowlerEntity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
				VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.eyes(LAYER_TEXTURE));
				EntityModel model = new Modelhowler(Minecraft.getInstance().getEntityModels().bakeLayer(Modelhowler.LAYER_LOCATION));
				this.getParentModel().copyPropertiesTo(model);
				model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTicks);
				model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
				model.renderToBuffer(poseStack, vertexConsumer, 15728640, LivingEntityRenderer.getOverlayCoords(entity, 0), 1, 1, 1, 1);
			}
		});
	}

	@Override
	public ResourceLocation getTextureLocation(HowlerEntity entity) {
		return new ResourceLocation("ebr:textures/entities/howler.png");
	}

	@Override
	protected boolean isShaking(HowlerEntity entity) {
		return true;
	}
}

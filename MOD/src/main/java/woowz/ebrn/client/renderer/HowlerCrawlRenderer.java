
package woowz.ebrn.client.renderer;

import woowz.ebrn.entity.model.HowlerCrawlModel;
import woowz.ebrn.entity.layer.HowlerCrawlLayer;
import woowz.ebrn.entity.HowlerCrawlEntity;

import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.cache.object.BakedGeoModel;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

public class HowlerCrawlRenderer extends GeoEntityRenderer<HowlerCrawlEntity> {
	public HowlerCrawlRenderer(EntityRendererProvider.Context renderManager) {
		super(renderManager, new HowlerCrawlModel());
		this.shadowRadius = 0f;
		this.addRenderLayer(new HowlerCrawlLayer(this));
	}

	@Override
	public RenderType getRenderType(HowlerCrawlEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
		return RenderType.entityTranslucent(getTextureLocation(animatable));
	}

	@Override
	public void preRender(PoseStack poseStack, HowlerCrawlEntity entity, BakedGeoModel model, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, float red, float green,
			float blue, float alpha) {
		float scale = 1f;
		this.scaleHeight = scale;
		this.scaleWidth = scale;
		super.preRender(poseStack, entity, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
	}
}

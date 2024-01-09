
package woowz.ebrn.client.renderer;

import woowz.ebrn.entity.FlyEntity;
import woowz.ebrn.client.model.Modelfly;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class FlyRenderer extends MobRenderer<FlyEntity, Modelfly<FlyEntity>> {
	public FlyRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelfly(context.bakeLayer(Modelfly.LAYER_LOCATION)), 0f);
	}

	@Override
	public ResourceLocation getTextureLocation(FlyEntity entity) {
		return new ResourceLocation("ebr:textures/entities/fly.png");
	}
}


package woowz.ebrn.client.renderer;

import woowz.ebrn.entity.SpiderEntity;
import woowz.ebrn.client.model.Modelspider;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class SpiderRenderer extends MobRenderer<SpiderEntity, Modelspider<SpiderEntity>> {
	public SpiderRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelspider(context.bakeLayer(Modelspider.LAYER_LOCATION)), 0f);
	}

	@Override
	public ResourceLocation getTextureLocation(SpiderEntity entity) {
		return new ResourceLocation("ebr:textures/entities/spider.png");
	}
}


package woowz.ebrn.client.renderer;

import woowz.ebrn.entity.RatEntity;
import woowz.ebrn.client.model.Modelrat;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class RatRenderer extends MobRenderer<RatEntity, Modelrat<RatEntity>> {
	public RatRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelrat(context.bakeLayer(Modelrat.LAYER_LOCATION)), 0f);
	}

	@Override
	public ResourceLocation getTextureLocation(RatEntity entity) {
		return new ResourceLocation("ebr:textures/entities/rat.png");
	}
}

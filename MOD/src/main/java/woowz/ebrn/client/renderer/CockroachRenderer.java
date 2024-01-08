
package woowz.ebrn.client.renderer;

import woowz.ebrn.entity.CockroachEntity;
import woowz.ebrn.client.model.Modelcockroach;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class CockroachRenderer extends MobRenderer<CockroachEntity, Modelcockroach<CockroachEntity>> {
	public CockroachRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelcockroach(context.bakeLayer(Modelcockroach.LAYER_LOCATION)), 0f);
	}

	@Override
	public ResourceLocation getTextureLocation(CockroachEntity entity) {
		return new ResourceLocation("ebr:textures/entities/cockroach.png");
	}
}


package woowz.ebrn.client.renderer;

import woowz.ebrn.entity.CentipedeEntity;
import woowz.ebrn.client.model.Modelcentipede;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class CentipedeRenderer extends MobRenderer<CentipedeEntity, Modelcentipede<CentipedeEntity>> {
	public CentipedeRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelcentipede(context.bakeLayer(Modelcentipede.LAYER_LOCATION)), 0f);
	}

	@Override
	public ResourceLocation getTextureLocation(CentipedeEntity entity) {
		return new ResourceLocation("ebr:textures/entities/skolopendra.png");
	}
}

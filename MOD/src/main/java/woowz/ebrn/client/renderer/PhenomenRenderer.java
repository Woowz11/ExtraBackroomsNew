
package woowz.ebrn.client.renderer;

import woowz.ebrn.entity.PhenomenEntity;
import woowz.ebrn.client.model.Modelphenomenon;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class PhenomenRenderer extends MobRenderer<PhenomenEntity, Modelphenomenon<PhenomenEntity>> {
	public PhenomenRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelphenomenon(context.bakeLayer(Modelphenomenon.LAYER_LOCATION)), 0f);
	}

	@Override
	public ResourceLocation getTextureLocation(PhenomenEntity entity) {
		return new ResourceLocation("ebr:textures/entities/phenomenon.png");
	}
}

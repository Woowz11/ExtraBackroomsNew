
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.ebrn.init;

import woowz.ebrn.client.model.Modelspider;
import woowz.ebrn.client.model.Modelrat;
import woowz.ebrn.client.model.Modelphenomenon;
import woowz.ebrn.client.model.Modelmodel_rock;
import woowz.ebrn.client.model.Modelhowler;
import woowz.ebrn.client.model.Modelfly;
import woowz.ebrn.client.model.Modelcockroach;
import woowz.ebrn.client.model.Modelcentipede;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.api.distmarker.Dist;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = {Dist.CLIENT})
public class EbrModModels {
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(Modelphenomenon.LAYER_LOCATION, Modelphenomenon::createBodyLayer);
		event.registerLayerDefinition(Modelcentipede.LAYER_LOCATION, Modelcentipede::createBodyLayer);
		event.registerLayerDefinition(Modelrat.LAYER_LOCATION, Modelrat::createBodyLayer);
		event.registerLayerDefinition(Modelcockroach.LAYER_LOCATION, Modelcockroach::createBodyLayer);
		event.registerLayerDefinition(Modelspider.LAYER_LOCATION, Modelspider::createBodyLayer);
		event.registerLayerDefinition(Modelhowler.LAYER_LOCATION, Modelhowler::createBodyLayer);
		event.registerLayerDefinition(Modelmodel_rock.LAYER_LOCATION, Modelmodel_rock::createBodyLayer);
		event.registerLayerDefinition(Modelfly.LAYER_LOCATION, Modelfly::createBodyLayer);
	}
}

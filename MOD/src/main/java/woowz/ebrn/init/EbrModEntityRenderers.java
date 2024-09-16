
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.ebrn.init;

import woowz.ebrn.client.renderer.SpiderRenderer;
import woowz.ebrn.client.renderer.RatRenderer;
import woowz.ebrn.client.renderer.ProjectileRockRenderer;
import woowz.ebrn.client.renderer.PhenomenRenderer;
import woowz.ebrn.client.renderer.HowlerRenderer;
import woowz.ebrn.client.renderer.HowlerCrawlRenderer;
import woowz.ebrn.client.renderer.FlyRenderer;
import woowz.ebrn.client.renderer.CockroachRenderer;
import woowz.ebrn.client.renderer.CentipedeRenderer;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.api.distmarker.Dist;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class EbrModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(EbrModEntities.COCKROACH.get(), CockroachRenderer::new);
		event.registerEntityRenderer(EbrModEntities.SPIDER.get(), SpiderRenderer::new);
		event.registerEntityRenderer(EbrModEntities.CENTIPEDE.get(), CentipedeRenderer::new);
		event.registerEntityRenderer(EbrModEntities.FLY.get(), FlyRenderer::new);
		event.registerEntityRenderer(EbrModEntities.RAT.get(), RatRenderer::new);
		event.registerEntityRenderer(EbrModEntities.PHENOMEN.get(), PhenomenRenderer::new);
		event.registerEntityRenderer(EbrModEntities.PROJECTILE_ROCK.get(), ProjectileRockRenderer::new);
		event.registerEntityRenderer(EbrModEntities.HOWLER.get(), HowlerRenderer::new);
		event.registerEntityRenderer(EbrModEntities.HOWLER_CRAWL.get(), HowlerCrawlRenderer::new);
	}
}

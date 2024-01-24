
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.ebrn.init;

import woowz.ebrn.client.particle.MoldParticle;
import woowz.ebrn.client.particle.DustParticle;
import woowz.ebrn.client.particle.DebugParticleParticle;
import woowz.ebrn.client.particle.BloodParticle;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.api.distmarker.Dist;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class EbrModParticles {
	@SubscribeEvent
	public static void registerParticles(RegisterParticleProvidersEvent event) {
		event.registerSpriteSet(EbrModParticleTypes.BLOOD.get(), BloodParticle::provider);
		event.registerSpriteSet(EbrModParticleTypes.MOLD.get(), MoldParticle::provider);
		event.registerSpriteSet(EbrModParticleTypes.DUST.get(), DustParticle::provider);
		event.registerSpriteSet(EbrModParticleTypes.DEBUG_PARTICLE.get(), DebugParticleParticle::provider);
	}
}

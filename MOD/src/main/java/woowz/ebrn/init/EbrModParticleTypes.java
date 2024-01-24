
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.ebrn.init;

import woowz.ebrn.EbrMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleType;

public class EbrModParticleTypes {
	public static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, EbrMod.MODID);
	public static final RegistryObject<SimpleParticleType> BLOOD = REGISTRY.register("blood", () -> new SimpleParticleType(true));
	public static final RegistryObject<SimpleParticleType> MOLD = REGISTRY.register("mold", () -> new SimpleParticleType(true));
	public static final RegistryObject<SimpleParticleType> DUST = REGISTRY.register("dust", () -> new SimpleParticleType(false));
	public static final RegistryObject<SimpleParticleType> DEBUG_PARTICLE = REGISTRY.register("debug_particle", () -> new SimpleParticleType(true));
}

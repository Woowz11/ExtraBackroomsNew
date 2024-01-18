
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.ebrn.init;

import woowz.ebrn.EbrMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;

public class EbrModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, EbrMod.MODID);
	public static final RegistryObject<SoundEvent> EMPTY = REGISTRY.register("empty", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "empty")));
	public static final RegistryObject<SoundEvent> HOWLER_HURT = REGISTRY.register("howler.hurt", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "howler.hurt")));
	public static final RegistryObject<SoundEvent> HOWLER_LIVING = REGISTRY.register("howler.living", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "howler.living")));
}

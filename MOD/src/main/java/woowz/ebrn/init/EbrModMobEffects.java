
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package woowz.ebrn.init;

import woowz.ebrn.potion.ShakingMobEffect;
import woowz.ebrn.potion.DyspneaMobEffect;
import woowz.ebrn.potion.BrokenLegMobEffect;
import woowz.ebrn.potion.BlurredEyesMobEffect;
import woowz.ebrn.potion.BleedingMobEffect;
import woowz.ebrn.EbrMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.effect.MobEffect;

public class EbrModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, EbrMod.MODID);
	public static final RegistryObject<MobEffect> BLURRED_EYES = REGISTRY.register("blurred_eyes", () -> new BlurredEyesMobEffect());
	public static final RegistryObject<MobEffect> BLEEDING = REGISTRY.register("bleeding", () -> new BleedingMobEffect());
	public static final RegistryObject<MobEffect> SHAKING = REGISTRY.register("shaking", () -> new ShakingMobEffect());
	public static final RegistryObject<MobEffect> DYSPNEA = REGISTRY.register("dyspnea", () -> new DyspneaMobEffect());
	public static final RegistryObject<MobEffect> BROKEN_LEG = REGISTRY.register("broken_leg", () -> new BrokenLegMobEffect());
}

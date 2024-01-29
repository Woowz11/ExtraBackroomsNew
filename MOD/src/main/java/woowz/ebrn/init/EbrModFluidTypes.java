
/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package woowz.ebrn.init;

import woowz.ebrn.fluid.types.BlockMinecraftWaterFluidType;
import woowz.ebrn.EbrMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fluids.FluidType;

public class EbrModFluidTypes {
	public static final DeferredRegister<FluidType> REGISTRY = DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, EbrMod.MODID);
	public static final RegistryObject<FluidType> BLOCK_MINECRAFT_WATER_TYPE = REGISTRY.register("block_minecraft_water", () -> new BlockMinecraftWaterFluidType());
}


/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package woowz.ebrn.init;

import woowz.ebrn.fluid.BlockMinecraftWaterFluid;
import woowz.ebrn.EbrMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ItemBlockRenderTypes;

public class EbrModFluids {
	public static final DeferredRegister<Fluid> REGISTRY = DeferredRegister.create(ForgeRegistries.FLUIDS, EbrMod.MODID);
	public static final RegistryObject<FlowingFluid> BLOCK_MINECRAFT_WATER = REGISTRY.register("block_minecraft_water", () -> new BlockMinecraftWaterFluid.Source());
	public static final RegistryObject<FlowingFluid> FLOWING_BLOCK_MINECRAFT_WATER = REGISTRY.register("flowing_block_minecraft_water", () -> new BlockMinecraftWaterFluid.Flowing());

	@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
	public static class ClientSideHandler {
		@SubscribeEvent
		public static void clientSetup(FMLClientSetupEvent event) {
			ItemBlockRenderTypes.setRenderLayer(BLOCK_MINECRAFT_WATER.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_BLOCK_MINECRAFT_WATER.get(), RenderType.translucent());
		}
	}
}

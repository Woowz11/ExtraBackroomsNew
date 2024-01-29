
package woowz.ebrn.fluid;

import woowz.ebrn.init.EbrModItems;
import woowz.ebrn.init.EbrModFluids;
import woowz.ebrn.init.EbrModFluidTypes;
import woowz.ebrn.init.EbrModBlocks;

import net.minecraftforge.fluids.ForgeFlowingFluid;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.LiquidBlock;

public abstract class BlockMinecraftWaterFluid extends ForgeFlowingFluid {
	public static final ForgeFlowingFluid.Properties PROPERTIES = new ForgeFlowingFluid.Properties(() -> EbrModFluidTypes.BLOCK_MINECRAFT_WATER_TYPE.get(), () -> EbrModFluids.BLOCK_MINECRAFT_WATER.get(),
			() -> EbrModFluids.FLOWING_BLOCK_MINECRAFT_WATER.get()).explosionResistance(100f).bucket(() -> EbrModItems.BLOCK_MINECRAFT_WATER_BUCKET.get()).block(() -> (LiquidBlock) EbrModBlocks.BLOCK_MINECRAFT_WATER.get());

	private BlockMinecraftWaterFluid() {
		super(PROPERTIES);
	}

	public static class Source extends BlockMinecraftWaterFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends BlockMinecraftWaterFluid {
		protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
			super.createFluidStateDefinition(builder);
			builder.add(LEVEL);
		}

		public int getAmount(FluidState state) {
			return state.getValue(LEVEL);
		}

		public boolean isSource(FluidState state) {
			return false;
		}
	}
}

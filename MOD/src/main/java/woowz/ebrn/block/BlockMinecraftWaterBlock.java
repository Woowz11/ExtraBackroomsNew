
package woowz.ebrn.block;

import woowz.ebrn.init.EbrModFluids;

import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.LiquidBlock;

public class BlockMinecraftWaterBlock extends LiquidBlock {
	public BlockMinecraftWaterBlock() {
		super(() -> EbrModFluids.BLOCK_MINECRAFT_WATER.get(), BlockBehaviour.Properties.of(Material.WATER).strength(100f).noCollission().noLootTable());
	}
}

package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModBlocks;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class GeneratorCeilingLampProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (Math.random() > 0.4) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_LAMP.get().defaultBlockState(), 3);
		} else if (Math.random() > 0.05) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_LAMP_OFF.get().defaultBlockState(), 3);
		} else {
			if (Math.random() > 0.025) {
				world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_LAMP_GLITCHING.get().defaultBlockState(), 3);
			} else {
				world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_LAMP_GLITCHING_OFF.get().defaultBlockState(), 3);
			}
		}
		if ((world.getBlockState(BlockPos.containing(x, y + 1, z))).getBlock() == Blocks.AIR) {
			world.setBlock(BlockPos.containing(x, y + 1, z), EbrModBlocks.BLOCK_CONCRETE_1_CEILING.get().defaultBlockState(), 3);
		}
	}
}

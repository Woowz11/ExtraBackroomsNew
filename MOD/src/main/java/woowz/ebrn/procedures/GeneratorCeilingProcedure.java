package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModBlocks;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class GeneratorCeilingProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
		if (world.getBlockState(BlockPos.containing(x, y - 1, z)).canOcclude()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CONCRETE_WALL.get().defaultBlockState(), 3);
		} else {
			if (Math.random() > 0.995) {
				world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_EMPTY.get().defaultBlockState(), 3);
			} else {
				if (EbrModBlocks.BLOCK_CEILING_GENERATOR.get() == blockstate.getBlock()) {
					world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING.get().defaultBlockState(), 3);
				} else if (EbrModBlocks.BLOCK_CEILING_1_GENERATOR.get() == blockstate.getBlock()) {
					world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_1.get().defaultBlockState(), 3);
				} else if (EbrModBlocks.BLOCK_CEILING_2_GENERATOR.get() == blockstate.getBlock()) {
					world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_2.get().defaultBlockState(), 3);
				} else if (EbrModBlocks.BLOCK_CEILING_3_GENERATOR.get() == blockstate.getBlock()) {
					world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_3.get().defaultBlockState(), 3);
				} else if (EbrModBlocks.BLOCK_CEILING_4_GENERATOR.get() == blockstate.getBlock()) {
					world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_4.get().defaultBlockState(), 3);
				} else if (EbrModBlocks.BLOCK_CEILING_VENTILATION_GENERATOR.get() == blockstate.getBlock()) {
					world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_VENTILATION.get().defaultBlockState(), 3);
				}
			}
		}
		if (!world.getBlockState(BlockPos.containing(x, y + 1, z)).canOcclude()) {
			world.setBlock(BlockPos.containing(x, y + 1, z), EbrModBlocks.BLOCK_CONCRETE_1_CEILING.get().defaultBlockState(), 3);
		}
	}
}

package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModBlocks;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class GeneratorCeilingLampProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		BlockState on = Blocks.AIR.defaultBlockState();
		BlockState off = Blocks.AIR.defaultBlockState();
		if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == EbrModBlocks.BLOCK_CEILING_LAMP_GENERATOR.get()) {
			if (RandomProcedure.execute() > 0.95) {
				if (RandomProcedure.execute() > 0.5) {
					on = EbrModBlocks.BLOCK_CEILING_LAMP_GLITCHING.get().defaultBlockState();
				} else {
					on = EbrModBlocks.BLOCK_CEILING_LAMP_GLITCHING_OFF.get().defaultBlockState();
				}
			} else {
				on = EbrModBlocks.BLOCK_CEILING_LAMP.get().defaultBlockState();
			}
			off = EbrModBlocks.BLOCK_CEILING_LAMP_OFF.get().defaultBlockState();
		} else {
			on = EbrModBlocks.BLOCK_CEILING_LAMP_OFF.get().defaultBlockState();
			off = EbrModBlocks.BLOCK_CEILING_LAMP.get().defaultBlockState();
		}
		if (RandomProcedure.execute() > 0.05) {
			world.setBlock(BlockPos.containing(x, y, z), on, 3);
		} else {
			world.setBlock(BlockPos.containing(x, y, z), off, 3);
		}
		if ((world.getBlockState(BlockPos.containing(x, y + 1, z))).getBlock() == Blocks.AIR) {
			world.setBlock(BlockPos.containing(x, y + 1, z), EbrModBlocks.BLOCK_CONCRETE_1_CEILING.get().defaultBlockState(), 3);
		}
	}
}

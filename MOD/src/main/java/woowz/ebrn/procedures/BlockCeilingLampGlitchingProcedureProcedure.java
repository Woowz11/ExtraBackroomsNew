package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModBlocks;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class BlockCeilingLampGlitchingProcedureProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
		if (Math.random() > 0.5) {
			if (blockstate.getBlock() == EbrModBlocks.BLOCK_CEILING_LAMP_GLITCHING.get()) {
				world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_LAMP_GLITCHING_OFF.get().defaultBlockState(), 3);
			} else {
				world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_LAMP_GLITCHING.get().defaultBlockState(), 3);
			}
		}
	}
}

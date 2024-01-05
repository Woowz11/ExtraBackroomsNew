package woowz.ebrn.procedures;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class CeilingsBlockCheckFloorProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
		if (!CanPlaceItemReturnProcedure.execute(world, x, y - 1, z)) {
			LayCeilingDropBaseProcedure.execute(world, x, y, z, blockstate);
			world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
		}
	}
}

package woowz.ebrn.procedures;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class LayItemFallingProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (!CanPlaceItemReturnProcedure.execute(world, x, y - 1, z)) {
			{
				BlockPos _pos = BlockPos.containing(x, y, z);
				Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x + 0.5, y + 0.5, z + 0.5), null);
				world.destroyBlock(_pos, false);
			}
		}
	}
}

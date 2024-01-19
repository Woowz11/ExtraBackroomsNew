package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModBlocks;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

public class CheckEntitiesFloorProcedure {
	public static boolean execute(LevelAccessor world, double x, double y, double z) {
		boolean result = false;
		if (((world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(new ResourceLocation("ebr:entity_spawn_blocks"))) || world.getBlockState(BlockPos.containing(x, y, z)).canOcclude())
				&& !((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == EbrModBlocks.BLOCK_CONCRETE_1_CEILING.get())) {
			result = true;
		}
		if (result) {
			if (!((world.getBlockState(BlockPos.containing(x, y + 1, z))).getBlock() == Blocks.AIR)) {
				result = false;
			}
			if (!((world.getBlockState(BlockPos.containing(x, y + 2, z))).getBlock() == Blocks.AIR)) {
				result = false;
			}
			if (!((world.getBlockState(BlockPos.containing(x, y + 3, z))).getBlock() == Blocks.AIR)) {
				result = false;
			}
			if (!world.getEntitiesOfClass(Player.class, AABB.ofSize(new Vec3(x, y, z), 40, 40, 40), e -> true).isEmpty()) {
				result = false;
			}
		}
		return result;
	}
}

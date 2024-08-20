package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModBlocks;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

public class CanPlaceItemReturnProcedure {
	public static boolean execute(LevelAccessor world, double x, double y, double z) {
		boolean can = false;
		if (world.getBlockState(BlockPos.containing(x, y, z)).canOcclude()) {
			can = true;
		}
		if (((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == EbrModBlocks.BLOCK_METAL_PLATFORM.get() || (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == EbrModBlocks.BLOCK_METAL_PTALFORM_1.get()) && (new Object() {
			public Direction getDirection(BlockState _bs) {
				Property<?> _prop = _bs.getBlock().getStateDefinition().getProperty("facing");
				if (_prop instanceof DirectionProperty _dp)
					return _bs.getValue(_dp);
				_prop = _bs.getBlock().getStateDefinition().getProperty("axis");
				return _prop instanceof EnumProperty _ep && _ep.getPossibleValues().toArray()[0] instanceof Direction.Axis ? Direction.fromAxisAndDirection((Direction.Axis) _bs.getValue(_ep), Direction.AxisDirection.POSITIVE) : Direction.NORTH;
			}
		}.getDirection((world.getBlockState(BlockPos.containing(x, y, z))))) == Direction.UP) {
			can = true;
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(new ResourceLocation("ebr:tag_can_place_blocks")))) {
			can = true;
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(new ResourceLocation("minecraft:stairs")))
				&& !(((world.getBlockState(BlockPos.containing(x, y, z))).getBlock().getStateDefinition().getProperty("half") instanceof EnumProperty _getep13 ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getep13).toString() : "")
						.equals("top"))) {
			can = false;
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(new ResourceLocation("minecraft:slabs")))
				&& !(((world.getBlockState(BlockPos.containing(x, y, z))).getBlock().getStateDefinition().getProperty("type") instanceof EnumProperty _getep17 ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getep17).toString() : "")
						.equals("top"))) {
			can = false;
		}
		if ((world.getBlockState(BlockPos.containing(x, y + 2, z))).is(BlockTags.create(new ResourceLocation("ebr:tag_doors")))) {
			can = false;
		}
		return can;
	}
}


package woowz.ebrn.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import java.util.List;
import java.util.Collections;

public class BlockMetalSteps1RailingBlock extends Block implements SimpleWaterloggedBlock {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

	public BlockMetalSteps1RailingBlock() {
		super(BlockBehaviour.Properties.of(Material.METAL).sound(SoundType.METAL).strength(-1, 3600000).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(WATERLOGGED, false));
	}

	@Override
	public void appendHoverText(ItemStack itemstack, BlockGetter world, List<Component> list, TooltipFlag flag) {
		super.appendHoverText(itemstack, world, list, flag);
	}

	@Override
	public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
		return state.getFluidState().isEmpty();
	}

	@Override
	public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
		return 0;
	}

	@Override
	public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return Shapes.empty();
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return switch (state.getValue(FACING)) {
			default -> Shapes.or(box(0, 2, 8, 16, 4, 16), box(0, 9, 0, 16, 11, 8), box(15, 15, 13, 16, 18, 16), box(15, 18, 10, 16, 21, 13), box(15, 21, 7, 16, 24, 10), box(15, 24, 4, 16, 27, 7), box(15, 27, 1, 16, 30, 4), box(0, 15, 13, 1, 18, 16),
					box(0, 18, 10, 1, 21, 13), box(0, 21, 7, 1, 24, 10), box(0, 24, 4, 1, 27, 7), box(0, 27, 1, 1, 30, 4));
			case NORTH -> Shapes.or(box(0, 2, 0, 16, 4, 8), box(0, 9, 8, 16, 11, 16), box(0, 15, 0, 1, 18, 3), box(0, 18, 3, 1, 21, 6), box(0, 21, 6, 1, 24, 9), box(0, 24, 9, 1, 27, 12), box(0, 27, 12, 1, 30, 15), box(15, 15, 0, 16, 18, 3),
					box(15, 18, 3, 16, 21, 6), box(15, 21, 6, 16, 24, 9), box(15, 24, 9, 16, 27, 12), box(15, 27, 12, 16, 30, 15));
			case EAST -> Shapes.or(box(8, 2, 0, 16, 4, 16), box(0, 9, 0, 8, 11, 16), box(13, 15, 0, 16, 18, 1), box(10, 18, 0, 13, 21, 1), box(7, 21, 0, 10, 24, 1), box(4, 24, 0, 7, 27, 1), box(1, 27, 0, 4, 30, 1), box(13, 15, 15, 16, 18, 16),
					box(10, 18, 15, 13, 21, 16), box(7, 21, 15, 10, 24, 16), box(4, 24, 15, 7, 27, 16), box(1, 27, 15, 4, 30, 16));
			case WEST -> Shapes.or(box(0, 2, 0, 8, 4, 16), box(8, 9, 0, 16, 11, 16), box(0, 15, 15, 3, 18, 16), box(3, 18, 15, 6, 21, 16), box(6, 21, 15, 9, 24, 16), box(9, 24, 15, 12, 27, 16), box(12, 27, 15, 15, 30, 16), box(0, 15, 0, 3, 18, 1),
					box(3, 18, 0, 6, 21, 1), box(6, 21, 0, 9, 24, 1), box(9, 24, 0, 12, 27, 1), box(12, 27, 0, 15, 30, 1));
		};
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(FACING, WATERLOGGED);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		boolean flag = context.getLevel().getFluidState(context.getClickedPos()).getType() == Fluids.WATER;
		return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite()).setValue(WATERLOGGED, flag);
	}

	public BlockState rotate(BlockState state, Rotation rot) {
		return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
	}

	public BlockState mirror(BlockState state, Mirror mirrorIn) {
		return state.rotate(mirrorIn.getRotation(state.getValue(FACING)));
	}

	@Override
	public FluidState getFluidState(BlockState state) {
		return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
	}

	@Override
	public BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor world, BlockPos currentPos, BlockPos facingPos) {
		if (state.getValue(WATERLOGGED)) {
			world.scheduleTick(currentPos, Fluids.WATER, Fluids.WATER.getTickDelay(world));
		}
		return super.updateShape(state, facing, facingState, world, currentPos, facingPos);
	}

	@Override
	public List<ItemStack> getDrops(BlockState state, LootContext.Builder builder) {
		List<ItemStack> dropsOriginal = super.getDrops(state, builder);
		if (!dropsOriginal.isEmpty())
			return dropsOriginal;
		return Collections.singletonList(new ItemStack(this, 1));
	}
}

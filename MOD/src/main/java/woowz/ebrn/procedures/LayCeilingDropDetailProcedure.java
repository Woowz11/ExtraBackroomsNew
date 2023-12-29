package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;
import woowz.ebrn.init.EbrModItems;
import woowz.ebrn.init.EbrModBlocks;

import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

public class LayCeilingDropDetailProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, Entity entity) {
		if (entity == null)
			return;
		ItemStack plate_type = ItemStack.EMPTY;
		BlockState setthisblock = Blocks.AIR.defaultBlockState();
		double plates = 0;
		double plate = 0;
		double plate_2 = 0;
		double plate_3 = 0;
		double plate_4 = 0;
		double plate_5 = 0;
		double plate_6 = 0;
		double plate_7 = 0;
		double plate_1 = 0;
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).survival) {
			plate_1 = blockstate.getBlock().getStateDefinition().getProperty("ceiling_1") instanceof IntegerProperty _getip1 ? blockstate.getValue(_getip1) : -1;
			plate_2 = blockstate.getBlock().getStateDefinition().getProperty("ceiling_2") instanceof IntegerProperty _getip3 ? blockstate.getValue(_getip3) : -1;
			plate_3 = blockstate.getBlock().getStateDefinition().getProperty("ceiling_3") instanceof IntegerProperty _getip5 ? blockstate.getValue(_getip5) : -1;
			plate_4 = blockstate.getBlock().getStateDefinition().getProperty("ceiling_4") instanceof IntegerProperty _getip7 ? blockstate.getValue(_getip7) : -1;
			plate_5 = blockstate.getBlock().getStateDefinition().getProperty("ceiling_5") instanceof IntegerProperty _getip9 ? blockstate.getValue(_getip9) : -1;
			plate_6 = blockstate.getBlock().getStateDefinition().getProperty("ceiling_6") instanceof IntegerProperty _getip11 ? blockstate.getValue(_getip11) : -1;
			plate_7 = blockstate.getBlock().getStateDefinition().getProperty("ceiling_7") instanceof IntegerProperty _getip13 ? blockstate.getValue(_getip13) : -1;
			if (EbrModBlocks.LAY_CEILING_2.get() == blockstate.getBlock()) {
				plates = 2;
				setthisblock = EbrModBlocks.LAY_CEILING.get().defaultBlockState();
			}
			if (EbrModBlocks.LAY_CEILING_3.get() == blockstate.getBlock()) {
				plates = 3;
				setthisblock = EbrModBlocks.LAY_CEILING_2.get().defaultBlockState();
			}
			if (EbrModBlocks.LAY_CEILING_4.get() == blockstate.getBlock()) {
				plates = 4;
				setthisblock = EbrModBlocks.LAY_CEILING_3.get().defaultBlockState();
			}
			if (EbrModBlocks.LAY_CEILING_5.get() == blockstate.getBlock()) {
				plates = 5;
				setthisblock = EbrModBlocks.LAY_CEILING_4.get().defaultBlockState();
			}
			if (EbrModBlocks.LAY_CEILING_6.get() == blockstate.getBlock()) {
				plates = 6;
				setthisblock = EbrModBlocks.LAY_CEILING_5.get().defaultBlockState();
			}
			if (EbrModBlocks.LAY_CEILING_7.get() == blockstate.getBlock()) {
				plates = 7;
				setthisblock = EbrModBlocks.LAY_CEILING_6.get().defaultBlockState();
			}
			if (EbrModBlocks.LAY_CEILING_8.get() == blockstate.getBlock()) {
				plates = 8;
				setthisblock = EbrModBlocks.LAY_CEILING_7.get().defaultBlockState();
			}
			if (0 == (blockstate.getBlock().getStateDefinition().getProperty(("ceiling_" + Math.round(plates))) instanceof IntegerProperty _getip29 ? blockstate.getValue(_getip29) : -1)) {
				plate_type = new ItemStack(EbrModItems.ITEM_CEILING.get());
			} else {
				plate_type = new ItemStack(EbrModItems.ITEM_CEILING_1.get());
			}
			if (world instanceof ServerLevel _level) {
				ItemEntity entityToSpawn = new ItemEntity(_level, (x + 0.5), (y + 0.5), (z + 0.5), plate_type);
				entityToSpawn.setPickUpDelay(10);
				_level.addFreshEntity(entityToSpawn);
			}
			world.setBlock(BlockPos.containing(x, y, z), setthisblock, 3);
			{
				int _value = (int) plate_1;
				BlockPos _pos = BlockPos.containing(x, y, z);
				BlockState _bs = world.getBlockState(_pos);
				if (_bs.getBlock().getStateDefinition().getProperty("ceiling_1") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
					world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
			}
			{
				int _value = (int) plate_2;
				BlockPos _pos = BlockPos.containing(x, y, z);
				BlockState _bs = world.getBlockState(_pos);
				if (_bs.getBlock().getStateDefinition().getProperty("ceiling_2") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
					world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
			}
			{
				int _value = (int) plate_3;
				BlockPos _pos = BlockPos.containing(x, y, z);
				BlockState _bs = world.getBlockState(_pos);
				if (_bs.getBlock().getStateDefinition().getProperty("ceiling_3") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
					world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
			}
			{
				int _value = (int) plate_4;
				BlockPos _pos = BlockPos.containing(x, y, z);
				BlockState _bs = world.getBlockState(_pos);
				if (_bs.getBlock().getStateDefinition().getProperty("ceiling_4") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
					world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
			}
			{
				int _value = (int) plate_5;
				BlockPos _pos = BlockPos.containing(x, y, z);
				BlockState _bs = world.getBlockState(_pos);
				if (_bs.getBlock().getStateDefinition().getProperty("ceiling_5") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
					world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
			}
			{
				int _value = (int) plate_6;
				BlockPos _pos = BlockPos.containing(x, y, z);
				BlockState _bs = world.getBlockState(_pos);
				if (_bs.getBlock().getStateDefinition().getProperty("ceiling_6") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
					world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
			}
			{
				int _value = (int) plate_7;
				BlockPos _pos = BlockPos.containing(x, y, z);
				BlockState _bs = world.getBlockState(_pos);
				if (_bs.getBlock().getStateDefinition().getProperty("ceiling_7") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
					world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
			}
		}
	}
}

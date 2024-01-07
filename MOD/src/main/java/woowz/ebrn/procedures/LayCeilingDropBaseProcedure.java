package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModItems;
import woowz.ebrn.init.EbrModBlocks;

import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.server.level.ServerLevel;

public class LayCeilingDropBaseProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
		double plates = 0;
		double plate = 0;
		ItemStack plate_type = ItemStack.EMPTY;
		if (EbrModBlocks.LAY_CEILING.get() == blockstate.getBlock()) {
			plates = 1;
		}
		if (EbrModBlocks.LAY_CEILING_2.get() == blockstate.getBlock()) {
			plates = 2;
		}
		if (EbrModBlocks.LAY_CEILING_3.get() == blockstate.getBlock()) {
			plates = 3;
		}
		if (EbrModBlocks.LAY_CEILING_4.get() == blockstate.getBlock()) {
			plates = 4;
		}
		if (EbrModBlocks.LAY_CEILING_5.get() == blockstate.getBlock()) {
			plates = 5;
		}
		if (EbrModBlocks.LAY_CEILING_6.get() == blockstate.getBlock()) {
			plates = 6;
		}
		if (EbrModBlocks.LAY_CEILING_7.get() == blockstate.getBlock()) {
			plates = 7;
		}
		if (EbrModBlocks.LAY_CEILING_8.get() == blockstate.getBlock()) {
			plates = 8;
		}
		for (int index0 = 0; index0 < (int) plates; index0++) {
			plate = plate + 1;
			if (0 == (blockstate.getBlock().getStateDefinition().getProperty("type") instanceof IntegerProperty _getip17 ? blockstate.getValue(_getip17) : -1)) {
				plate_type = new ItemStack(EbrModItems.ITEM_CEILING.get());
			} else if (1 == (blockstate.getBlock().getStateDefinition().getProperty("type") instanceof IntegerProperty _getip19 ? blockstate.getValue(_getip19) : -1)) {
				plate_type = new ItemStack(EbrModItems.ITEM_CEILING_1.get());
			} else if (2 == (blockstate.getBlock().getStateDefinition().getProperty("type") instanceof IntegerProperty _getip21 ? blockstate.getValue(_getip21) : -1)) {
				plate_type = new ItemStack(EbrModBlocks.BLOCK_CEILING_2.get());
			} else {
				plate_type = new ItemStack(EbrModBlocks.BLOCK_CEILING_3.get());
			}
			if (world instanceof ServerLevel _level) {
				ItemEntity entityToSpawn = new ItemEntity(_level, (x + 0.5), (y + 0.5), (z + 0.5), plate_type);
				entityToSpawn.setPickUpDelay(10);
				_level.addFreshEntity(entityToSpawn);
			}
		}
	}
}

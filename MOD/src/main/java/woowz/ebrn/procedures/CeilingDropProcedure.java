package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;
import woowz.ebrn.init.EbrModItems;
import woowz.ebrn.init.EbrModBlocks;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

public class CeilingDropProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, Entity entity) {
		if (entity == null)
			return;
		if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).survival) {
			if (EbrModBlocks.BLOCK_CEILING.get() == blockstate.getBlock()) {
				if (world instanceof ServerLevel _level) {
					ItemEntity entityToSpawn = new ItemEntity(_level, (x + 0.5), (y - 0.5), (z + 0.5), new ItemStack(EbrModItems.ITEM_CEILING.get()));
					entityToSpawn.setPickUpDelay(20);
					_level.addFreshEntity(entityToSpawn);
				}
			} else if (EbrModBlocks.BLOCK_CEILING_1.get() == blockstate.getBlock()) {
				if (world instanceof ServerLevel _level) {
					ItemEntity entityToSpawn = new ItemEntity(_level, (x + 0.5), (y - 0.5), (z + 0.5), new ItemStack(EbrModItems.ITEM_CEILING_1.get()));
					entityToSpawn.setPickUpDelay(20);
					_level.addFreshEntity(entityToSpawn);
				}
			} else if (EbrModBlocks.BLOCK_CEILING_2.get() == blockstate.getBlock()) {
				if (world instanceof ServerLevel _level) {
					ItemEntity entityToSpawn = new ItemEntity(_level, (x + 0.5), (y - 0.5), (z + 0.5), new ItemStack(EbrModItems.ITEM_CEILING_2.get()));
					entityToSpawn.setPickUpDelay(20);
					_level.addFreshEntity(entityToSpawn);
				}
			} else if (EbrModBlocks.BLOCK_CEILING_3.get() == blockstate.getBlock()) {
				if (world instanceof ServerLevel _level) {
					ItemEntity entityToSpawn = new ItemEntity(_level, (x + 0.5), (y - 0.5), (z + 0.5), new ItemStack(EbrModItems.ITEM_CEILING_3.get()));
					entityToSpawn.setPickUpDelay(20);
					_level.addFreshEntity(entityToSpawn);
				}
			} else {
				if (world instanceof ServerLevel _level) {
					ItemEntity entityToSpawn = new ItemEntity(_level, (x + 0.5), (y - 0.5), (z + 0.5), new ItemStack(EbrModItems.ITEM_CEILING_4.get()));
					entityToSpawn.setPickUpDelay(20);
					_level.addFreshEntity(entityToSpawn);
				}
			}
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_EMPTY.get().defaultBlockState(), 3);
		}
	}
}

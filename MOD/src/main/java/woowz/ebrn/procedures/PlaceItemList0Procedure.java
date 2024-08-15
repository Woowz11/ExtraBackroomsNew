package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModItems;
import woowz.ebrn.init.EbrModBlocks;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;

public class PlaceItemList0Procedure {
	public static void execute(LevelAccessor world, double x, double y, double z, ItemStack itemstackiterator) {
		if (EbrModItems.ITEM_CEILING.get() == itemstackiterator.getItem() || EbrModItems.ITEM_CEILING_1.get() == itemstackiterator.getItem() || EbrModItems.ITEM_CEILING_2.get() == itemstackiterator.getItem()
				|| EbrModItems.ITEM_CEILING_3.get() == itemstackiterator.getItem() || EbrModItems.ITEM_CEILING_4.get() == itemstackiterator.getItem()) {
			if (EbrModBlocks.BLOCK_CEILING_EMPTY.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
				if (EbrModItems.ITEM_CEILING.get() == itemstackiterator.getItem()) {
					world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING.get().defaultBlockState(), 3);
				} else if (EbrModItems.ITEM_CEILING_1.get() == itemstackiterator.getItem()) {
					world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_1.get().defaultBlockState(), 3);
				} else if (EbrModItems.ITEM_CEILING_2.get() == itemstackiterator.getItem()) {
					world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_2.get().defaultBlockState(), 3);
				} else if (EbrModItems.ITEM_CEILING_3.get() == itemstackiterator.getItem()) {
					world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_3.get().defaultBlockState(), 3);
				} else {
					world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_4.get().defaultBlockState(), 3);
				}
			} else {
				PlaceItemCeilingProcedure.execute(world, x, y, z, itemstackiterator);
			}
		}
		if (EbrModItems.ITEM_BOTTLE.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_WATER.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_WATER.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_WATER_HALF.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_WATER_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_MINDAL.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_MINDAL.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_MINDAL_HALF.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_MINDAL_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_COLA.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_COLA.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_COLA_HALF.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_COLA_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_JUICE.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_JUICE.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_JUICE_HALF.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_JUICE_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_JUICE_RED.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_JUICE_RED.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_JUICE_RED_HALF.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_JUICE_RED_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_PAIN.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_PAIN.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_PAIN_HALF.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_PAIN_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_BLOOD.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_BLOOD.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_BLOOD_HALF.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_BLOOD_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CHOCOLADE_BAR.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CHOCOLADE_BAR.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CHOCOLADE_BAR_HALF.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CHOCOLADE_BAR_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CHOCOLADE_BAR_1.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CHOCOLADE_BAR_1.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CHOCOLADE_BAR_1_HALF.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CHOCOLADE_BAR_1_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CANDY.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CANDY.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_COOKIES.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_COOKIES.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_COOKIES_HALF.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_COOKIES_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CHIPS.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CHIPS.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BREAD.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BREAD.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BREAD_HALF.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BREAD_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BREAD_MOLD.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BREAD_MOLD.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BREAD_MOLD_HALF.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BREAD_MOLD_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_PILL.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_PILL.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_PILL_WHITE.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_PILL_WHITE.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_PILL_ORANGE.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_PILL_ORANGE.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CAN.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CAN_OPEN.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_OPEN.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CAN_EMPTY.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_EMPTY.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CAN_OPENER.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_OPENER.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_WATER_DIRTY.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_WATER_DIRTY.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_WATER_DIRTY_HALF.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_WATER_DIRTY_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CAN_1.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_1.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CAN_1_OPEN.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_1_OPEN.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_FORK.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_FORK.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_KNIFE.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_KNIFE.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_COCKROACH.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_COCKROACH.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_SPIDER.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_SPIDER.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CENTIPEDE.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CENTIPEDE.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_FLY.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_FLY.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_RAT.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_RAT.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CHOCOLADE.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CHOCOLADE.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CHOCOLADE_HALF.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CHOCOLADE_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CHOCOLADE_1.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CHOCOLADE_1.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CHOCOLADE_1_HALF.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CHOCOLADE_1_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_SCREWDRIVER.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_SCREWDRIVER.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BANDAGES.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BANDAGES.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_PILL_RED.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_PILL_RED.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_EMERGENCY_RATION.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_EMERGENCY_RATION.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_EMERGENCY_RATION_HALF.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_EMERGENCY_RATION_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_ROD.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_ROD.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CAN_2.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_2.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CAN_2_OPEN.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_2_OPEN.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_GPS.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_GPS.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CAN_3.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_3.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CAN_3_OPEN.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_3_OPEN.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_ROCK.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_ROCK.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_ROD_KNIFE.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_ROD_KNIFE.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_DUCT_TAPE.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_DUCT_TAPE.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_PAPER.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_PAPER.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CAN_4.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_4.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CAN_4_OPEN.get() == itemstackiterator.getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_4_OPEN.get().defaultBlockState(), 3);
		}
	}
}

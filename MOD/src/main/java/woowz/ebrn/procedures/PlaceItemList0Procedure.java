package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModItems;
import woowz.ebrn.init.EbrModBlocks;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;

public class PlaceItemList0Procedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (EbrModItems.ITEM_CEILING.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()
				|| EbrModItems.ITEM_CEILING_1.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()
				|| EbrModItems.ITEM_CEILING_2.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()
				|| EbrModItems.ITEM_CEILING_3.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			if (EbrModBlocks.BLOCK_CEILING_EMPTY.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
				if (EbrModItems.ITEM_CEILING.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
					world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING.get().defaultBlockState(), 3);
				} else if (EbrModItems.ITEM_CEILING_1.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
					world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_1.get().defaultBlockState(), 3);
				} else if (EbrModItems.ITEM_CEILING_2.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
					world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_2.get().defaultBlockState(), 3);
				} else {
					world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.BLOCK_CEILING_3.get().defaultBlockState(), 3);
				}
			} else {
				PlaceItemCeilingProcedure.execute(world, x, y, z, entity);
			}
		}
		if (EbrModItems.ITEM_BOTTLE.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_WATER.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_WATER.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_WATER_HALF.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_WATER_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_MINDAL.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_MINDAL.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_MINDAL_HALF.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_MINDAL_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_COLA.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_COLA.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_COLA_HALF.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_COLA_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_JUICE.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_JUICE.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_JUICE_HALF.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_JUICE_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_JUICE_RED.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_JUICE_RED.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_JUICE_RED_HALF.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_JUICE_RED_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_PAIN.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_PAIN.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_PAIN_HALF.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_PAIN_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_BLOOD.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_BLOOD.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_BLOOD_HALF.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_BLOOD_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CHOCOLADE_BAR.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CHOCOLADE_BAR.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CHOCOLADE_BAR_HALF.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CHOCOLADE_BAR_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CHOCOLADE_BAR_1.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CHOCOLADE_BAR_1.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CHOCOLADE_BAR_1_HALF.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CHOCOLADE_BAR_1_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CANDY.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CANDY.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_COOKIES.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_COOKIES.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_COOKIES_HALF.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_COOKIES_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CHIPS.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CHIPS.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BREAD.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BREAD.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BREAD_HALF.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BREAD_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BREAD_MOLD.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BREAD_MOLD.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BREAD_MOLD_HALF.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BREAD_MOLD_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_PILL.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_PILL.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_PILL_WHITE.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_PILL_WHITE.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_PILL_ORANGE.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_PILL_ORANGE.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CAN.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CAN_OPEN.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_OPEN.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CAN_EMPTY.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_EMPTY.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CAN_OPENER.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_OPENER.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_WATER_DIRTY.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_WATER_DIRTY.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_BOTTLE_WATER_DIRTY_HALF.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_BOTTLE_WATER_DIRTY_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CAN_1.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_1.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CAN_1_OPEN.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_1_OPEN.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_FORK.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_FORK.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_KNIFE.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_KNIFE.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_COCKROACH.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_COCKROACH.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_SPIDER.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_SPIDER.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CENTIPEDE.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CENTIPEDE.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_FLY.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_FLY.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_RAT.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_RAT.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CHOCOLADE.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CHOCOLADE.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CHOCOLADE_HALF.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CHOCOLADE_HALF.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CHOCOLADE_1.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CHOCOLADE_1.get().defaultBlockState(), 3);
		}
		if (EbrModItems.ITEM_CHOCOLADE_1_HALF.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CHOCOLADE_1_HALF.get().defaultBlockState(), 3);
		}
	}
}

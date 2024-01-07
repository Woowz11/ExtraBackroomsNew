package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModItems;
import woowz.ebrn.init.EbrModBlocks;

import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;

public class CheckThisBlockOrLayProcedure {
	public static boolean execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return false;
		boolean ItsLay = false;
		double id = 0;
		if (EbrModItems.ITEM_CEILING.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()
				|| EbrModItems.ITEM_CEILING_1.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()
				|| EbrModItems.ITEM_CEILING_2.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()
				|| EbrModItems.ITEM_CEILING_3.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) {
			id = (EbrModItems.ITEM_CEILING.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem())
					? 0
					: (EbrModItems.ITEM_CEILING_1.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem())
							? 1
							: (EbrModItems.ITEM_CEILING_2.get() == (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()) ? 2 : 3;
			if (EbrModBlocks.BLOCK_CEILING_EMPTY.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
				ItsLay = true;
			} else if ((EbrModBlocks.LAY_CEILING.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() || EbrModBlocks.LAY_CEILING_2.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()
					|| EbrModBlocks.LAY_CEILING_3.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() || EbrModBlocks.LAY_CEILING_4.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()
					|| EbrModBlocks.LAY_CEILING_5.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() || EbrModBlocks.LAY_CEILING_6.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()
					|| EbrModBlocks.LAY_CEILING_7.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock())
					&& ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock().getStateDefinition().getProperty("type") instanceof IntegerProperty _getip34
							? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getip34)
							: -1) == id) {
				ItsLay = true;
			}
		}
		return ItsLay;
	}
}

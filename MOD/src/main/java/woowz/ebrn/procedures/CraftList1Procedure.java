package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModBlocks;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.tags.ItemTags;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

public class CraftList1Procedure {
	public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, Entity entity) {
		if (entity == null)
			return;
		boolean has = false;
		if (blockstate.getBlock() == EbrModBlocks.LAY_CAN.get() && (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(ItemTags.create(new ResourceLocation("ebr:can_open_cans")))) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_OPEN.get().defaultBlockState(), 3);
			has = true;
		}
		if (blockstate.getBlock() == EbrModBlocks.LAY_CAN_1.get() && (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(ItemTags.create(new ResourceLocation("ebr:can_open_cans")))) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_1_OPEN.get().defaultBlockState(), 3);
			has = true;
		}
		if (blockstate.getBlock() == EbrModBlocks.LAY_CAN_2.get() && (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(ItemTags.create(new ResourceLocation("ebr:can_open_cans")))) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_2_OPEN.get().defaultBlockState(), 3);
			has = true;
		}
		if (blockstate.getBlock() == EbrModBlocks.LAY_CAN_3.get() && (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(ItemTags.create(new ResourceLocation("ebr:can_open_cans")))) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_3_OPEN.get().defaultBlockState(), 3);
			has = true;
		}
		if (blockstate.getBlock() == EbrModBlocks.LAY_CAN_4.get() && (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(ItemTags.create(new ResourceLocation("ebr:can_open_cans")))) {
			world.setBlock(BlockPos.containing(x, y, z), EbrModBlocks.LAY_CAN_4_OPEN.get().defaultBlockState(), 3);
			has = true;
		}
		if (has) {
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:items.cans.open")), SoundSource.PLAYERS, (float) 0.5, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:items.cans.open")), SoundSource.PLAYERS, (float) 0.5, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
		}
	}
}

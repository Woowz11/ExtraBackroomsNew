package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModItems;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.tags.ItemTags;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

import java.util.function.Supplier;
import java.util.Map;

public class CraftProcedureProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		boolean thatcan = false;
		ItemStack item1 = ItemStack.EMPTY;
		ItemStack item2 = ItemStack.EMPTY;
		ItemStack item3 = ItemStack.EMPTY;
		ItemStack item4 = ItemStack.EMPTY;
		ItemStack result = ItemStack.EMPTY;
		ItemStack save1 = ItemStack.EMPTY;
		ItemStack save2 = ItemStack.EMPTY;
		ItemStack save3 = ItemStack.EMPTY;
		ItemStack save4 = ItemStack.EMPTY;
		for (int i = (int) 0; i <= (int) 3; i++) {
			for (int i2 = (int) 0; i2 <= (int) 3; i2++) {
				if (i != i2) {
					for (int j = (int) 0; j <= (int) 3; j++) {
						if (i != i2 && i != j && i2 != j) {
							for (int j2 = (int) 0; j2 <= (int) 3; j2++) {
								if (i != i2 && i != j && i2 != j && j2 != i2 && j2 != j && j2 != i) {
									if (result.getItem() == Blocks.AIR.asItem()) {
										item1 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt ? ((Slot) _slt.get((int) i)).getItem() : ItemStack.EMPTY);
										item2 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt ? ((Slot) _slt.get((int) i2)).getItem() : ItemStack.EMPTY);
										item3 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt ? ((Slot) _slt.get((int) j)).getItem() : ItemStack.EMPTY);
										item4 = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt ? ((Slot) _slt.get((int) j2)).getItem() : ItemStack.EMPTY);
										if (EbrModItems.ITEM_ROD.get() == item1.getItem() && EbrModItems.ITEM_KNIFE.get() == item2.getItem() && EbrModItems.ITEM_DUCT_TAPE.get() == item3.getItem() && Blocks.AIR.asItem() == item4.getItem()) {
											result = new ItemStack(EbrModItems.ITEM_ROD_KNIFE.get());
										}
										if (EbrModItems.ITEM_CAN.get() == item1.getItem() && item2.is(ItemTags.create(new ResourceLocation("ebr:can_open_cans"))) && Blocks.AIR.asItem() == item3.getItem() && Blocks.AIR.asItem() == item4.getItem()) {
											result = new ItemStack(EbrModItems.ITEM_CAN_OPEN.get());
											thatcan = true;
											save1 = item2;
										}
										if (EbrModItems.ITEM_CAN_1.get() == item1.getItem() && item2.is(ItemTags.create(new ResourceLocation("ebr:can_open_cans"))) && Blocks.AIR.asItem() == item3.getItem() && Blocks.AIR.asItem() == item4.getItem()) {
											result = new ItemStack(EbrModItems.ITEM_CAN_1_OPEN.get());
											thatcan = true;
											save1 = item2;
										}
										if (EbrModItems.ITEM_CAN_2.get() == item1.getItem() && item2.is(ItemTags.create(new ResourceLocation("ebr:can_open_cans"))) && Blocks.AIR.asItem() == item3.getItem() && Blocks.AIR.asItem() == item4.getItem()) {
											result = new ItemStack(EbrModItems.ITEM_CAN_2_OPEN.get());
											thatcan = true;
											save1 = item2;
										}
										if (EbrModItems.ITEM_CAN_3.get() == item1.getItem() && item2.is(ItemTags.create(new ResourceLocation("ebr:can_open_cans"))) && Blocks.AIR.asItem() == item3.getItem() && Blocks.AIR.asItem() == item4.getItem()) {
											result = new ItemStack(EbrModItems.ITEM_CAN_3_OPEN.get());
											thatcan = true;
											save1 = item2;
										}
										if (EbrModItems.ITEM_CAN_4.get() == item1.getItem() && item2.is(ItemTags.create(new ResourceLocation("ebr:can_open_cans"))) && Blocks.AIR.asItem() == item3.getItem() && Blocks.AIR.asItem() == item4.getItem()) {
											result = new ItemStack(EbrModItems.ITEM_CAN_4_OPEN.get());
											thatcan = true;
											save1 = item2;
										}
									}
								}
							}
						}
					}
				}
			}
		}
		if (!(result.getItem() == Blocks.AIR.asItem())) {
			if (entity instanceof Player _player && _player.containerMenu instanceof Supplier _current && _current.get() instanceof Map _slots) {
				ItemStack _setstack = save1;
				_setstack.setCount(1);
				((Slot) _slots.get(0)).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
			if (entity instanceof Player _player && _player.containerMenu instanceof Supplier _current && _current.get() instanceof Map _slots) {
				ItemStack _setstack = save2;
				_setstack.setCount(1);
				((Slot) _slots.get(1)).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
			if (entity instanceof Player _player && _player.containerMenu instanceof Supplier _current && _current.get() instanceof Map _slots) {
				ItemStack _setstack = save3;
				_setstack.setCount(1);
				((Slot) _slots.get(2)).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
			if (entity instanceof Player _player && _player.containerMenu instanceof Supplier _current && _current.get() instanceof Map _slots) {
				ItemStack _setstack = save4;
				_setstack.setCount(1);
				((Slot) _slots.get(3)).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
			if (entity instanceof Player _player && _player.containerMenu instanceof Supplier _current && _current.get() instanceof Map _slots) {
				ItemStack _setstack = result;
				_setstack.setCount(1);
				((Slot) _slots.get(4)).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
			if (thatcan) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:items.cans.open")), SoundSource.PLAYERS, (float) 0.5,
								(float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
					} else {
						_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:items.cans.open")), SoundSource.PLAYERS, (float) 0.5, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
					}
				}
			}
		}
		if (!world.isClientSide() && world.getServer() != null)
			world.getServer().getPlayerList().broadcastSystemMessage(Component.literal((world.isClientSide() ? "CLIENT" : "SERVER")), false);
	}
}

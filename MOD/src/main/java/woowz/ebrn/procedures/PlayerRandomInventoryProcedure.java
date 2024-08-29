package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModItems;

import net.minecraftforge.items.ItemHandlerHelper;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

public class PlayerRandomInventoryProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (RandomProcedure.execute() > 0.5) {
			if (RandomProcedure.execute() > 0.5) {
				if (RandomProcedure.execute() > 0.5) {
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(EbrModItems.ITEM_BOTTLE_WATER.get());
						_setstack.setCount(2);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
				} else {
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(EbrModItems.ITEM_BOTTLE_MINDAL.get());
						_setstack.setCount(2);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
				}
			} else {
				if (RandomProcedure.execute() > 0.5) {
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(EbrModItems.ITEM_BOTTLE_COLA.get());
						_setstack.setCount(2);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
				} else {
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(EbrModItems.ITEM_BOTTLE_WATER_DIRTY.get());
						_setstack.setCount(2);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
				}
			}
		} else {
			if (RandomProcedure.execute() > 0.5) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(EbrModItems.ITEM_BOTTLE_JUICE.get());
					_setstack.setCount(2);
					ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
				}
			} else {
				if (RandomProcedure.execute() > 0.75) {
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(EbrModItems.ITEM_BOTTLE_JUICE_RED.get());
						_setstack.setCount(2);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
				} else {
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(EbrModItems.ITEM_BOTTLE_JUICE_RED.get());
						_setstack.setCount(1);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(EbrModItems.ITEM_BOTTLE_PAIN.get());
						_setstack.setCount(1);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
				}
			}
		}
		if (RandomProcedure.execute() > 0.5) {
			if (RandomProcedure.execute() > 0.5) {
				if (RandomProcedure.execute() > 0.5) {
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(EbrModItems.ITEM_CHOCOLADE_BAR_1.get());
						_setstack.setCount(2);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
				} else {
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(EbrModItems.ITEM_CHOCOLADE_BAR.get());
						_setstack.setCount(2);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
				}
			} else {
				if (RandomProcedure.execute() > 0.5) {
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(EbrModItems.ITEM_CHOCOLADE.get());
						_setstack.setCount(1);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
				} else {
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(EbrModItems.ITEM_CHOCOLADE_1.get());
						_setstack.setCount(1);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
				}
			}
		} else {
			if (RandomProcedure.execute() > 0.5) {
				if (RandomProcedure.execute() > 0.5) {
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(EbrModItems.ITEM_CHIPS.get());
						_setstack.setCount(1);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
				} else {
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(EbrModItems.ITEM_COOKIES.get());
						_setstack.setCount(1);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
				}
			} else {
				if (RandomProcedure.execute() > 0.5) {
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(EbrModItems.ITEM_EMERGENCY_RATION.get());
						_setstack.setCount(1);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
				} else {
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(EbrModItems.ITEM_BREAD.get());
						_setstack.setCount(1);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
				}
			}
		}
	}
}

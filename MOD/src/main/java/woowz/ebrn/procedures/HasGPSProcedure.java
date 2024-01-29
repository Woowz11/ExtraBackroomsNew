package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModItems;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

public class HasGPSProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		return entity instanceof Player _playerHasItem ? _playerHasItem.getInventory().contains(new ItemStack(EbrModItems.ITEM_GPS.get())) : false;
	}
}

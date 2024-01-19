
package woowz.ebrn.item;

import woowz.ebrn.procedures.EatEmergencyRationProcedure;
import woowz.ebrn.init.EbrModItems;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.network.chat.Component;

import java.util.List;

public class ItemEmergencyRationItem extends Item {
	public ItemEmergencyRationItem() {
		super(new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(0).saturationMod(0f).alwaysEat().build()));
	}

	@Override
	public int getUseDuration(ItemStack itemstack) {
		return 200;
	}

	@Override
	public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
		super.appendHoverText(itemstack, world, list, flag);
		list.add(Component.literal(
				"\u00A77\u041F\u0438\u0449\u0435\u0432\u043E\u0439 \u0440\u0430\u0446\u0438\u043E\u043D \u0441\u043E\u0441\u0442\u043E\u0438\u0442 \u0438\u0437 \u0442\u0440\u0451\u0445 \u0431\u0440\u0443\u0441\u043A\u043E\u0432 \u0438 \u0441\u043E\u0434\u0435\u0440\u0436\u0438\u0442 1-\u0434\u043D\u0435\u0432\u043D\u0443\u044E \u043D\u043E\u0440\u043C\u0443 \u043F\u0438\u0442\u0430\u043D\u0438\u044F. \u041F\u0440\u0438\u043D\u0438\u043C\u0430\u0439\u0442\u0435 \u043F\u0438\u0449\u0443 \u043F\u0440\u0438 \u0441\u0438\u043B\u044C\u043D\u043E\u043C \u0447\u0443\u0432\u0441\u0442\u0432\u0435 \u0433\u043E\u043B\u043E\u0434\u0430."));
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack retval = new ItemStack(EbrModItems.ITEM_EMERGENCY_RATION_HALF.get());
		super.finishUsingItem(itemstack, world, entity);
		double x = entity.getX();
		double y = entity.getY();
		double z = entity.getZ();
		EatEmergencyRationProcedure.execute(world, x, y, z, entity);
		if (itemstack.isEmpty()) {
			return retval;
		} else {
			if (entity instanceof Player player && !player.getAbilities().instabuild) {
				if (!player.getInventory().add(retval))
					player.drop(retval, false);
			}
			return itemstack;
		}
	}
}

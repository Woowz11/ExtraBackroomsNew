
package woowz.ebrn.item;

import woowz.ebrn.procedures.PlaceItemProcedure;
import woowz.ebrn.procedures.DrinkWaterDirtyProcedure;
import woowz.ebrn.init.EbrModItems;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.InteractionResult;
import net.minecraft.network.chat.Component;

import java.util.List;

public class ItemBottleWaterDirtyItem extends Item {
	public ItemBottleWaterDirtyItem() {
		super(new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.COMMON).food((new FoodProperties.Builder()).nutrition(0).saturationMod(0f).alwaysEat().build()));
	}

	@Override
	public UseAnim getUseAnimation(ItemStack itemstack) {
		return UseAnim.DRINK;
	}

	@Override
	public int getUseDuration(ItemStack itemstack) {
		return 100;
	}

	@Override
	public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
		super.appendHoverText(itemstack, world, list, flag);
		list.add(Component.literal(
				"\u00A77\u0412\u043D\u0443\u0442\u0440\u0438 \u0436\u0438\u0434\u043A\u043E\u0441\u0442\u044C \u0433\u043E\u043B\u0443\u0431\u043E\u0433\u043E \u0446\u0432\u0435\u0442\u0430, \u043F\u043E\u0445\u043E\u0436\u0435 \u043D\u0430 \u0432\u043E\u0434\u0443, \u043D\u043E \u0432\u043D\u0443\u0442\u0440\u0438 \u043F\u043B\u0430\u0432\u0430\u0435\u0442 \u043A\u0430\u043A\u043E\u0439-\u0442\u043E \u043C\u0443\u0441\u043E\u0440"));
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack retval = new ItemStack(EbrModItems.ITEM_BOTTLE_WATER_DIRTY_HALF.get());
		super.finishUsingItem(itemstack, world, entity);
		double x = entity.getX();
		double y = entity.getY();
		double z = entity.getZ();
		DrinkWaterDirtyProcedure.execute(world, x, y, z, entity);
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

	@Override
	public InteractionResult useOn(UseOnContext context) {
		super.useOn(context);
		PlaceItemProcedure.execute(context.getLevel(), context.getClickedPos().getX(), context.getClickedPos().getY(), context.getClickedPos().getZ(), context.getPlayer());
		return InteractionResult.SUCCESS;
	}
}

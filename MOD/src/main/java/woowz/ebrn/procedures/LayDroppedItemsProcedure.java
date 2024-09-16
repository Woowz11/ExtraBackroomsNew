package woowz.ebrn.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.item.ItemExpireEvent;

import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.ItemTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class LayDroppedItemsProcedure {
	@SubscribeEvent
	public static void onItemExpire(ItemExpireEvent event) {
		execute(event, event.getEntity().level, event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity(), event.getEntity().getItem());
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		execute(null, world, x, y, z, entity, itemstack);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		boolean water = false;
		if (event != null && event.isCancelable()) {
			event.setCanceled(true);
		}
		if (CanPlaceItemReturnProcedure.execute(world, x, y - 1, z) && itemstack.is(ItemTags.create(new ResourceLocation("ebr:items")))
				&& ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == Blocks.AIR || (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == Blocks.WATER)
				&& !(ForgeRegistries.ITEMS.getKey(itemstack.getItem()).toString()).contains("ceiling")) {
			water = (world.getFluidState(BlockPos.containing(x, y, z)).createLegacyBlock()).getBlock() == Blocks.WATER;
			world.setBlock(BlockPos.containing(x, y, z),
					ForgeRegistries.BLOCKS.getValue(new ResourceLocation((((ForgeRegistries.ITEMS.getKey(itemstack.getItem()).toString()).replace("item_", "lay_"))).toLowerCase(java.util.Locale.ENGLISH))).defaultBlockState(), 3);
			{
				BlockPos _pos = BlockPos.containing(x, y, z);
				BlockState _bs = world.getBlockState(_pos);
				if (_bs.getBlock().getStateDefinition().getProperty("waterlogged") instanceof BooleanProperty _booleanProp)
					world.setBlock(_pos, _bs.setValue(_booleanProp, water), 3);
			}
		}
		if (!entity.level.isClientSide())
			entity.discard();
	}
}

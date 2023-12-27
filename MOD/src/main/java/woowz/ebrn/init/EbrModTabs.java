
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.ebrn.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.CreativeModeTabEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class EbrModTabs {
	@SubscribeEvent
	public static void buildTabContentsModded(CreativeModeTabEvent.Register event) {
		event.registerCreativeModeTab(new ResourceLocation("ebr", "ebr_test_catergory"),
				builder -> builder.title(Component.translatable("item_group.ebr.ebr_test_catergory")).icon(() -> new ItemStack(EbrModBlocks.BLOCK_WALLPAPER.get())).displayItems((parameters, tabData) -> {
					tabData.accept(EbrModBlocks.BLOCK_WHITE.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_BLACK.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_SLAB.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_BOTTOM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_BOTTOM_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_BOTTOM_2.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_2.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_1_BOTTOM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_1_BOTTOM_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_1_BOTTOM_2.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_BOTTOM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_BOTTOM_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_BOTTOM_2.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_4.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_5.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_6.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_7.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CARPET.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CEILING.get().asItem());
				}).withSearchBar());
	}
}

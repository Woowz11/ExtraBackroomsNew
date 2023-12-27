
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
					tabData.accept(EbrModBlocks.BLOCK_WIP.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_WALL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_3.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_3_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_3_SLAB.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_SLAB.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_2.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_2_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_2_SLAB.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_1_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_1_SLAB.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_SLAB.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_CUBE_TUBE.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_WALL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_WALL_CORNER.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_STAIRS_VERTICAL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_WALL_SLIM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_WALL_BOTTOM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_WALL_SIDE.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_SLAB_VERTICAL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_SLAB_VERTICAL_SLIM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_WALL_TOP_HALF.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_PANEL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_BOTTOM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_BOTTOM_WALL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_BOTTOM_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_BOTTOM_2.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_BOTTOM_3_SLAB_VERTICAL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_BOTTOM_3_SLAB_VERTICAL_SLIM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_BOTTOM_2_PANEL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_TOP.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_BOTTOM_CEILING.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_BOTTOM_CEILING_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_TOP_CARPET_BOTTOM_CEILING.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_TOP_CARPET.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_2.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_1_SLAB_VERTICAL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_1_SLAB_VERTICAL_SLIM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_1_BOTTOM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_1_BOTTOM_SLAB_VERTICAL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_1_BOTTOM_SLAB_VERTICAL_SLIM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_1_BOTTOM_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_1_BOTTOM_2.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_SLAB.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_CUBE_TUBE.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_WALL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_WALL_CORNER.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_STAIRS_VERTICAL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_WALL_SLIM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_WALL_BOTTOM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_WALL_SIDE.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_SLAB_VERTICAL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_SLAB_VERTICAL_SLIM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_WALL_TOP_HALF.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_PANEL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_BOTTOM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_BOTTOM_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_BOTTOM_2.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_TOP.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_8.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_8_BOTTOM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_8_BOTTOM_CONCRETE.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_9.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_9_BOTTOM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_9_BOTTOM_CONCRETE.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_4.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_5.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_6.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_7.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_10.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_10_BOTTOM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CEILING.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CEILING_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CARPET.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CARPET_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CARPET_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CARPET_1_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CARPET_2.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CARPET_2_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CARPET_3.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CARPET_3_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_BOTTOM_TILES.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_TILES.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CEILING_LAMP.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CEILING_LAMP_OFF.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CEILING_LAMP_GLITCHING.get().asItem());
				}).withSearchBar());
	}
}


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
		event.registerCreativeModeTab(new ResourceLocation("ebr", "ebr_category_blocks"),
				builder -> builder.title(Component.translatable("item_group.ebr.ebr_category_blocks")).icon(() -> new ItemStack(EbrModBlocks.BLOCK_WALLPAPER.get())).displayItems((parameters, tabData) -> {
					tabData.accept(EbrModBlocks.BLOCK_WHITE.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_BLACK.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WIP.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_WALL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_3.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_3_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_3_SLAB.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_3_WALL_TOP_HALF.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_3_SLAB_VERTICAL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_SLAB.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_SLAB_VERTICAL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_WALL_TOP_HALF.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_2.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_2_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_2_SLAB.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_2_SLAB_VERTICAL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_2_WALL_TOP_HALF.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_1_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_1_SLAB.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_1_SLAB_VERTICAL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CONCRETE_1_WALL_TOP_HALF.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_TOP_CARPET_STAIRS.get().asItem());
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
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_TOP_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_BOTTOM_CEILING.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_BOTTOM_CEILING_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_TOP_CARPET_BOTTOM_CEILING.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_TOP_CARPET_2.get().asItem());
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
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_3_TOP_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_8.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_8_SLAB.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_8_BOTTOM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_8_BOTTOM_CONCRETE.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_9.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_9_SLAB.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_9_BOTTOM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_9_BOTTOM_CONCRETE.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_4.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_4_SLAB.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_4_SLAB_VERTICAL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_5.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_5_SLAB.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_5_SLAB_VERTICAL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_6.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_6_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_6_SLAB.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_7.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_7_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_7_SLAB.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_7_SLAB_VERTICAL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_7_STAIRS_VERTICAL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_7_TOP_CARPET_2.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_7_TOP_CONCRETE_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_7_FRONT_WALLPAPER_14.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_10.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_10_STAIRS_VERTICAL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_10_BOTTOM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_10_BOTTOM_STAIRS_VERTICAL.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_10_TOP_CARPET_2.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_11.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_12.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_13.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_14.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_14_BOTTOM_CEILING.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_14_BOTTOM_CEILING_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_14_TOP_CARPET_2.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CEILING_EMPTY.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CEILING.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CEILING_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CARPET.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CARPET_TOP_CONCRETE.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CARPET_TOP_CONCRETE_2.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CARPET_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CARPET_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CARPET_1_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CARPET_2.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CARPET_2_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CARPET_3.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CARPET_3_STAIRS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLPAPER_BOTTOM_TILES.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_TILES.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_BRICKS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_PLANKS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_PLANKS_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_PLANKS_2.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_PLANKS_3.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CEILING_LAMP.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CEILING_LAMP_OFF.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CEILING_LAMP_GLITCHING.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WINDOW.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WINDOW_TOP.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WINDOW_MIDDLE.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WINDOW_BOTTOM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_METAL_STEPS.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_METAL_STEPS_RAILING.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_METAL_RAILING.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_METAL_PLATFORM.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_METAL_STEPS_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_METAL_STEPS_1_RAILING.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_METAL_RAILING_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_METAL_PTALFORM_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLLAMP.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLLAMP_1.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLLAMP_AVENUE.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_WALLLAMP_RIVOLI.get().asItem());
				}).withSearchBar());
		event.registerCreativeModeTab(new ResourceLocation("ebr", "ebr_category_items"),
				builder -> builder.title(Component.translatable("item_group.ebr.ebr_category_items")).icon(() -> new ItemStack(EbrModItems.ITEM_CEILING.get())).displayItems((parameters, tabData) -> {
					tabData.accept(EbrModItems.ITEM_CEILING.get());
					tabData.accept(EbrModItems.ITEM_CEILING_1.get());
					tabData.accept(EbrModItems.ITEM_BOTTLE.get());
					tabData.accept(EbrModItems.ITEM_BOTTLE_WATER.get());
					tabData.accept(EbrModItems.ITEM_BOTTLE_WATER_HALF.get());
					tabData.accept(EbrModItems.ITEM_BOTTLE_MINDAL.get());
					tabData.accept(EbrModItems.ITEM_BOTTLE_MINDAL_HALF.get());
					tabData.accept(EbrModItems.ITEM_BOTTLE_COLA.get());
					tabData.accept(EbrModItems.ITEM_BOTTLE_COLA_HALF.get());
					tabData.accept(EbrModItems.ITEM_BOTTLE_JUICE.get());
					tabData.accept(EbrModItems.ITEM_BOTTLE_JUICE_HALF.get());
					tabData.accept(EbrModItems.ITEM_BOTTLE_JUICE_RED.get());
					tabData.accept(EbrModItems.ITEM_BOTTLE_JUICE_RED_HALF.get());
					tabData.accept(EbrModItems.ITEM_BOTTLE_PAIN.get());
					tabData.accept(EbrModItems.ITEM_BOTTLE_PAIN_HALF.get());
					tabData.accept(EbrModItems.ITEM_BOTTLE_BLOOD.get());
					tabData.accept(EbrModItems.ITEM_BOTTLE_BLOOD_HALF.get());
				}).withSearchBar());
		event.registerCreativeModeTab(new ResourceLocation("ebr", "ebr_category_lays"),
				builder -> builder.title(Component.translatable("item_group.ebr.ebr_category_lays")).icon(() -> new ItemStack(EbrModBlocks.LAY_CEILING.get())).displayItems((parameters, tabData) -> {
					tabData.accept(EbrModBlocks.LAY_CEILING.get().asItem());
					tabData.accept(EbrModBlocks.LAY_CEILING_2.get().asItem());
					tabData.accept(EbrModBlocks.LAY_CEILING_3.get().asItem());
					tabData.accept(EbrModBlocks.LAY_CEILING_4.get().asItem());
					tabData.accept(EbrModBlocks.LAY_CEILING_5.get().asItem());
					tabData.accept(EbrModBlocks.LAY_CEILING_6.get().asItem());
					tabData.accept(EbrModBlocks.LAY_CEILING_7.get().asItem());
					tabData.accept(EbrModBlocks.LAY_CEILING_8.get().asItem());
					tabData.accept(EbrModBlocks.LAY_BOTTLE.get().asItem());
					tabData.accept(EbrModBlocks.LAY_BOTTLE_BLOOD.get().asItem());
					tabData.accept(EbrModBlocks.LAY_BOTTLE_BLOOD_HALF.get().asItem());
					tabData.accept(EbrModBlocks.LAY_BOTTLE_COLA.get().asItem());
					tabData.accept(EbrModBlocks.LAY_BOTTLE_COLA_HALF.get().asItem());
					tabData.accept(EbrModBlocks.LAY_BOTTLE_WATER.get().asItem());
					tabData.accept(EbrModBlocks.LAY_BOTTLE_WATER_HALF.get().asItem());
					tabData.accept(EbrModBlocks.LAY_BOTTLE_MINDAL.get().asItem());
					tabData.accept(EbrModBlocks.LAY_BOTTLE_MINDAL_HALF.get().asItem());
					tabData.accept(EbrModBlocks.LAY_BOTTLE_JUICE.get().asItem());
					tabData.accept(EbrModBlocks.LAY_BOTTLE_JUICE_HALF.get().asItem());
					tabData.accept(EbrModBlocks.LAY_BOTTLE_JUICE_RED.get().asItem());
					tabData.accept(EbrModBlocks.LAY_BOTTLE_JUICE_RED_HALF.get().asItem());
					tabData.accept(EbrModBlocks.LAY_BOTTLE_PAIN.get().asItem());
					tabData.accept(EbrModBlocks.LAY_BOTTLE_PAIN_HALF.get().asItem());
				})

		);
		event.registerCreativeModeTab(new ResourceLocation("ebr", "ebr_category_generators"),
				builder -> builder.title(Component.translatable("item_group.ebr.ebr_category_generators")).icon(() -> new ItemStack(EbrModBlocks.BLOCK_CEILING_GENERATOR.get())).displayItems((parameters, tabData) -> {
					tabData.accept(EbrModBlocks.BLOCK_CEILING_GENERATOR.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CEILING_1_GENERATOR.get().asItem());
					tabData.accept(EbrModBlocks.BLOCK_CEILING_LAMP_GENERATOR.get().asItem());
				})

		);
	}
}

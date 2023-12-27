
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.ebrn.init;

import woowz.ebrn.EbrMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

public class EbrModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, EbrMod.MODID);
	public static final RegistryObject<Item> BLOCK_WHITE = block(EbrModBlocks.BLOCK_WHITE);
	public static final RegistryObject<Item> BLOCK_BLACK = block(EbrModBlocks.BLOCK_BLACK);
	public static final RegistryObject<Item> BLOCK_CONCRETE = block(EbrModBlocks.BLOCK_CONCRETE);
	public static final RegistryObject<Item> BLOCK_CONCRETE_STAIRS = block(EbrModBlocks.BLOCK_CONCRETE_STAIRS);
	public static final RegistryObject<Item> BLOCK_CONCRETE_SLAB = block(EbrModBlocks.BLOCK_CONCRETE_SLAB);
	public static final RegistryObject<Item> BLOCK_WALLPAPER = block(EbrModBlocks.BLOCK_WALLPAPER);
	public static final RegistryObject<Item> BLOCK_WALLPAPER_BOTTOM = block(EbrModBlocks.BLOCK_WALLPAPER_BOTTOM);
	public static final RegistryObject<Item> BLOCK_WALLPAPER_BOTTOM_1 = block(EbrModBlocks.BLOCK_WALLPAPER_BOTTOM_1);
	public static final RegistryObject<Item> BLOCK_WALLPAPER_BOTTOM_2 = block(EbrModBlocks.BLOCK_WALLPAPER_BOTTOM_2);
	public static final RegistryObject<Item> BLOCK_WALLPAPER_2 = block(EbrModBlocks.BLOCK_WALLPAPER_2);
	public static final RegistryObject<Item> BLOCK_WALLPAPER_1 = block(EbrModBlocks.BLOCK_WALLPAPER_1);
	public static final RegistryObject<Item> BLOCK_WALLPAPER_1_BOTTOM = block(EbrModBlocks.BLOCK_WALLPAPER_1_BOTTOM);
	public static final RegistryObject<Item> BLOCK_WALLPAPER_1_BOTTOM_1 = block(EbrModBlocks.BLOCK_WALLPAPER_1_BOTTOM_1);
	public static final RegistryObject<Item> BLOCK_WALLPAPER_1_BOTTOM_2 = block(EbrModBlocks.BLOCK_WALLPAPER_1_BOTTOM_2);
	public static final RegistryObject<Item> BLOCK_WALLPAPER_3 = block(EbrModBlocks.BLOCK_WALLPAPER_3);
	public static final RegistryObject<Item> BLOCK_WALLPAPER_3_BOTTOM = block(EbrModBlocks.BLOCK_WALLPAPER_3_BOTTOM);
	public static final RegistryObject<Item> BLOCK_WALLPAPER_3_BOTTOM_1 = block(EbrModBlocks.BLOCK_WALLPAPER_3_BOTTOM_1);
	public static final RegistryObject<Item> BLOCK_WALLPAPER_3_BOTTOM_2 = block(EbrModBlocks.BLOCK_WALLPAPER_3_BOTTOM_2);
	public static final RegistryObject<Item> BLOCK_WALLPAPER_4 = block(EbrModBlocks.BLOCK_WALLPAPER_4);
	public static final RegistryObject<Item> BLOCK_WALLPAPER_5 = block(EbrModBlocks.BLOCK_WALLPAPER_5);
	public static final RegistryObject<Item> BLOCK_WALLPAPER_6 = block(EbrModBlocks.BLOCK_WALLPAPER_6);
	public static final RegistryObject<Item> BLOCK_WALLPAPER_7 = block(EbrModBlocks.BLOCK_WALLPAPER_7);
	public static final RegistryObject<Item> BLOCK_CARPET = block(EbrModBlocks.BLOCK_CARPET);
	public static final RegistryObject<Item> BLOCK_CEILING = block(EbrModBlocks.BLOCK_CEILING);

	private static RegistryObject<Item> block(RegistryObject<Block> block) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));
	}
}

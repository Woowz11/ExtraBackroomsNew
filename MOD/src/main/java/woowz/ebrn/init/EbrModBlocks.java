
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.ebrn.init;

import woowz.ebrn.block.BlockWhiteBlock;
import woowz.ebrn.block.BlockWallpaperBottomBlock;
import woowz.ebrn.block.BlockWallpaperBottom2Block;
import woowz.ebrn.block.BlockWallpaperBottom1Block;
import woowz.ebrn.block.BlockWallpaperBlock;
import woowz.ebrn.block.BlockWallpaper7Block;
import woowz.ebrn.block.BlockWallpaper6Block;
import woowz.ebrn.block.BlockWallpaper5Block;
import woowz.ebrn.block.BlockWallpaper4Block;
import woowz.ebrn.block.BlockWallpaper3BottomBlock;
import woowz.ebrn.block.BlockWallpaper3Bottom2Block;
import woowz.ebrn.block.BlockWallpaper3Bottom1Block;
import woowz.ebrn.block.BlockWallpaper3Block;
import woowz.ebrn.block.BlockWallpaper2Block;
import woowz.ebrn.block.BlockWallpaper1BottomBlock;
import woowz.ebrn.block.BlockWallpaper1Bottom2Block;
import woowz.ebrn.block.BlockWallpaper1Bottom1Block;
import woowz.ebrn.block.BlockWallpaper1Block;
import woowz.ebrn.block.BlockConcreteStairsBlock;
import woowz.ebrn.block.BlockConcreteSlabBlock;
import woowz.ebrn.block.BlockConcreteBlock;
import woowz.ebrn.block.BlockCeilingBlock;
import woowz.ebrn.block.BlockCarpetBlock;
import woowz.ebrn.block.BlockBlackBlock;
import woowz.ebrn.EbrMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

public class EbrModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, EbrMod.MODID);
	public static final RegistryObject<Block> BLOCK_WHITE = REGISTRY.register("block_white", () -> new BlockWhiteBlock());
	public static final RegistryObject<Block> BLOCK_BLACK = REGISTRY.register("block_black", () -> new BlockBlackBlock());
	public static final RegistryObject<Block> BLOCK_CONCRETE = REGISTRY.register("block_concrete", () -> new BlockConcreteBlock());
	public static final RegistryObject<Block> BLOCK_CONCRETE_STAIRS = REGISTRY.register("block_concrete_stairs", () -> new BlockConcreteStairsBlock());
	public static final RegistryObject<Block> BLOCK_CONCRETE_SLAB = REGISTRY.register("block_concrete_slab", () -> new BlockConcreteSlabBlock());
	public static final RegistryObject<Block> BLOCK_WALLPAPER = REGISTRY.register("block_wallpaper", () -> new BlockWallpaperBlock());
	public static final RegistryObject<Block> BLOCK_WALLPAPER_BOTTOM = REGISTRY.register("block_wallpaper_bottom", () -> new BlockWallpaperBottomBlock());
	public static final RegistryObject<Block> BLOCK_WALLPAPER_BOTTOM_1 = REGISTRY.register("block_wallpaper_bottom_1", () -> new BlockWallpaperBottom1Block());
	public static final RegistryObject<Block> BLOCK_WALLPAPER_BOTTOM_2 = REGISTRY.register("block_wallpaper_bottom_2", () -> new BlockWallpaperBottom2Block());
	public static final RegistryObject<Block> BLOCK_WALLPAPER_2 = REGISTRY.register("block_wallpaper_2", () -> new BlockWallpaper2Block());
	public static final RegistryObject<Block> BLOCK_WALLPAPER_1 = REGISTRY.register("block_wallpaper_1", () -> new BlockWallpaper1Block());
	public static final RegistryObject<Block> BLOCK_WALLPAPER_1_BOTTOM = REGISTRY.register("block_wallpaper_1_bottom", () -> new BlockWallpaper1BottomBlock());
	public static final RegistryObject<Block> BLOCK_WALLPAPER_1_BOTTOM_1 = REGISTRY.register("block_wallpaper_1_bottom_1", () -> new BlockWallpaper1Bottom1Block());
	public static final RegistryObject<Block> BLOCK_WALLPAPER_1_BOTTOM_2 = REGISTRY.register("block_wallpaper_1_bottom_2", () -> new BlockWallpaper1Bottom2Block());
	public static final RegistryObject<Block> BLOCK_WALLPAPER_3 = REGISTRY.register("block_wallpaper_3", () -> new BlockWallpaper3Block());
	public static final RegistryObject<Block> BLOCK_WALLPAPER_3_BOTTOM = REGISTRY.register("block_wallpaper_3_bottom", () -> new BlockWallpaper3BottomBlock());
	public static final RegistryObject<Block> BLOCK_WALLPAPER_3_BOTTOM_1 = REGISTRY.register("block_wallpaper_3_bottom_1", () -> new BlockWallpaper3Bottom1Block());
	public static final RegistryObject<Block> BLOCK_WALLPAPER_3_BOTTOM_2 = REGISTRY.register("block_wallpaper_3_bottom_2", () -> new BlockWallpaper3Bottom2Block());
	public static final RegistryObject<Block> BLOCK_WALLPAPER_4 = REGISTRY.register("block_wallpaper_4", () -> new BlockWallpaper4Block());
	public static final RegistryObject<Block> BLOCK_WALLPAPER_5 = REGISTRY.register("block_wallpaper_5", () -> new BlockWallpaper5Block());
	public static final RegistryObject<Block> BLOCK_WALLPAPER_6 = REGISTRY.register("block_wallpaper_6", () -> new BlockWallpaper6Block());
	public static final RegistryObject<Block> BLOCK_WALLPAPER_7 = REGISTRY.register("block_wallpaper_7", () -> new BlockWallpaper7Block());
	public static final RegistryObject<Block> BLOCK_CARPET = REGISTRY.register("block_carpet", () -> new BlockCarpetBlock());
	public static final RegistryObject<Block> BLOCK_CEILING = REGISTRY.register("block_ceiling", () -> new BlockCeilingBlock());
}

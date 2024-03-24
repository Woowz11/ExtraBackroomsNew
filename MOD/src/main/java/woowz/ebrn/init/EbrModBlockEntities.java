
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.ebrn.init;

import woowz.ebrn.block.entity.BlockSwitchBlockEntity;
import woowz.ebrn.block.entity.BlockGeneratorRandomBlockBlockEntity;
import woowz.ebrn.EbrMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.Block;

public class EbrModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, EbrMod.MODID);
	public static final RegistryObject<BlockEntityType<?>> BLOCK_SWITCH_DEFAULT = register("block_switch_default", EbrModBlocks.BLOCK_SWITCH_DEFAULT, BlockSwitchBlockEntity::new);
	public static final RegistryObject<BlockEntityType<?>> BLOCK_GENERATOR_RANDOM_BLOCK = register("block_generator_random_block", EbrModBlocks.BLOCK_GENERATOR_RANDOM_BLOCK, BlockGeneratorRandomBlockBlockEntity::new);

	private static RegistryObject<BlockEntityType<?>> register(String registryname, RegistryObject<Block> block, BlockEntityType.BlockEntitySupplier<?> supplier) {
		return REGISTRY.register(registryname, () -> BlockEntityType.Builder.of(supplier, block.get()).build(null));
	}
}

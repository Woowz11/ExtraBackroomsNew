package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModBlocks;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

import java.util.Map;

public class SwitchProcedureBlockProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		BlockState result = Blocks.AIR.defaultBlockState();
		if (EbrModBlocks.BLOCK_CEILING_LAMP.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_CEILING_LAMP_OFF.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_CEILING_LAMP_OFF.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_CEILING_LAMP.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_WALLLAMP.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_WALLLAMP_DISABLE.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_WALLLAMP_DISABLE.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_WALLLAMP.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_WALLLAMP_1.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_WALLLAMP_1_DISABLE.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_WALLLAMP_1_DISABLE.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_WALLLAMP_1.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_WALLLAMP_AVENUE.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_WALLLAMP_AVENUE_DISABLE.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_WALLLAMP_AVENUE_DISABLE.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_WALLLAMP_AVENUE.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_WALLLAMP_RIVOLI.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_WALLLAMP_RIVOLI_DISABLE.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_WALLLAMP_RIVOLI_DISABLE.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_WALLLAMP_RIVOLI.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_WALLLAMP_PRESSURE.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_WALLLAMP_PRESSURE_DISABLE.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_WALLLAMP_PRESSURE_DISABLE.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_WALLLAMP_PRESSURE.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_WALLLAMP_FLUORESCENT.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_WALLLAMP_FLUORESCENT_DISABLE.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_WALLLAMP_FLUORESCENT_DISABLE.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_WALLLAMP_FLUORESCENT.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_WALLLAMP_CANDLE.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_WALLLAMP_CANDLE_DISABLE.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_WALLLAMP_CANDLE_DISABLE.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_WALLLAMP_CANDLE.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_CEILING_LAMP_HANGING.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_CEILING_LAMP_HANGING_DISABLE.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_CEILING_LAMP_HANGING_DISABLE.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_CEILING_LAMP_HANGING.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_WALLLAMP_POOL.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_WALLLAMP_POOL_DISABLE.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_WALLLAMP_POOL_DISABLE.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_WALLLAMP_POOL.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_CEILING_LAMP_FLUORESCENT.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_CEILING_LAMP_FLUORESCENT_DISABLE.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_CEILING_LAMP_FLUORESCENT_DISABLE.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_CEILING_LAMP_FLUORESCENT.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_WALLLAMP_SMALL.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_WALLLAMP_SMALL_DISABLE.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_WALLLAMP_SMALL_DISABLE.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_WALLLAMP_SMALL.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_CEILING_LAMP_RED.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_CEILING_LAMP_RED_OFF.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_CEILING_LAMP_RED_OFF.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_CEILING_LAMP_RED.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_BLACK.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_WHITE.get().defaultBlockState();
		}
		if (EbrModBlocks.BLOCK_WHITE.get() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			result = EbrModBlocks.BLOCK_BLACK.get().defaultBlockState();
		}
		if (result.getBlock() == Blocks.AIR) {
			if (!world.isClientSide() && world.getServer() != null)
				world.getServer().getPlayerList().broadcastSystemMessage(Component.literal(("\u00A7c\u0411\u043B\u043E\u043A [\u00A74" + ForgeRegistries.BLOCKS.getKey((world.getBlockState(BlockPos.containing(x, y, z))).getBlock()).toString()
						+ "\u00A7c] (\u00A74" + x + ", " + y + ", " + z
						+ "\u00A7c) \u043D\u0435 \u043C\u043E\u0436\u0435\u0442 \u0431\u044B\u0442\u044C \u043F\u0435\u0440\u0435\u043A\u043B\u044E\u0447\u0435\u043D \u043F\u0435\u0440\u0435\u043A\u043B\u044E\u0447\u0430\u0442\u0435\u043B\u0435\u043C!")),
						false);
		} else {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = result;
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		}
	}
}

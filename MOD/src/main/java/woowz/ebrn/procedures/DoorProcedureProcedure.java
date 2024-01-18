package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModBlocks;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

import java.util.Map;

public class DoorProcedureProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
		BlockState result = Blocks.AIR.defaultBlockState();
		if (EbrModBlocks.BLOCK_DOOR.get() == blockstate.getBlock()) {
			result = EbrModBlocks.BLOCK_DOOR_OPEN.get().defaultBlockState();
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y - 1, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.open.metal")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, (y - 1), z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.open.metal")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
		}
		if (EbrModBlocks.BLOCK_DOOR_OPEN.get() == blockstate.getBlock()) {
			result = EbrModBlocks.BLOCK_DOOR.get().defaultBlockState();
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y - 1, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.close")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, (y - 1), z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.close")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
		}
		if (EbrModBlocks.BLOCK_DOOR_MIRRORED.get() == blockstate.getBlock()) {
			result = EbrModBlocks.BLOCK_DOOR_MIRRORED_OPEN.get().defaultBlockState();
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y - 1, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.open.metal")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, (y - 1), z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.open.metal")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
		}
		if (EbrModBlocks.BLOCK_DOOR_MIRRORED_OPEN.get() == blockstate.getBlock()) {
			result = EbrModBlocks.BLOCK_DOOR_MIRRORED.get().defaultBlockState();
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y - 1, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.close")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, (y - 1), z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.close")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
		}
		if (EbrModBlocks.BLOCK_DOOR_1.get() == blockstate.getBlock()) {
			result = EbrModBlocks.BLOCK_DOOR_1_OPEN.get().defaultBlockState();
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y - 1, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.open.metal")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, (y - 1), z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.open.metal")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
		}
		if (EbrModBlocks.BLOCK_DOOR_1_OPEN.get() == blockstate.getBlock()) {
			result = EbrModBlocks.BLOCK_DOOR_1.get().defaultBlockState();
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y - 1, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.close")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, (y - 1), z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.close")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
		}
		if (EbrModBlocks.BLOCK_DOOR_1_MIRRORED.get() == blockstate.getBlock()) {
			result = EbrModBlocks.BLOCK_DOOR_1_MIRRORED_OPEN.get().defaultBlockState();
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y - 1, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.open.metal")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, (y - 1), z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.open.metal")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
		}
		if (EbrModBlocks.BLOCK_DOOR_1_MIRRORED_OPEN.get() == blockstate.getBlock()) {
			result = EbrModBlocks.BLOCK_DOOR_1_MIRRORED.get().defaultBlockState();
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y - 1, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.close")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, (y - 1), z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.close")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
		}
		if (EbrModBlocks.BLOCK_DOOR_2.get() == blockstate.getBlock()) {
			result = EbrModBlocks.BLOCK_DOOR_2_OPEN.get().defaultBlockState();
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y - 1, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.open.wood")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, (y - 1), z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.open.wood")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
		}
		if (EbrModBlocks.BLOCK_DOOR_2_OPEN.get() == blockstate.getBlock()) {
			result = EbrModBlocks.BLOCK_DOOR_2.get().defaultBlockState();
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y - 1, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.close")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, (y - 1), z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.close")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
		}
		if (EbrModBlocks.BLOCK_DOOR_2_MIRRORED.get() == blockstate.getBlock()) {
			result = EbrModBlocks.BLOCK_DOOR_2_MIRRORED_OPEN.get().defaultBlockState();
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y - 1, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.open.wood")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, (y - 1), z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.open.wood")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
		}
		if (EbrModBlocks.BLOCK_DOOR_2_MIRRORED_OPEN.get() == blockstate.getBlock()) {
			result = EbrModBlocks.BLOCK_DOOR_2_MIRRORED.get().defaultBlockState();
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y - 1, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.close")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, (y - 1), z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.close")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
		}
		if (EbrModBlocks.BLOCK_DOOR_3.get() == blockstate.getBlock()) {
			result = EbrModBlocks.BLOCK_DOOR_3_OPEN.get().defaultBlockState();
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y - 1, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.open.wood")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, (y - 1), z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.open.wood")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
		}
		if (EbrModBlocks.BLOCK_DOOR_3_OPEN.get() == blockstate.getBlock()) {
			result = EbrModBlocks.BLOCK_DOOR_3.get().defaultBlockState();
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y - 1, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.close")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, (y - 1), z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.close")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
		}
		if (EbrModBlocks.BLOCK_DOOR_3_MIRRORED.get() == blockstate.getBlock()) {
			result = EbrModBlocks.BLOCK_DOOR_3_MIRRORED_OPEN.get().defaultBlockState();
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y - 1, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.open.wood")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, (y - 1), z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.open.wood")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
		}
		if (EbrModBlocks.BLOCK_DOOR_3_MIRRORED_OPEN.get() == blockstate.getBlock()) {
			result = EbrModBlocks.BLOCK_DOOR_3_MIRRORED.get().defaultBlockState();
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y - 1, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.close")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, (y - 1), z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.close")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
		}
		if (EbrModBlocks.BLOCK_TRAPDOOR.get() == blockstate.getBlock()) {
			result = EbrModBlocks.BLOCK_TRAPDOOR_OPEN.get().defaultBlockState();
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y + 1, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.trapdoor")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, (y + 1), z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.trapdoor")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
		}
		if (EbrModBlocks.BLOCK_TRAPDOOR_OPEN.get() == blockstate.getBlock()) {
			result = EbrModBlocks.BLOCK_TRAPDOOR.get().defaultBlockState();
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y + 1, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.trapdoor")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, (y + 1), z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:doors.trapdoor")), SoundSource.BLOCKS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
		}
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

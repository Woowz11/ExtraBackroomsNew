package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;
import woowz.ebrn.init.EbrModItems;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.nbt.ListTag;
import net.minecraft.core.BlockPos;

import java.util.List;
import java.util.ArrayList;

public class SwitchProcedureProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (!((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == EbrModItems.TOOL_CONNECTOR.get())) {
			if (EbrModVariables.MapVariables.get(world).public_ebr) {
				if (!(new Object() {
					public boolean getValue(LevelAccessor world, BlockPos pos, String tag) {
						BlockEntity blockEntity = world.getBlockEntity(pos);
						if (blockEntity != null)
							return blockEntity.getPersistentData().getBoolean(tag);
						return false;
					}
				}.getValue(world, BlockPos.containing(x, y, z), "wait"))) {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:block.switch")), SoundSource.BLOCKS, (float) 0.25,
									(float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
						} else {
							_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ebr:block.switch")), SoundSource.BLOCKS, (float) 0.25, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
						}
					}
					for (Vec3 vectoriterator : ((new Object() {
						public List<Vec3> get(LevelAccessor _world, BlockPos _blockPos, String _name) {
							List<Vec3> _list = new ArrayList<>();
							BlockEntity _blockEntity = world.getBlockEntity(_blockPos);
							if (_blockEntity != null) {
								try {
									ListTag _parentListTag = _blockEntity.getPersistentData().getList(_name, 9);
									for (int _i = 0; _i < _parentListTag.size(); ++_i) {
										ListTag _childListTag = _parentListTag.getList(_i);
										_list.add(new Vec3(_childListTag.getDouble(0), _childListTag.getDouble(1), _childListTag.getDouble(2)));
									}
								} catch (Exception _e) {
								}
							}
							return _list;
						}
					}).get(world, BlockPos.containing(x, y, z), "blocks"))) {
						SwitchProcedureBlockProcedure.execute(world, (x + (vectoriterator).x()), (y + (vectoriterator).y()), (z + (vectoriterator).z()));
					}
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null)
							_blockEntity.getPersistentData().putBoolean("wait", true);
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
					SwitchProcedureTickProcedure.execute(world, x, y, z);
				}
			}
		}
	}
}

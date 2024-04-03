package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModParticleTypes;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.nbt.ListTag;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.BlockPos;

import java.util.List;
import java.util.ArrayList;

public class ToolConnectorInfoProcedure {
	public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		BlockState switch_block = Blocks.AIR.defaultBlockState();
		if (world.isClientSide()) {
			if ((itemstack.getOrCreateTag().getString("switch_name")).equals("")) {
				if (entity instanceof Player _player && !_player.level.isClientSide())
					_player.displayClientMessage(Component.literal(
							"\u00A7c\u041A\u043E\u043D\u043D\u0435\u043A\u0442\u043E\u0440 \u043D\u0435 \u0441\u0432\u044F\u0437\u0430\u043D \u043D\u0438 \u0441 \u043A\u0430\u043A\u0438\u043C \u043F\u0435\u0440\u0435\u043A\u043B\u044E\u0447\u0430\u0442\u0435\u043B\u0435\u043C!"),
							false);
			} else {
				switch_block = (world.getBlockState(BlockPos.containing(((new Object() {
					public Vec3 get(ItemStack _itemStack, String _name) {
						Vec3 _vec3 = Vec3.ZERO;
						try {
							ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
							_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
						} catch (Exception _e) {
						}
						return _vec3;
					}
				}).get(itemstack, "switch")).x(), ((new Object() {
					public Vec3 get(ItemStack _itemStack, String _name) {
						Vec3 _vec3 = Vec3.ZERO;
						try {
							ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
							_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
						} catch (Exception _e) {
						}
						return _vec3;
					}
				}).get(itemstack, "switch")).y(), ((new Object() {
					public Vec3 get(ItemStack _itemStack, String _name) {
						Vec3 _vec3 = Vec3.ZERO;
						try {
							ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
							_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
						} catch (Exception _e) {
						}
						return _vec3;
					}
				}).get(itemstack, "switch")).z())));
				if (entity instanceof Player _player && !_player.level.isClientSide())
					_player.displayClientMessage(Component.literal("\u00A7a[]=========================[]"), false);
				if (entity instanceof Player _player && !_player.level.isClientSide())
					_player.displayClientMessage(
							Component.literal(("\u00A7a\u041F\u0435\u0440\u0435\u043A\u043B\u044E\u0447\u0430\u0442\u0435\u043B\u044C [\u00A72" + itemstack.getOrCreateTag().getString("switch_name") + "\u00A7a] (\u00A72" + ((new Object() {
								public Vec3 get(ItemStack _itemStack, String _name) {
									Vec3 _vec3 = Vec3.ZERO;
									try {
										ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
										_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
									} catch (Exception _e) {
									}
									return _vec3;
								}
							}).get(itemstack, "switch")).x() + ", " + ((new Object() {
								public Vec3 get(ItemStack _itemStack, String _name) {
									Vec3 _vec3 = Vec3.ZERO;
									try {
										ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
										_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
									} catch (Exception _e) {
									}
									return _vec3;
								}
							}).get(itemstack, "switch")).y() + ", " + ((new Object() {
								public Vec3 get(ItemStack _itemStack, String _name) {
									Vec3 _vec3 = Vec3.ZERO;
									try {
										ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
										_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
									} catch (Exception _e) {
									}
									return _vec3;
								}
							}).get(itemstack, "switch")).z() + "\u00A7a)")), false);
				world.addParticle((SimpleParticleType) (EbrModParticleTypes.DEBUG_PARTICLE.get()), (((new Object() {
					public Vec3 get(ItemStack _itemStack, String _name) {
						Vec3 _vec3 = Vec3.ZERO;
						try {
							ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
							_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
						} catch (Exception _e) {
						}
						return _vec3;
					}
				}).get(itemstack, "switch")).x() + 0.5), (((new Object() {
					public Vec3 get(ItemStack _itemStack, String _name) {
						Vec3 _vec3 = Vec3.ZERO;
						try {
							ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
							_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
						} catch (Exception _e) {
						}
						return _vec3;
					}
				}).get(itemstack, "switch")).y() + 0.5), (((new Object() {
					public Vec3 get(ItemStack _itemStack, String _name) {
						Vec3 _vec3 = Vec3.ZERO;
						try {
							ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
							_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
						} catch (Exception _e) {
						}
						return _vec3;
					}
				}).get(itemstack, "switch")).z() + 0.5), 0, 0, 0);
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
				}).get(world, BlockPos.containing(((new Object() {
					public Vec3 get(ItemStack _itemStack, String _name) {
						Vec3 _vec3 = Vec3.ZERO;
						try {
							ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
							_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
						} catch (Exception _e) {
						}
						return _vec3;
					}
				}).get(itemstack, "switch")).x(), ((new Object() {
					public Vec3 get(ItemStack _itemStack, String _name) {
						Vec3 _vec3 = Vec3.ZERO;
						try {
							ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
							_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
						} catch (Exception _e) {
						}
						return _vec3;
					}
				}).get(itemstack, "switch")).y(), ((new Object() {
					public Vec3 get(ItemStack _itemStack, String _name) {
						Vec3 _vec3 = Vec3.ZERO;
						try {
							ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
							_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
						} catch (Exception _e) {
						}
						return _vec3;
					}
				}).get(itemstack, "switch")).z()), "blocks"))) {
					world.addParticle((SimpleParticleType) (EbrModParticleTypes.DEBUG_PARTICLE.get()), (((new Object() {
						public Vec3 get(ItemStack _itemStack, String _name) {
							Vec3 _vec3 = Vec3.ZERO;
							try {
								ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
								_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
							} catch (Exception _e) {
							}
							return _vec3;
						}
					}).get(itemstack, "switch")).x() + (vectoriterator).x() + 0.5), (((new Object() {
						public Vec3 get(ItemStack _itemStack, String _name) {
							Vec3 _vec3 = Vec3.ZERO;
							try {
								ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
								_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
							} catch (Exception _e) {
							}
							return _vec3;
						}
					}).get(itemstack, "switch")).y() + (vectoriterator).y() + 0.5), (((new Object() {
						public Vec3 get(ItemStack _itemStack, String _name) {
							Vec3 _vec3 = Vec3.ZERO;
							try {
								ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
								_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
							} catch (Exception _e) {
							}
							return _vec3;
						}
					}).get(itemstack, "switch")).z() + (vectoriterator).z() + 0.5), 0, 0, 0);
					if (entity instanceof Player _player && !_player.level.isClientSide())
						_player.displayClientMessage(Component.literal(("\u00A7e\u0411\u043B\u043E\u043A [\u00A76" + ForgeRegistries.BLOCKS.getKey((world.getBlockState(BlockPos.containing(((new Object() {
							public Vec3 get(ItemStack _itemStack, String _name) {
								Vec3 _vec3 = Vec3.ZERO;
								try {
									ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
									_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
								} catch (Exception _e) {
								}
								return _vec3;
							}
						}).get(itemstack, "switch")).x() + (vectoriterator).x(), ((new Object() {
							public Vec3 get(ItemStack _itemStack, String _name) {
								Vec3 _vec3 = Vec3.ZERO;
								try {
									ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
									_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
								} catch (Exception _e) {
								}
								return _vec3;
							}
						}).get(itemstack, "switch")).y() + (vectoriterator).y(), ((new Object() {
							public Vec3 get(ItemStack _itemStack, String _name) {
								Vec3 _vec3 = Vec3.ZERO;
								try {
									ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
									_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
								} catch (Exception _e) {
								}
								return _vec3;
							}
						}).get(itemstack, "switch")).z() + (vectoriterator).z()))).getBlock()).toString() + "\u00A7e] (\u00A76" + (((new Object() {
							public Vec3 get(ItemStack _itemStack, String _name) {
								Vec3 _vec3 = Vec3.ZERO;
								try {
									ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
									_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
								} catch (Exception _e) {
								}
								return _vec3;
							}
						}).get(itemstack, "switch")).x() + (vectoriterator).x()) + ", " + (((new Object() {
							public Vec3 get(ItemStack _itemStack, String _name) {
								Vec3 _vec3 = Vec3.ZERO;
								try {
									ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
									_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
								} catch (Exception _e) {
								}
								return _vec3;
							}
						}).get(itemstack, "switch")).y() + (vectoriterator).y()) + ", " + (((new Object() {
							public Vec3 get(ItemStack _itemStack, String _name) {
								Vec3 _vec3 = Vec3.ZERO;
								try {
									ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
									_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
								} catch (Exception _e) {
								}
								return _vec3;
							}
						}).get(itemstack, "switch")).z() + (vectoriterator).z()) + "\u00A7e) " + ("{\u00A76" + (vectoriterator).x() + ", " + (vectoriterator).y() + ", " + (vectoriterator).z() + "\u00A7e}"))), false);
				}
				if (entity instanceof Player _player && !_player.level.isClientSide())
					_player.displayClientMessage(Component.literal("\u00A7a[]=========================[]"), false);
			}
		}
	}
}

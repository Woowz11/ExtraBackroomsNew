package woowz.ebrn.procedures;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.DoubleTag;
import net.minecraft.core.BlockPos;

import java.util.List;
import java.util.ArrayList;

public class ToolConnectorProcedureProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		List<Vec3> v = new ArrayList<>();
		boolean delete = false;
		if (blockstate.is(BlockTags.create(new ResourceLocation("ebr:switches")))) {
			if (((new Object() {
				public Vec3 get(ItemStack _itemStack, String _name) {
					Vec3 _vec3 = Vec3.ZERO;
					try {
						ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
						_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
					} catch (Exception _e) {
					}
					return _vec3;
				}
			}).get(itemstack, "switch")).equals((new Vec3(x, y, z))) && (itemstack.getOrCreateTag().getString("switch_name")).equals(ForgeRegistries.BLOCKS.getKey(blockstate.getBlock()).toString())) {
				if (entity instanceof Player _player && !_player.level.isClientSide())
					_player.displayClientMessage(Component.literal(
							"\u00A7c\u041A\u043E\u043D\u043D\u0435\u043A\u0442\u043E\u0440 \u0443\u0436\u0435 \u0431\u044B\u043B \u0441\u043E\u0435\u0434\u0435\u043D\u0451\u043D \u0441 \u044D\u0442\u0438\u043C \u043F\u0435\u0440\u0435\u043A\u043B\u044E\u0447\u0430\u0442\u0435\u043B\u0435\u043C! \u0422\u0435\u043F\u0435\u0440\u044C \u043A\u043E\u043D\u043D\u0435\u043A\u0442\u043E\u0440 \u043E\u0442\u0441\u043E\u0435\u0434\u0435\u043D\u0451\u043D \u043E\u0442 \u043D\u0435\u0433\u043E."),
							false);
				{
					ListTag _listTag = new ListTag();
					Vec3 _vec3 = (new Vec3(0, 0, 0));
					_listTag.add(DoubleTag.valueOf(_vec3.x()));
					_listTag.add(DoubleTag.valueOf(_vec3.y()));
					_listTag.add(DoubleTag.valueOf(_vec3.z()));
					itemstack.getOrCreateTag().put("switch", _listTag);
				}
				itemstack.getOrCreateTag().putString("switch_name", "");
			} else {
				{
					ListTag _listTag = new ListTag();
					Vec3 _vec3 = (new Vec3(x, y, z));
					_listTag.add(DoubleTag.valueOf(_vec3.x()));
					_listTag.add(DoubleTag.valueOf(_vec3.y()));
					_listTag.add(DoubleTag.valueOf(_vec3.z()));
					itemstack.getOrCreateTag().put("switch", _listTag);
				}
				itemstack.getOrCreateTag().putString("switch_name", (ForgeRegistries.BLOCKS.getKey(blockstate.getBlock()).toString()));
				if (entity instanceof Player _player && !_player.level.isClientSide())
					_player.displayClientMessage(Component.literal(
							("\u00A7a\u0423\u0441\u0442\u0430\u043D\u043E\u0432\u043B\u0435\u043D \u043F\u0435\u0440\u0435\u043A\u043B\u044E\u0447\u0430\u0442\u0435\u043B\u044C \u0432 \u043A\u043E\u043D\u043D\u0435\u043A\u0442\u043E\u0440 [\u00A72"
									+ ForgeRegistries.BLOCKS.getKey(blockstate.getBlock()).toString() + "\u00A7a] (\u00A72" + x + ", " + y + ", " + z + "\u00A7a)")),
							false);
			}
		} else {
			if (!((new Object() {
				public Vec3 get(ItemStack _itemStack, String _name) {
					Vec3 _vec3 = Vec3.ZERO;
					try {
						ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
						_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
					} catch (Exception _e) {
					}
					return _vec3;
				}
			}).get(itemstack, "switch")).equals((new Vec3(0, 0, 0)))) {
				if ((ForgeRegistries.BLOCKS.getKey((world.getBlockState(BlockPos.containing(((new Object() {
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
				}).get(itemstack, "switch")).z()))).getBlock()).toString()).equals(itemstack.getOrCreateTag().getString("switch_name"))) {
					if (blockstate.is(BlockTags.create(new ResourceLocation("ebr:connections_blocks")))) {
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
							if ((vectoriterator).equals((new Vec3((x - ((new Object() {
								public Vec3 get(ItemStack _itemStack, String _name) {
									Vec3 _vec3 = Vec3.ZERO;
									try {
										ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
										_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
									} catch (Exception _e) {
									}
									return _vec3;
								}
							}).get(itemstack, "switch")).x()), (y - ((new Object() {
								public Vec3 get(ItemStack _itemStack, String _name) {
									Vec3 _vec3 = Vec3.ZERO;
									try {
										ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
										_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
									} catch (Exception _e) {
									}
									return _vec3;
								}
							}).get(itemstack, "switch")).y()), (z - ((new Object() {
								public Vec3 get(ItemStack _itemStack, String _name) {
									Vec3 _vec3 = Vec3.ZERO;
									try {
										ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
										_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
									} catch (Exception _e) {
									}
									return _vec3;
								}
							}).get(itemstack, "switch")).z()))))) {
								delete = true;
							}
						}
						if (delete) {
							if (entity instanceof Player _player && !_player.level.isClientSide())
								_player.displayClientMessage(Component.literal(("\u00A7e\u0411\u043B\u043E\u043A [\u00A76" + ForgeRegistries.BLOCKS.getKey(blockstate.getBlock()).toString() + "\u00A7e] (\u00A76" + x + ", " + y + ", " + z
										+ "\u00A7e) \u0443\u0441\u043F\u0435\u0448\u043D\u043E \u043E\u0442\u0441\u043E\u0435\u0434\u0435\u043D\u0451\u043D \u0441 \u043F\u0435\u0440\u0435\u043A\u043B\u044E\u0447\u0430\u0442\u0435\u043B\u0435\u043C!")),
										false);
							v = (new Object() {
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
							}).get(itemstack, "switch")).z()), "blocks");
							{
								List<Vec3> _list = v;
								Vec3 _vec3 = (new Vec3((x - ((new Object() {
									public Vec3 get(ItemStack _itemStack, String _name) {
										Vec3 _vec3 = Vec3.ZERO;
										try {
											ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
											_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
										} catch (Exception _e) {
										}
										return _vec3;
									}
								}).get(itemstack, "switch")).x()), (y - ((new Object() {
									public Vec3 get(ItemStack _itemStack, String _name) {
										Vec3 _vec3 = Vec3.ZERO;
										try {
											ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
											_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
										} catch (Exception _e) {
										}
										return _vec3;
									}
								}).get(itemstack, "switch")).y()), (z - ((new Object() {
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
								while (_list.indexOf(_vec3) != -1) {
									_list.remove(_vec3);
								}
							}
							if (!world.isClientSide()) {
								BlockPos _blockPos = BlockPos.containing(((new Object() {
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
								}).get(itemstack, "switch")).z());
								BlockEntity _blockEntity = world.getBlockEntity(_blockPos);
								if (_blockEntity != null) {
									ListTag _parentListTag = new ListTag();
									for (Vec3 _vec3 : v) {
										ListTag _childListTag = new ListTag();
										_childListTag.add(DoubleTag.valueOf(_vec3.x()));
										_childListTag.add(DoubleTag.valueOf(_vec3.y()));
										_childListTag.add(DoubleTag.valueOf(_vec3.z()));
										_parentListTag.add(_childListTag);
									}
									_blockEntity.getPersistentData().put("blocks", _parentListTag);
								}
								if (world instanceof Level _level) {
									BlockState _blockState = world.getBlockState(_blockPos);
									_level.sendBlockUpdated(_blockPos, _blockState, _blockState, 3);
								}
							}
						} else {
							if (entity instanceof Player _player && !_player.level.isClientSide())
								_player.displayClientMessage(
										Component.literal(("\u00A7a\u0411\u043B\u043E\u043A [\u00A72" + ForgeRegistries.BLOCKS.getKey(blockstate.getBlock()).toString() + "\u00A7a] (\u00A72" + x + ", " + y + ", " + z
												+ "\u00A7a) \u0443\u0441\u043F\u0435\u0448\u043D\u043E \u0441\u043E\u0435\u0434\u0435\u043D\u0451\u043D \u0441 \u043F\u0435\u0440\u0435\u043A\u043B\u044E\u0447\u0430\u0442\u0435\u043B\u0435\u043C!")),
										false);
							v = (new Object() {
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
							}).get(itemstack, "switch")).z()), "blocks");
							v.add((new Vec3((x - ((new Object() {
								public Vec3 get(ItemStack _itemStack, String _name) {
									Vec3 _vec3 = Vec3.ZERO;
									try {
										ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
										_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
									} catch (Exception _e) {
									}
									return _vec3;
								}
							}).get(itemstack, "switch")).x()), (y - ((new Object() {
								public Vec3 get(ItemStack _itemStack, String _name) {
									Vec3 _vec3 = Vec3.ZERO;
									try {
										ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
										_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
									} catch (Exception _e) {
									}
									return _vec3;
								}
							}).get(itemstack, "switch")).y()), (z - ((new Object() {
								public Vec3 get(ItemStack _itemStack, String _name) {
									Vec3 _vec3 = Vec3.ZERO;
									try {
										ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
										_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
									} catch (Exception _e) {
									}
									return _vec3;
								}
							}).get(itemstack, "switch")).z()))));
							if (!world.isClientSide()) {
								BlockPos _blockPos = BlockPos.containing(((new Object() {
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
								}).get(itemstack, "switch")).z());
								BlockEntity _blockEntity = world.getBlockEntity(_blockPos);
								if (_blockEntity != null) {
									ListTag _parentListTag = new ListTag();
									for (Vec3 _vec3 : v) {
										ListTag _childListTag = new ListTag();
										_childListTag.add(DoubleTag.valueOf(_vec3.x()));
										_childListTag.add(DoubleTag.valueOf(_vec3.y()));
										_childListTag.add(DoubleTag.valueOf(_vec3.z()));
										_parentListTag.add(_childListTag);
									}
									_blockEntity.getPersistentData().put("blocks", _parentListTag);
								}
								if (world instanceof Level _level) {
									BlockState _blockState = world.getBlockState(_blockPos);
									_level.sendBlockUpdated(_blockPos, _blockState, _blockState, 3);
								}
							}
						}
					} else {
						if (entity instanceof Player _player && !_player.level.isClientSide())
							_player.displayClientMessage(
									Component.literal(("\u00A7c\u0414\u0430\u043D\u043D\u044B\u0439 \u0431\u043B\u043E\u043A [\u00A74" + ForgeRegistries.BLOCKS.getKey(blockstate.getBlock()).toString()
											+ "\u00A7c] \u043D\u0435\u043B\u044C\u0437\u044F \u0441\u043E\u0435\u0434\u0435\u043D\u0438\u0442\u044C \u0441 \u043F\u0435\u0440\u0435\u043A\u043B\u044E\u0447\u0430\u0442\u0435\u043B\u0435\u043C!")),
									false);
					}
				} else {
					if (entity instanceof Player _player && !_player.level.isClientSide())
						_player.displayClientMessage(
								Component.literal(("\u00A7c\u041F\u0435\u0440\u0435\u043A\u043B\u044E\u0447\u0430\u0442\u0435\u043B\u044C [\u00A74" + itemstack.getOrCreateTag().getString("switch_name") + "\u00A7c] (\u00A74" + ((new Object() {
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
								}).get(itemstack, "switch")).z()
										+ "\u00A7c) \u0431\u044B\u043B \u043D\u0435\u043D\u0430\u0439\u0434\u0435\u043D, \u0432\u043E\u0437\u043C\u043E\u0436\u043D\u043E \u0443\u043D\u0438\u0447\u0442\u043E\u0436\u0435\u043D!")),
								false);
					{
						ListTag _listTag = new ListTag();
						Vec3 _vec3 = (new Vec3(0, 0, 0));
						_listTag.add(DoubleTag.valueOf(_vec3.x()));
						_listTag.add(DoubleTag.valueOf(_vec3.y()));
						_listTag.add(DoubleTag.valueOf(_vec3.z()));
						itemstack.getOrCreateTag().put("switch", _listTag);
					}
					itemstack.getOrCreateTag().putString("switch_name", "");
				}
			} else {
				if (entity instanceof Player _player && !_player.level.isClientSide())
					_player.displayClientMessage(Component.literal("\u00A7c\u0412\u044B\u0431\u0435\u0440\u0438\u0442\u0435 \u0441\u043D\u0430\u0447\u0430\u043B\u0430 \u043F\u0435\u0440\u0435\u043A\u043B\u044E\u0447\u0430\u0442\u0435\u043B\u044C!"),
							false);
			}
		}
	}
}

package woowz.ebrn.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.item.ItemStack;
import net.minecraft.nbt.ListTag;

public class ConnectorHasSwitchProcedure {
	public static double execute(ItemStack itemstack) {
		return (((new Object() {
			public Vec3 get(ItemStack _itemStack, String _name) {
				Vec3 _vec3 = Vec3.ZERO;
				try {
					ListTag _listTag = _itemStack.getOrCreateTag().getList(_name, 6);
					_vec3 = new Vec3(_listTag.getDouble(0), _listTag.getDouble(1), _listTag.getDouble(2));
				} catch (Exception _e) {
				}
				return _vec3;
			}
		}).get(itemstack, "switch")).equals((new Vec3(0, 0, 0)))) ? 0 : 1;
	}
}

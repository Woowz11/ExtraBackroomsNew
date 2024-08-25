package woowz.ebrn.procedures;

import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.BlockPos;

public class PlayerFallToWaterProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double vel = 0;
		boolean blockbottom = false;
		vel = -1;
		if (entity.isVisuallySwimming()) {
			vel = -0.65;
		}
		if (((world.getFluidState(BlockPos.containing(x, y, z)).createLegacyBlock()).getBlock() instanceof LiquidBlock || (world.getFluidState(BlockPos.containing(x, y - 1, z)).createLegacyBlock()).getBlock() instanceof LiquidBlock
				|| (world.getFluidState(BlockPos.containing(x, y - 2, z)).createLegacyBlock()).getBlock() instanceof LiquidBlock || (world.getFluidState(BlockPos.containing(x, y - 3, z)).createLegacyBlock()).getBlock() instanceof LiquidBlock)
				&& vel > (entity.getDeltaMovement()).y()) {
			if ((world.getBlockState(BlockPos.containing(x, y, z))).isCollisionShapeFullBlock(world, BlockPos.containing(0, 0, 0))
					|| (world.getBlockState(BlockPos.containing(x, y - 1, z))).isCollisionShapeFullBlock(world, BlockPos.containing(0, 0, 0))) {
				blockbottom = true;
			}
			entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.FALL)), (float) Math.max(1, Math.round(Math.abs((entity.getDeltaMovement()).y() - vel) * (blockbottom ? 24 : 12))));
		}
	}
}

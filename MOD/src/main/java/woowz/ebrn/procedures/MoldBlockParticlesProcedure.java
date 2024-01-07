package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModParticleTypes;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.core.particles.SimpleParticleType;

public class MoldBlockParticlesProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (Math.random() > 0.85) {
			world.addParticle((SimpleParticleType) (EbrModParticleTypes.MOLD.get()), (x + Mth.nextDouble(RandomSource.create(), 0, 1)), (y + Mth.nextDouble(RandomSource.create(), 0, 1)), (z + Mth.nextDouble(RandomSource.create(), 0, 1)),
					(Mth.nextDouble(RandomSource.create(), -0.01, 0.01)), (Mth.nextDouble(RandomSource.create(), -0.01, 0.01)), (Mth.nextDouble(RandomSource.create(), -0.01, 0.01)));
		}
	}
}

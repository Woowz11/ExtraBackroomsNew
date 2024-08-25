package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModParticleTypes;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.core.particles.SimpleParticleType;

public class PlayVentilationDustVacuumProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		for (int index0 = 0; index0 < 3; index0++) {
			world.addParticle((SimpleParticleType) (EbrModParticleTypes.DUST.get()), (x + Math.random()), ((y - 2) - Math.random()), (z + Math.random()), 0, (Mth.nextDouble(RandomSource.create(), 5, 15) / 200), 0);
		}
	}
}

package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModEntities;
import woowz.ebrn.entity.SpiderEntity;
import woowz.ebrn.entity.RatEntity;
import woowz.ebrn.entity.PhenomenEntity;
import woowz.ebrn.entity.HowlerEntity;
import woowz.ebrn.entity.FlyEntity;
import woowz.ebrn.entity.CockroachEntity;
import woowz.ebrn.entity.CentipedeEntity;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;

public class SpawnEntityProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		double rand = 0;
		double x_pos = 0;
		double yaw = 0;
		double pitch = 0;
		double z_pos = 0;
		x_pos = x + Mth.nextDouble(RandomSource.create(), 0, 1);
		z_pos = z + Mth.nextDouble(RandomSource.create(), 0, 1);
		if (Math.random() > 0.1) {
			rand = Mth.nextInt(RandomSource.create(), 1, 5);
			if (rand == 1) {
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = new CockroachEntity(EbrModEntities.COCKROACH.get(), _level);
					entityToSpawn.moveTo(x_pos, y, z_pos, (float) yaw, (float) pitch);
					entityToSpawn.setYBodyRot((float) yaw);
					entityToSpawn.setYHeadRot((float) yaw);
					if (entityToSpawn instanceof Mob _mobToSpawn)
						_mobToSpawn.finalizeSpawn(_level, _level.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
					_level.addFreshEntity(entityToSpawn);
				}
			} else if (rand == 2) {
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = new SpiderEntity(EbrModEntities.SPIDER.get(), _level);
					entityToSpawn.moveTo(x_pos, y, z_pos, (float) yaw, (float) pitch);
					entityToSpawn.setYBodyRot((float) yaw);
					entityToSpawn.setYHeadRot((float) yaw);
					if (entityToSpawn instanceof Mob _mobToSpawn)
						_mobToSpawn.finalizeSpawn(_level, _level.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
					_level.addFreshEntity(entityToSpawn);
				}
			} else if (rand == 3) {
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = new CentipedeEntity(EbrModEntities.CENTIPEDE.get(), _level);
					entityToSpawn.moveTo(x_pos, y, z_pos, (float) yaw, (float) pitch);
					entityToSpawn.setYBodyRot((float) yaw);
					entityToSpawn.setYHeadRot((float) yaw);
					if (entityToSpawn instanceof Mob _mobToSpawn)
						_mobToSpawn.finalizeSpawn(_level, _level.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
					_level.addFreshEntity(entityToSpawn);
				}
			} else if (rand == 4) {
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = new FlyEntity(EbrModEntities.FLY.get(), _level);
					entityToSpawn.moveTo(x_pos, y, z_pos, (float) yaw, (float) pitch);
					entityToSpawn.setYBodyRot((float) yaw);
					entityToSpawn.setYHeadRot((float) yaw);
					if (entityToSpawn instanceof Mob _mobToSpawn)
						_mobToSpawn.finalizeSpawn(_level, _level.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
					_level.addFreshEntity(entityToSpawn);
				}
			} else if (rand == 5) {
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = new RatEntity(EbrModEntities.RAT.get(), _level);
					entityToSpawn.moveTo(x_pos, y, z_pos, (float) yaw, (float) pitch);
					entityToSpawn.setYBodyRot((float) yaw);
					entityToSpawn.setYHeadRot((float) yaw);
					if (entityToSpawn instanceof Mob _mobToSpawn)
						_mobToSpawn.finalizeSpawn(_level, _level.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
					_level.addFreshEntity(entityToSpawn);
				}
			}
		} else {
			if (RandomProcedure.execute() > 0.3) {
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = new HowlerEntity(EbrModEntities.HOWLER.get(), _level);
					entityToSpawn.moveTo(x_pos, y, z_pos, (float) yaw, (float) pitch);
					entityToSpawn.setYBodyRot((float) yaw);
					entityToSpawn.setYHeadRot((float) yaw);
					if (entityToSpawn instanceof Mob _mobToSpawn)
						_mobToSpawn.finalizeSpawn(_level, _level.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
					_level.addFreshEntity(entityToSpawn);
				}
			} else {
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = new PhenomenEntity(EbrModEntities.PHENOMEN.get(), _level);
					entityToSpawn.moveTo(x_pos, y, z_pos, (float) yaw, (float) pitch);
					entityToSpawn.setYBodyRot((float) yaw);
					entityToSpawn.setYHeadRot((float) yaw);
					if (entityToSpawn instanceof Mob _mobToSpawn)
						_mobToSpawn.finalizeSpawn(_level, _level.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
					_level.addFreshEntity(entityToSpawn);
				}
			}
		}
	}
}

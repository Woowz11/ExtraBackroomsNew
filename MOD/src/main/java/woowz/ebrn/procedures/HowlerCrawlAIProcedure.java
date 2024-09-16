package woowz.ebrn.procedures;

import woowz.ebrn.init.EbrModEntities;
import woowz.ebrn.entity.HowlerEntity;
import woowz.ebrn.entity.HowlerCrawlEntity;
import woowz.ebrn.EbrMod;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

public class HowlerCrawlAIProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		Entity crawl_howler = null;
		TargetNearPlayerProcedure.execute(world, x, y, z, entity);
		if (!world.getBlockState(BlockPos.containing(x, y + 2.5, z)).canOcclude() && Math.random() > 0.99 && !(((HowlerCrawlEntity) entity).animationprocedure).equals("animation.howler.crawl_up")) {
			if (entity instanceof HowlerCrawlEntity) {
				((HowlerCrawlEntity) entity).setAnimation("animation.howler.crawl_up");
			}
			if (entity instanceof LivingEntity _entity && !_entity.level.isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 1000, 128, false, false));
			EbrMod.queueServerWork(59, () -> {
				entity.getPersistentData().putBoolean("up", true);
			});
		}
		if (entity.getPersistentData().getBoolean("up")) {
			if (world instanceof ServerLevel _level) {
				crawl_howler = new HowlerEntity(EbrModEntities.HOWLER.get(), _level);
				crawl_howler.moveTo(x, y, z, 0, 0);
				if (crawl_howler instanceof Mob _mobToSpawn) {
					_mobToSpawn.finalizeSpawn(_level, _level.getCurrentDifficultyAt(crawl_howler.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
					_level.addFreshEntity(crawl_howler);
				}
				if (crawl_howler instanceof LivingEntity _entity)
					_entity.setHealth(entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1);
				{
					Entity _ent = crawl_howler;
					_ent.setYRot(entity.getYRot());
					_ent.setXRot(entity.getXRot());
					_ent.setYBodyRot(_ent.getYRot());
					_ent.setYHeadRot(_ent.getYRot());
					_ent.yRotO = _ent.getYRot();
					_ent.xRotO = _ent.getXRot();
					if (_ent instanceof LivingEntity _entity) {
						_entity.yBodyRotO = _entity.getYRot();
						_entity.yHeadRotO = _entity.getYRot();
					}
				}
				if (crawl_howler instanceof Mob _entity && (entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null) instanceof LivingEntity _ent)
					_entity.setTarget(_ent);
				if (!entity.level.isClientSide())
					entity.discard();
			}
		}
	}
}

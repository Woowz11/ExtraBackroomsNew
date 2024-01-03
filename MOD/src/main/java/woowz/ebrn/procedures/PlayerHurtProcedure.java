package woowz.ebrn.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class PlayerHurtProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingHurtEvent event) {
		if (event != null && event.getEntity() != null) {
			execute(event, event.getEntity().level, event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getSource(), event.getEntity());
		}
	}

	public static void execute(LevelAccessor world, double x, double y, double z, DamageSource damagesource, Entity entity) {
		execute(null, world, x, y, z, damagesource, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, DamageSource damagesource, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof Player) {
			if (damagesource.is(DamageTypes.FALLING_ANVIL) || damagesource.is(DamageTypes.ARROW) || damagesource.is(DamageTypes.CACTUS) || damagesource.is(DamageTypes.EXPLOSION) || damagesource.is(DamageTypes.FALL)
					|| damagesource.is(DamageTypes.GENERIC) || damagesource.is(DamageTypes.PLAYER_ATTACK) || damagesource.is(DamageTypes.PLAYER_EXPLOSION) || damagesource.is(DamageTypes.MOB_ATTACK) || damagesource.is(DamageTypes.MOB_ATTACK_NO_AGGRO)
					|| damagesource.is(DamageTypes.MOB_PROJECTILE)) {
				PlayerPhysicalHurtProcedure.execute(world, x, y, z, entity);
			}
		}
	}
}

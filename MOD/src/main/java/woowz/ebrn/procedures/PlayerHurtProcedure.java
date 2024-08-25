package woowz.ebrn.procedures;

import woowz.ebrn.network.EbrModVariables;
import woowz.ebrn.init.EbrModMobEffects;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class PlayerHurtProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingHurtEvent event) {
		if (event != null && event.getEntity() != null) {
			execute(event, event.getEntity().level, event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getSource(), event.getEntity(), event.getAmount());
		}
	}

	public static void execute(LevelAccessor world, double x, double y, double z, DamageSource damagesource, Entity entity, double amount) {
		execute(null, world, x, y, z, damagesource, entity, amount);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, DamageSource damagesource, Entity entity, double amount) {
		if (entity == null)
			return;
		if (entity instanceof Player) {
			if ((entity.getCapability(EbrModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new EbrModVariables.PlayerVariables())).survival) {
				if (damagesource.is(DamageTypes.FALLING_ANVIL) || damagesource.is(DamageTypes.ARROW) || damagesource.is(DamageTypes.CACTUS) || damagesource.is(DamageTypes.EXPLOSION) || damagesource.is(DamageTypes.FALL)
						|| damagesource.is(DamageTypes.GENERIC) || damagesource.is(DamageTypes.PLAYER_ATTACK) || damagesource.is(DamageTypes.PLAYER_EXPLOSION) || damagesource.is(DamageTypes.MOB_ATTACK)
						|| damagesource.is(DamageTypes.MOB_ATTACK_NO_AGGRO) || damagesource.is(DamageTypes.MOB_PROJECTILE) || damagesource.is(ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("ebr:damage_sharpness")))
						|| damagesource.is(ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("ebr:damage_glass")))) {
					PlayerPhysicalHurtProcedure.execute(world, x, y, z, entity, amount);
				}
				if (damagesource.is(DamageTypes.FALL) && Math.random() > ((entity instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1) - amount) / (entity instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1)) {
					if (entity instanceof LivingEntity _entity && !_entity.level.isClientSide())
						_entity.addEffect(new MobEffectInstance(EbrModMobEffects.BROKEN_LEG.get(), Mth.nextInt(RandomSource.create(), 18000, 72000), 0, false, false));
				}
			}
		}
	}
}

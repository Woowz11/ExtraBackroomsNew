
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.ebrn.init;

import woowz.ebrn.entity.SpiderEntity;
import woowz.ebrn.entity.RatEntity;
import woowz.ebrn.entity.ProjectileRockEntity;
import woowz.ebrn.entity.PhenomenEntity;
import woowz.ebrn.entity.HowlerEntity;
import woowz.ebrn.entity.HowlerCrawlEntity;
import woowz.ebrn.entity.FlyEntity;
import woowz.ebrn.entity.CockroachEntity;
import woowz.ebrn.entity.CentipedeEntity;
import woowz.ebrn.EbrMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class EbrModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, EbrMod.MODID);
	public static final RegistryObject<EntityType<CockroachEntity>> COCKROACH = register("cockroach",
			EntityType.Builder.<CockroachEntity>of(CockroachEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CockroachEntity::new)

					.sized(0.2f, 0.2f));
	public static final RegistryObject<EntityType<SpiderEntity>> SPIDER = register("spider",
			EntityType.Builder.<SpiderEntity>of(SpiderEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(SpiderEntity::new)

					.sized(0.2f, 0.2f));
	public static final RegistryObject<EntityType<CentipedeEntity>> CENTIPEDE = register("centipede",
			EntityType.Builder.<CentipedeEntity>of(CentipedeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CentipedeEntity::new)

					.sized(0.2f, 0.2f));
	public static final RegistryObject<EntityType<FlyEntity>> FLY = register("fly",
			EntityType.Builder.<FlyEntity>of(FlyEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(FlyEntity::new)

					.sized(0.2f, 0.2f));
	public static final RegistryObject<EntityType<RatEntity>> RAT = register("rat",
			EntityType.Builder.<RatEntity>of(RatEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(RatEntity::new)

					.sized(0.3f, 0.3f));
	public static final RegistryObject<EntityType<PhenomenEntity>> PHENOMEN = register("phenomen",
			EntityType.Builder.<PhenomenEntity>of(PhenomenEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(128).setUpdateInterval(3).setCustomClientFactory(PhenomenEntity::new).fireImmune().sized(0.6f, 3.5f));
	public static final RegistryObject<EntityType<ProjectileRockEntity>> PROJECTILE_ROCK = register("projectile_projectile_rock",
			EntityType.Builder.<ProjectileRockEntity>of(ProjectileRockEntity::new, MobCategory.MISC).setCustomClientFactory(ProjectileRockEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<HowlerEntity>> HOWLER = register("howler",
			EntityType.Builder.<HowlerEntity>of(HowlerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(HowlerEntity::new).fireImmune().sized(0.8f, 1.9f));
	public static final RegistryObject<EntityType<HowlerCrawlEntity>> HOWLER_CRAWL = register("howler_crawl", EntityType.Builder.<HowlerCrawlEntity>of(HowlerCrawlEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
			.setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(HowlerCrawlEntity::new).fireImmune().sized(0.8f, 1.9f));

	private static <T extends Entity> RegistryObject<EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(registryname));
	}

	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			CockroachEntity.init();
			SpiderEntity.init();
			CentipedeEntity.init();
			FlyEntity.init();
			RatEntity.init();
			PhenomenEntity.init();
			HowlerEntity.init();
			HowlerCrawlEntity.init();
		});
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(COCKROACH.get(), CockroachEntity.createAttributes().build());
		event.put(SPIDER.get(), SpiderEntity.createAttributes().build());
		event.put(CENTIPEDE.get(), CentipedeEntity.createAttributes().build());
		event.put(FLY.get(), FlyEntity.createAttributes().build());
		event.put(RAT.get(), RatEntity.createAttributes().build());
		event.put(PHENOMEN.get(), PhenomenEntity.createAttributes().build());
		event.put(HOWLER.get(), HowlerEntity.createAttributes().build());
		event.put(HOWLER_CRAWL.get(), HowlerCrawlEntity.createAttributes().build());
	}
}

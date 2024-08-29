
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.ebrn.init;

import woowz.ebrn.EbrMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;

public class EbrModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, EbrMod.MODID);
	public static final RegistryObject<SoundEvent> EMPTY = REGISTRY.register("empty", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "empty")));
	public static final RegistryObject<SoundEvent> HOWLER_HURT = REGISTRY.register("howler.hurt", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "howler.hurt")));
	public static final RegistryObject<SoundEvent> HOWLER_LIVING = REGISTRY.register("howler.living", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "howler.living")));
	public static final RegistryObject<SoundEvent> DOORS_CLOSE = REGISTRY.register("doors.close", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "doors.close")));
	public static final RegistryObject<SoundEvent> DOORS_OPEN_WOOD = REGISTRY.register("doors.open.wood", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "doors.open.wood")));
	public static final RegistryObject<SoundEvent> DOORS_OPEN_METAL = REGISTRY.register("doors.open.metal", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "doors.open.metal")));
	public static final RegistryObject<SoundEvent> DOORS_TRAPDOOR = REGISTRY.register("doors.trapdoor", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "doors.trapdoor")));
	public static final RegistryObject<SoundEvent> ITEMS_CANS_OPEN = REGISTRY.register("items.cans.open", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "items.cans.open")));
	public static final RegistryObject<SoundEvent> ENTITIES_FLY = REGISTRY.register("entities.fly", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "entities.fly")));
	public static final RegistryObject<SoundEvent> BLOCK_CEILING_LAMP_GLITCHING = REGISTRY.register("block.ceiling_lamp_glitching", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "block.ceiling_lamp_glitching")));
	public static final RegistryObject<SoundEvent> BLOCK_NOISE = REGISTRY.register("block.noise", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "block.noise")));
	public static final RegistryObject<SoundEvent> BLOCK_METAL_STAIRS_BROKE = REGISTRY.register("block.metal_stairs_broke", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "block.metal_stairs_broke")));
	public static final RegistryObject<SoundEvent> BLOCK_SWITCH = REGISTRY.register("block.switch", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "block.switch")));
	public static final RegistryObject<SoundEvent> EBR_LEVELS_MUSIC_LEVEL0 = REGISTRY.register("ebr.levels.music.level0", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "ebr.levels.music.level0")));
	public static final RegistryObject<SoundEvent> EBR_HIT = REGISTRY.register("ebr.hit", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "ebr.hit")));
	public static final RegistryObject<SoundEvent> ENTITIES_PHENOMEN_LIVING = REGISTRY.register("entities.phenomen.living", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "entities.phenomen.living")));
	public static final RegistryObject<SoundEvent> LEVELS_AMBIENTS_LEVEL0 = REGISTRY.register("levels.ambients.level0", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "levels.ambients.level0")));
	public static final RegistryObject<SoundEvent> PLAYER_HURT_SMALL = REGISTRY.register("player.hurt.small", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "player.hurt.small")));
	public static final RegistryObject<SoundEvent> PLAYER_HURT_LARGE = REGISTRY.register("player.hurt.large", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("ebr", "player.hurt.large")));
}

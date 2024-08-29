package woowz.ebrn.network;

import woowz.ebrn.EbrMod;

import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.Capability;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.DoubleTag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.Direction;
import net.minecraft.client.Minecraft;

import java.util.function.Supplier;
import java.util.List;
import java.util.ArrayList;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class EbrModVariables {
	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		EbrMod.addNetworkMessage(SavedDataSyncMessage.class, SavedDataSyncMessage::buffer, SavedDataSyncMessage::new, SavedDataSyncMessage::handler);
		EbrMod.addNetworkMessage(PlayerVariablesSyncMessage.class, PlayerVariablesSyncMessage::buffer, PlayerVariablesSyncMessage::new, PlayerVariablesSyncMessage::handler);
	}

	@SubscribeEvent
	public static void init(RegisterCapabilitiesEvent event) {
		event.register(PlayerVariables.class);
	}

	@Mod.EventBusSubscriber
	public static class EventBusVariableHandlers {
		@SubscribeEvent
		public static void onPlayerLoggedInSyncPlayerVariables(PlayerEvent.PlayerLoggedInEvent event) {
			if (!event.getEntity().level.isClientSide())
				((PlayerVariables) event.getEntity().getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables())).syncPlayerVariables(event.getEntity());
		}

		@SubscribeEvent
		public static void onPlayerRespawnedSyncPlayerVariables(PlayerEvent.PlayerRespawnEvent event) {
			if (!event.getEntity().level.isClientSide())
				((PlayerVariables) event.getEntity().getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables())).syncPlayerVariables(event.getEntity());
		}

		@SubscribeEvent
		public static void onPlayerChangedDimensionSyncPlayerVariables(PlayerEvent.PlayerChangedDimensionEvent event) {
			if (!event.getEntity().level.isClientSide())
				((PlayerVariables) event.getEntity().getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables())).syncPlayerVariables(event.getEntity());
		}

		@SubscribeEvent
		public static void clonePlayer(PlayerEvent.Clone event) {
			event.getOriginal().revive();
			PlayerVariables original = ((PlayerVariables) event.getOriginal().getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()));
			PlayerVariables clone = ((PlayerVariables) event.getEntity().getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()));
			clone.debug_overlay_id = original.debug_overlay_id;
			clone.survival = original.survival;
			clone.PlayerNickname = original.PlayerNickname;
			clone.FirstLogged = original.FirstLogged;
			clone.PlayerDied = original.PlayerDied;
			clone.seat_entity = original.seat_entity;
			if (!event.isWasDeath()) {
				clone.food = original.food;
				clone.water = original.water;
				clone.mental = original.mental;
				clone.vitamine_c = original.vitamine_c;
				clone.intoxication = original.intoxication;
				clone.temperature = original.temperature;
				clone.Drinked_Liquid_Pain = original.Drinked_Liquid_Pain;
				clone.LookedPosition = original.LookedPosition;
				clone.sick_nutallergy = original.sick_nutallergy;
				clone.sick_fat = original.sick_fat;
				clone.sick_diabetes = original.sick_diabetes;
				clone.sick_myopic = original.sick_myopic;
				clone.Liquid_Pain_Timer = original.Liquid_Pain_Timer;
				clone.Eat_Nuts = original.Eat_Nuts;
				clone.sick_heightfear = original.sick_heightfear;
				clone.sick_nicotine = original.sick_nicotine;
				clone.ShiftPressed = original.ShiftPressed;
				clone.bandage1 = original.bandage1;
				clone.bandage2 = original.bandage2;
				clone.bandage3 = original.bandage3;
				clone.bandage4 = original.bandage4;
				clone.DarkTimer = original.DarkTimer;
				clone.PillsEaten = original.PillsEaten;
				clone.pose_lay = original.pose_lay;
				clone.pose_sit = original.pose_sit;
				clone.broken_leg = original.broken_leg;
				clone.pain_level = original.pain_level;
			}
		}

		@SubscribeEvent
		public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
			if (!event.getEntity().level.isClientSide()) {
				SavedData mapdata = MapVariables.get(event.getEntity().level);
				SavedData worlddata = WorldVariables.get(event.getEntity().level);
				if (mapdata != null)
					EbrMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.getEntity()), new SavedDataSyncMessage(0, mapdata));
				if (worlddata != null)
					EbrMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.getEntity()), new SavedDataSyncMessage(1, worlddata));
			}
		}

		@SubscribeEvent
		public static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
			if (!event.getEntity().level.isClientSide()) {
				SavedData worlddata = WorldVariables.get(event.getEntity().level);
				if (worlddata != null)
					EbrMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.getEntity()), new SavedDataSyncMessage(1, worlddata));
			}
		}
	}

	public static class WorldVariables extends SavedData {
		public static final String DATA_NAME = "ebr_worldvars";

		public static WorldVariables load(CompoundTag tag) {
			WorldVariables data = new WorldVariables();
			data.read(tag);
			return data;
		}

		public void read(CompoundTag nbt) {
		}

		@Override
		public CompoundTag save(CompoundTag nbt) {
			return nbt;
		}

		public void syncData(LevelAccessor world) {
			this.setDirty();
			if (world instanceof Level level && !level.isClientSide())
				EbrMod.PACKET_HANDLER.send(PacketDistributor.DIMENSION.with(level::dimension), new SavedDataSyncMessage(1, this));
		}

		static WorldVariables clientSide = new WorldVariables();

		public static WorldVariables get(LevelAccessor world) {
			if (world instanceof ServerLevel level) {
				return level.getDataStorage().computeIfAbsent(e -> WorldVariables.load(e), WorldVariables::new, DATA_NAME);
			} else {
				return clientSide;
			}
		}
	}

	public static class MapVariables extends SavedData {
		public static final String DATA_NAME = "ebr_mapvars";
		public boolean Installed = false;
		public boolean public_ebr = false;
		public boolean ShowOvelayWarnings = false;
		public List<Vec3> SpawnPointsDarkness = new ArrayList<>();
		public double GPS_Random = 0;
		public double HurtSoundTimer = 1.0;
		public boolean GAMERULE_ACCESSITEMS = false;

		public static MapVariables load(CompoundTag tag) {
			MapVariables data = new MapVariables();
			data.read(tag);
			return data;
		}

		public void read(CompoundTag nbt) {
			Installed = nbt.getBoolean("Installed");
			public_ebr = nbt.getBoolean("public_ebr");
			ShowOvelayWarnings = nbt.getBoolean("ShowOvelayWarnings");
			{
				ListTag SpawnPointsDarknessParentListTag = nbt.getList("SpawnPointsDarkness", 9);
				List<Vec3> list = new ArrayList<>();
				for (int i = 0; i < SpawnPointsDarknessParentListTag.size(); ++i) {
					ListTag SpawnPointsDarknessChildListTag = SpawnPointsDarknessParentListTag.getList(i);
					list.add(new Vec3(SpawnPointsDarknessChildListTag.getDouble(0), SpawnPointsDarknessChildListTag.getDouble(1), SpawnPointsDarknessChildListTag.getDouble(2)));
				}
				SpawnPointsDarkness = list;
			}
			GPS_Random = nbt.getDouble("GPS_Random");
			HurtSoundTimer = nbt.getDouble("HurtSoundTimer");
			GAMERULE_ACCESSITEMS = nbt.getBoolean("GAMERULE_ACCESSITEMS");
		}

		@Override
		public CompoundTag save(CompoundTag nbt) {
			nbt.putBoolean("Installed", Installed);
			nbt.putBoolean("public_ebr", public_ebr);
			nbt.putBoolean("ShowOvelayWarnings", ShowOvelayWarnings);
			{
				ListTag SpawnPointsDarknessParentListTag = new ListTag();
				for (Vec3 vec3 : SpawnPointsDarkness) {
					ListTag SpawnPointsDarknessChildListTag = new ListTag();
					SpawnPointsDarknessChildListTag.add(DoubleTag.valueOf(vec3.x()));
					SpawnPointsDarknessChildListTag.add(DoubleTag.valueOf(vec3.y()));
					SpawnPointsDarknessChildListTag.add(DoubleTag.valueOf(vec3.z()));
					SpawnPointsDarknessParentListTag.add(SpawnPointsDarknessChildListTag);
				}
				nbt.put("SpawnPointsDarkness", SpawnPointsDarknessParentListTag);
			}
			nbt.putDouble("GPS_Random", GPS_Random);
			nbt.putDouble("HurtSoundTimer", HurtSoundTimer);
			nbt.putBoolean("GAMERULE_ACCESSITEMS", GAMERULE_ACCESSITEMS);
			return nbt;
		}

		public void syncData(LevelAccessor world) {
			this.setDirty();
			if (world instanceof Level && !world.isClientSide())
				EbrMod.PACKET_HANDLER.send(PacketDistributor.ALL.noArg(), new SavedDataSyncMessage(0, this));
		}

		static MapVariables clientSide = new MapVariables();

		public static MapVariables get(LevelAccessor world) {
			if (world instanceof ServerLevelAccessor serverLevelAcc) {
				return serverLevelAcc.getLevel().getServer().getLevel(Level.OVERWORLD).getDataStorage().computeIfAbsent(e -> MapVariables.load(e), MapVariables::new, DATA_NAME);
			} else {
				return clientSide;
			}
		}
	}

	public static class SavedDataSyncMessage {
		private final int type;
		private SavedData data;

		public SavedDataSyncMessage(FriendlyByteBuf buffer) {
			this.type = buffer.readInt();
			CompoundTag nbt = buffer.readNbt();
			if (nbt != null) {
				this.data = this.type == 0 ? new MapVariables() : new WorldVariables();
				if (this.data instanceof MapVariables mapVariables)
					mapVariables.read(nbt);
				else if (this.data instanceof WorldVariables worldVariables)
					worldVariables.read(nbt);
			}
		}

		public SavedDataSyncMessage(int type, SavedData data) {
			this.type = type;
			this.data = data;
		}

		public static void buffer(SavedDataSyncMessage message, FriendlyByteBuf buffer) {
			buffer.writeInt(message.type);
			if (message.data != null)
				buffer.writeNbt(message.data.save(new CompoundTag()));
		}

		public static void handler(SavedDataSyncMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
			NetworkEvent.Context context = contextSupplier.get();
			context.enqueueWork(() -> {
				if (!context.getDirection().getReceptionSide().isServer() && message.data != null) {
					if (message.type == 0)
						MapVariables.clientSide = (MapVariables) message.data;
					else
						WorldVariables.clientSide = (WorldVariables) message.data;
				}
			});
			context.setPacketHandled(true);
		}
	}

	public static final Capability<PlayerVariables> PLAYER_VARIABLES_CAPABILITY = CapabilityManager.get(new CapabilityToken<PlayerVariables>() {
	});

	@Mod.EventBusSubscriber
	private static class PlayerVariablesProvider implements ICapabilitySerializable<Tag> {
		@SubscribeEvent
		public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
			if (event.getObject() instanceof Player && !(event.getObject() instanceof FakePlayer))
				event.addCapability(new ResourceLocation("ebr", "player_variables"), new PlayerVariablesProvider());
		}

		private final PlayerVariables playerVariables = new PlayerVariables();
		private final LazyOptional<PlayerVariables> instance = LazyOptional.of(() -> playerVariables);

		@Override
		public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
			return cap == PLAYER_VARIABLES_CAPABILITY ? instance.cast() : LazyOptional.empty();
		}

		@Override
		public Tag serializeNBT() {
			return playerVariables.writeNBT();
		}

		@Override
		public void deserializeNBT(Tag nbt) {
			playerVariables.readNBT(nbt);
		}
	}

	public static class PlayerVariables {
		public double debug_overlay_id = -1.0;
		public double food = 100.0;
		public double water = 100.0;
		public double mental = 100.0;
		public double vitamine_c = 100.0;
		public double intoxication = 0;
		public boolean survival = false;
		public double temperature = 20.0;
		public boolean Drinked_Liquid_Pain = false;
		public Vec3 LookedPosition = Vec3.ZERO;
		public boolean sick_nutallergy = false;
		public boolean sick_fat = false;
		public boolean sick_diabetes = false;
		public boolean sick_myopic = false;
		public double Liquid_Pain_Timer = 0;
		public boolean Eat_Nuts = false;
		public boolean sick_heightfear = false;
		public boolean sick_nicotine = false;
		public boolean ShiftPressed = false;
		public String PlayerNickname = "\"\"";
		public boolean FirstLogged = true;
		public boolean bandage1 = false;
		public boolean bandage2 = false;
		public boolean bandage3 = false;
		public boolean bandage4 = false;
		public double DarkTimer = 0;
		public boolean PlayerDied = false;
		public double PillsEaten = 0;
		public boolean pose_lay = false;
		public boolean pose_sit = false;
		public boolean broken_leg = false;
		public double pain_level = 0;
		public String seat_entity = "\"\"";

		public void syncPlayerVariables(Entity entity) {
			if (entity instanceof ServerPlayer serverPlayer)
				EbrMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> serverPlayer), new PlayerVariablesSyncMessage(this));
		}

		public Tag writeNBT() {
			CompoundTag nbt = new CompoundTag();
			nbt.putDouble("debug_overlay_id", debug_overlay_id);
			nbt.putDouble("food", food);
			nbt.putDouble("water", water);
			nbt.putDouble("mental", mental);
			nbt.putDouble("vitamine_c", vitamine_c);
			nbt.putDouble("intoxication", intoxication);
			nbt.putBoolean("survival", survival);
			nbt.putDouble("temperature", temperature);
			nbt.putBoolean("Drinked_Liquid_Pain", Drinked_Liquid_Pain);
			{
				ListTag LookedPositionListTag = new ListTag();
				LookedPositionListTag.add(DoubleTag.valueOf(LookedPosition.x()));
				LookedPositionListTag.add(DoubleTag.valueOf(LookedPosition.y()));
				LookedPositionListTag.add(DoubleTag.valueOf(LookedPosition.z()));
				nbt.put("LookedPosition", LookedPositionListTag);
			}
			nbt.putBoolean("sick_nutallergy", sick_nutallergy);
			nbt.putBoolean("sick_fat", sick_fat);
			nbt.putBoolean("sick_diabetes", sick_diabetes);
			nbt.putBoolean("sick_myopic", sick_myopic);
			nbt.putDouble("Liquid_Pain_Timer", Liquid_Pain_Timer);
			nbt.putBoolean("Eat_Nuts", Eat_Nuts);
			nbt.putBoolean("sick_heightfear", sick_heightfear);
			nbt.putBoolean("sick_nicotine", sick_nicotine);
			nbt.putBoolean("ShiftPressed", ShiftPressed);
			nbt.putString("PlayerNickname", PlayerNickname);
			nbt.putBoolean("FirstLogged", FirstLogged);
			nbt.putBoolean("bandage1", bandage1);
			nbt.putBoolean("bandage2", bandage2);
			nbt.putBoolean("bandage3", bandage3);
			nbt.putBoolean("bandage4", bandage4);
			nbt.putDouble("DarkTimer", DarkTimer);
			nbt.putBoolean("PlayerDied", PlayerDied);
			nbt.putDouble("PillsEaten", PillsEaten);
			nbt.putBoolean("pose_lay", pose_lay);
			nbt.putBoolean("pose_sit", pose_sit);
			nbt.putBoolean("broken_leg", broken_leg);
			nbt.putDouble("pain_level", pain_level);
			nbt.putString("seat_entity", seat_entity);
			return nbt;
		}

		public void readNBT(Tag Tag) {
			CompoundTag nbt = (CompoundTag) Tag;
			debug_overlay_id = nbt.getDouble("debug_overlay_id");
			food = nbt.getDouble("food");
			water = nbt.getDouble("water");
			mental = nbt.getDouble("mental");
			vitamine_c = nbt.getDouble("vitamine_c");
			intoxication = nbt.getDouble("intoxication");
			survival = nbt.getBoolean("survival");
			temperature = nbt.getDouble("temperature");
			Drinked_Liquid_Pain = nbt.getBoolean("Drinked_Liquid_Pain");
			{
				ListTag LookedPositionListTag = nbt.getList("LookedPosition", 6);
				LookedPosition = new Vec3(LookedPositionListTag.getDouble(0), LookedPositionListTag.getDouble(1), LookedPositionListTag.getDouble(2));
			}
			sick_nutallergy = nbt.getBoolean("sick_nutallergy");
			sick_fat = nbt.getBoolean("sick_fat");
			sick_diabetes = nbt.getBoolean("sick_diabetes");
			sick_myopic = nbt.getBoolean("sick_myopic");
			Liquid_Pain_Timer = nbt.getDouble("Liquid_Pain_Timer");
			Eat_Nuts = nbt.getBoolean("Eat_Nuts");
			sick_heightfear = nbt.getBoolean("sick_heightfear");
			sick_nicotine = nbt.getBoolean("sick_nicotine");
			ShiftPressed = nbt.getBoolean("ShiftPressed");
			PlayerNickname = nbt.getString("PlayerNickname");
			FirstLogged = nbt.getBoolean("FirstLogged");
			bandage1 = nbt.getBoolean("bandage1");
			bandage2 = nbt.getBoolean("bandage2");
			bandage3 = nbt.getBoolean("bandage3");
			bandage4 = nbt.getBoolean("bandage4");
			DarkTimer = nbt.getDouble("DarkTimer");
			PlayerDied = nbt.getBoolean("PlayerDied");
			PillsEaten = nbt.getDouble("PillsEaten");
			pose_lay = nbt.getBoolean("pose_lay");
			pose_sit = nbt.getBoolean("pose_sit");
			broken_leg = nbt.getBoolean("broken_leg");
			pain_level = nbt.getDouble("pain_level");
			seat_entity = nbt.getString("seat_entity");
		}
	}

	public static class PlayerVariablesSyncMessage {
		private final PlayerVariables data;

		public PlayerVariablesSyncMessage(FriendlyByteBuf buffer) {
			this.data = new PlayerVariables();
			this.data.readNBT(buffer.readNbt());
		}

		public PlayerVariablesSyncMessage(PlayerVariables data) {
			this.data = data;
		}

		public static void buffer(PlayerVariablesSyncMessage message, FriendlyByteBuf buffer) {
			buffer.writeNbt((CompoundTag) message.data.writeNBT());
		}

		public static void handler(PlayerVariablesSyncMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
			NetworkEvent.Context context = contextSupplier.get();
			context.enqueueWork(() -> {
				if (!context.getDirection().getReceptionSide().isServer()) {
					PlayerVariables variables = ((PlayerVariables) Minecraft.getInstance().player.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()));
					variables.debug_overlay_id = message.data.debug_overlay_id;
					variables.food = message.data.food;
					variables.water = message.data.water;
					variables.mental = message.data.mental;
					variables.vitamine_c = message.data.vitamine_c;
					variables.intoxication = message.data.intoxication;
					variables.survival = message.data.survival;
					variables.temperature = message.data.temperature;
					variables.Drinked_Liquid_Pain = message.data.Drinked_Liquid_Pain;
					variables.LookedPosition = message.data.LookedPosition;
					variables.sick_nutallergy = message.data.sick_nutallergy;
					variables.sick_fat = message.data.sick_fat;
					variables.sick_diabetes = message.data.sick_diabetes;
					variables.sick_myopic = message.data.sick_myopic;
					variables.Liquid_Pain_Timer = message.data.Liquid_Pain_Timer;
					variables.Eat_Nuts = message.data.Eat_Nuts;
					variables.sick_heightfear = message.data.sick_heightfear;
					variables.sick_nicotine = message.data.sick_nicotine;
					variables.ShiftPressed = message.data.ShiftPressed;
					variables.PlayerNickname = message.data.PlayerNickname;
					variables.FirstLogged = message.data.FirstLogged;
					variables.bandage1 = message.data.bandage1;
					variables.bandage2 = message.data.bandage2;
					variables.bandage3 = message.data.bandage3;
					variables.bandage4 = message.data.bandage4;
					variables.DarkTimer = message.data.DarkTimer;
					variables.PlayerDied = message.data.PlayerDied;
					variables.PillsEaten = message.data.PillsEaten;
					variables.pose_lay = message.data.pose_lay;
					variables.pose_sit = message.data.pose_sit;
					variables.broken_leg = message.data.broken_leg;
					variables.pain_level = message.data.pain_level;
					variables.seat_entity = message.data.seat_entity;
				}
			});
			context.setPacketHandled(true);
		}
	}
}


package woowz.ebrn.network;

import woowz.ebrn.world.inventory.ActionsWindowMenu;
import woowz.ebrn.procedures.StandUpProcedure;
import woowz.ebrn.procedures.PressSitKeyProcedure;
import woowz.ebrn.procedures.PressLayKeyProcedure;
import woowz.ebrn.procedures.OpenNutritionalWindowProcedureProcedure;
import woowz.ebrn.procedures.OpenCraftingWindowProcedureProcedure;
import woowz.ebrn.EbrMod;

import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.BlockPos;

import java.util.function.Supplier;
import java.util.HashMap;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class ActionsWindowButtonMessage {
	private final int buttonID, x, y, z;

	public ActionsWindowButtonMessage(FriendlyByteBuf buffer) {
		this.buttonID = buffer.readInt();
		this.x = buffer.readInt();
		this.y = buffer.readInt();
		this.z = buffer.readInt();
	}

	public ActionsWindowButtonMessage(int buttonID, int x, int y, int z) {
		this.buttonID = buttonID;
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public static void buffer(ActionsWindowButtonMessage message, FriendlyByteBuf buffer) {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}

	public static void handler(ActionsWindowButtonMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
		NetworkEvent.Context context = contextSupplier.get();
		context.enqueueWork(() -> {
			Player entity = context.getSender();
			int buttonID = message.buttonID;
			int x = message.x;
			int y = message.y;
			int z = message.z;
			handleButtonAction(entity, buttonID, x, y, z);
		});
		context.setPacketHandled(true);
	}

	public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
		Level world = entity.level;
		HashMap guistate = ActionsWindowMenu.guistate;
		// security measure to prevent arbitrary chunk generation
		if (!world.hasChunkAt(new BlockPos(x, y, z)))
			return;
		if (buttonID == 2) {

			PressSitKeyProcedure.execute(entity);
		}
		if (buttonID == 3) {

			PressLayKeyProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 7) {

			StandUpProcedure.execute(entity);
		}
		if (buttonID == 8) {

			OpenCraftingWindowProcedureProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 9) {

			OpenNutritionalWindowProcedureProcedure.execute(world, x, y, z, entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		EbrMod.addNetworkMessage(ActionsWindowButtonMessage.class, ActionsWindowButtonMessage::buffer, ActionsWindowButtonMessage::new, ActionsWindowButtonMessage::handler);
	}
}

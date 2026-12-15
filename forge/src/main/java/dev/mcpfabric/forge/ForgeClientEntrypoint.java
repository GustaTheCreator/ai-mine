package dev.mcpfabric.forge;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.mcpfabric.client.AiControl;
import dev.mcpfabric.client.ClientEvents;
import dev.mcpfabric.client.McpFabricClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.ChatType;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.client.event.ClientChatReceivedEvent;
import net.minecraftforge.client.event.RegisterClientCommandsEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.GameShuttingDownEvent;
import net.minecraftforge.event.TickEvent;

import java.util.UUID;

/**
 * Forge client hooks (physical client only), registered from {@code ForgeEntrypoint} after the shared
 * core is initialized.
 */
final class ForgeClientEntrypoint {
	/** Sender UUID NeoForge reports for messages without a player sender (Util.NIL_UUID). */
	private static final UUID NO_SENDER = new UUID(0L, 0L);

	static void init(IEventBus modBus) {
		McpFabricClient.init();

		modBus.addListener(ForgeClientEntrypoint::onRegisterKeys);
		MinecraftForge.EVENT_BUS.addListener(ForgeClientEntrypoint::onRegisterCommands);
		MinecraftForge.EVENT_BUS.addListener(ForgeClientEntrypoint::onClientTick);
		MinecraftForge.EVENT_BUS.addListener(EventPriority.LOWEST, ForgeClientEntrypoint::onChat);
		MinecraftForge.EVENT_BUS.addListener(ForgeClientEntrypoint::onGameShuttingDown);
	}

	private static void onRegisterKeys(RegisterKeyMappingsEvent event) {
		event.register(AiControl.TOGGLE_KEY);
		event.register(AiControl.APPROVE_KEY);
		event.register(AiControl.DENY_KEY);
	}

	private static void onRegisterCommands(RegisterClientCommandsEvent event) {
		event.getDispatcher().register(Commands.literal("mcpfabric")
				.executes(ctx -> { AiControl.status(); return 1; })
				.then(Commands.literal("stop").executes(ctx -> { AiControl.pause(); return 1; }))
				.then(Commands.literal("resume").executes(ctx -> { AiControl.resume(); return 1; }))
				.then(Commands.literal("status").executes(ctx -> { AiControl.status(); return 1; }))
				.then(answer("approve", true))
				.then(answer("deny", false)));
	}

	/** {@code approve [id]} / {@code deny [id]}: without an id, the oldest request. */
	private static LiteralArgumentBuilder<CommandSourceStack> answer(String name, boolean approve) {
		return Commands.literal(name)
				.executes(ctx -> { AiControl.answer(0, approve); return 1; })
				.then(Commands.argument("id", IntegerArgumentType.integer(1))
						.executes(ctx -> { AiControl.answer(IntegerArgumentType.getInteger(ctx, "id"), approve); return 1; }));
	}

	private static void onClientTick(TickEvent.ClientTickEvent event) {
		if (event.phase == TickEvent.Phase.END) {
			McpFabricClient.onClientTick(Minecraft.getInstance());
		}
	}

	private static void onGameShuttingDown(GameShuttingDownEvent event) {
		McpFabricClient.onClientStopping();
	}

	// ClientChatReceivedEvent.System (game / action-bar messages) is a subclass, so one listener
	// sees both kinds.
	private static void onChat(ClientChatReceivedEvent event) {
		if (event instanceof ClientChatReceivedEvent.System system) {
			ClientEvents.onSystemMessage(system.getMessage(), system.isOverlay());
		} else {
			ClientEvents.onChatMessage(event.getMessage(), senderName(event), event.getBoundChatType());
		}
	}

	/** Profile name of the sender (matches Fabric's GameProfile name), else the chat display name. */
	private static String senderName(ClientChatReceivedEvent event) {
		ClientPacketListener connection = Minecraft.getInstance().getConnection();
		if (connection != null && !NO_SENDER.equals(event.getSender())) {
			PlayerInfo info = connection.getPlayerInfo(event.getSender());
			if (info != null) {
				//? if <1.21.9 {
				return info.getProfile().getName();
				//?} else
				/*return info.getProfile().name();*/
			}
		}
		ChatType.Bound bound = event.getBoundChatType();
		return bound != null ? bound.name().getString() : null;
	}
}

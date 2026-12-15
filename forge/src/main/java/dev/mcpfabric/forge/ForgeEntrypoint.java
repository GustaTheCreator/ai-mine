package dev.mcpfabric.forge;

import dev.mcpfabric.McpFabric;
import dev.mcpfabric.handlers.GameEvents;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.ServerChatEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.event.server.ServerStoppingEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

/**
 * Forge entrypoint: wires Forge game events to the shared core. Forge has one {@code @Mod} for both
 * dists, so the client hooks are registered from here on the physical client only. Observers run at
 * {@link EventPriority#LOWEST} and skip cancelled events (Forge's default), so they see what
 * actually happened, like Fabric's post-action callbacks.
 */
@Mod(McpFabric.MOD_ID)
public final class ForgeEntrypoint {
	public ForgeEntrypoint(FMLJavaModLoadingContext context) {
		Dist dist = FMLEnvironment.dist;
		String version = ModList.get().getModContainerById(McpFabric.MOD_ID)
				.map(c -> c.getModInfo().getVersion().toString()).orElse("unknown");
		McpFabric.init(new ForgePlatform(version, dist));

		IEventBus bus = MinecraftForge.EVENT_BUS;
		bus.addListener(ForgeEntrypoint::onServerStarted);
		bus.addListener(ForgeEntrypoint::onServerStopping);
		bus.addListener(ForgeEntrypoint::onServerStopped);
		bus.addListener(ForgeEntrypoint::onServerTick);
		bus.addListener(EventPriority.LOWEST, ForgeEntrypoint::onChat);
		bus.addListener(ForgeEntrypoint::onPlayerJoin);
		bus.addListener(ForgeEntrypoint::onPlayerLeave);
		bus.addListener(EventPriority.LOWEST, ForgeEntrypoint::onDeath);
		bus.addListener(EventPriority.LOWEST, ForgeEntrypoint::onDamage);

		if (dist == Dist.CLIENT) {
			ForgeClientEntrypoint.init(context.getModEventBus());
		}
	}

	private static void onServerStarted(ServerStartedEvent event) {
		McpFabric.onServerStarted(event.getServer());
	}

	private static void onServerStopping(ServerStoppingEvent event) {
		McpFabric.onServerStopping(event.getServer());
	}

	private static void onServerStopped(ServerStoppedEvent event) {
		McpFabric.onServerStopped(event.getServer());
	}

	private static void onServerTick(TickEvent.ServerTickEvent event) {
		if (event.phase == TickEvent.Phase.END) {
			McpFabric.onServerTick(event.getServer());
		}
	}

	private static void onChat(ServerChatEvent event) {
		GameEvents.onChat(event.getPlayer(), event.getRawText());
	}

	private static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
		GameEvents.onPlayerJoin(event.getEntity());
	}

	private static void onPlayerLeave(PlayerEvent.PlayerLoggedOutEvent event) {
		GameEvents.onPlayerLeave(event.getEntity());
	}

	private static void onDeath(LivingDeathEvent event) {
		if (!event.getEntity().level().isClientSide()) {
			GameEvents.onDeath(event.getEntity(), event.getSource());
		}
	}

	private static void onDamage(LivingHurtEvent event) {
		if (!event.getEntity().level().isClientSide()) {
			GameEvents.onDamage(event.getEntity(), event.getSource(), event.getAmount());
		}
	}
}

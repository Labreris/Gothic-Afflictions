package net.larchfen.gothicafflictions.event;

import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;

/**
 * Logical server lifecycle hooks shared by dedicated servers and single-player worlds.
 * No physical-server restriction is used because integrated servers also fire these events.
 */
@EventBusSubscriber(modid = GothicAfflictions.MOD_ID)
public final class ModServerEvents {
    private ModServerEvents() {
    }

    @SubscribeEvent
    public static void onServerStarting(ServerStartingEvent event) {
        ModLogger.SERVER.info("Server starting ({})",
                event.getServer().isDedicatedServer() ? "dedicated" : "integrated");
    }

    @SubscribeEvent
    public static void onServerStarted(ServerStartedEvent event) {
        ModLogger.SERVER.info("Server started");
    }

    @SubscribeEvent
    public static void onServerStopping(ServerStoppingEvent event) {
        ModLogger.SERVER.info("Server stopping");
    }

    @SubscribeEvent
    public static void onServerStopped(ServerStoppedEvent event) {
        ModLogger.SERVER.info("Server stopped");
    }
}

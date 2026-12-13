package net.larchfen.gothicafflictions.event;

import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;

/** Logs configuration lifecycle events without exposing configuration contents. */
@EventBusSubscriber(modid = GothicAfflictions.MOD_ID)
public final class ModConfigEvents {
    private ModConfigEvents() {
    }

    @SubscribeEvent
    public static void onConfigLoading(ModConfigEvent.Loading event) {
        if (GothicAfflictions.MOD_ID.equals(event.getConfig().getModId())) {
            ModLogger.CONFIG.info("Loaded configuration: {}", event.getConfig().getFileName());
        }
    }

    @SubscribeEvent
    public static void onConfigReloading(ModConfigEvent.Reloading event) {
        if (GothicAfflictions.MOD_ID.equals(event.getConfig().getModId())) {
            ModLogger.CONFIG.info("Reloaded configuration: {}", event.getConfig().getFileName());
        }
    }
}

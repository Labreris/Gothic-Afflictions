package net.larchfen.gothicafflictions.event;

import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.config.ModCommonConfig;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;

/** Applies configuration values when files are loaded or edited while the game runs. */
@EventBusSubscriber(modid = GothicAfflictions.MOD_ID)
public final class ModConfigEvents {
    private ModConfigEvents() {
    }

    @SubscribeEvent
    public static void onConfigLoading(ModConfigEvent.Loading event) {
        onConfigChanged(event.getConfig(), "Loaded");
    }

    @SubscribeEvent
    public static void onConfigReloading(ModConfigEvent.Reloading event) {
        onConfigChanged(event.getConfig(), "Reloaded");
    }

    private static void onConfigChanged(ModConfig config, String action) {
        if (!GothicAfflictions.MOD_ID.equals(config.getModId())) {
            return;
        }
        if (config.getSpec() == ModCommonConfig.SPEC) {
            ModCommonConfig.apply();
        }
        ModLogger.CONFIG.info("{} {} configuration: {}", action, config.getType().extension(), config.getFileName());
    }
}

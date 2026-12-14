package net.larchfen.gothicafflictions;

import net.larchfen.gothicafflictions.block.ModBlocks;
import net.larchfen.gothicafflictions.component.ModDataComponents;
import net.larchfen.gothicafflictions.config.ModCommonConfig;
import net.larchfen.gothicafflictions.config.ModServerConfig;
import net.larchfen.gothicafflictions.entity.ModEntities;
import net.larchfen.gothicafflictions.item.ModCreativeModeTabs;
import net.larchfen.gothicafflictions.item.ModItems;
import net.larchfen.gothicafflictions.sound.ModSounds;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.larchfen.gothicafflictions.worldgen.tree.ModTrunkPlacers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

/** Common mod entry point. Lifecycle listeners live in the event package; client setup in {@link GothicAfflictionsClient}. */
@Mod(GothicAfflictions.MOD_ID)
public final class GothicAfflictions {
    public static final String MOD_ID = "gothicafflictions";

    public GothicAfflictions(IEventBus modEventBus, ModContainer modContainer) {
        ModLogger.CORE.info("Initializing Gothic Afflictions {}", modContainer.getModInfo().getVersion());

        try (var timer = ModLogger.REGISTRY.time("Attaching registries")) {
            ModCreativeModeTabs.register(modEventBus);
            ModItems.register(modEventBus);
            ModBlocks.register(modEventBus);
            ModDataComponents.register(modEventBus);
            ModSounds.register(modEventBus);
            ModTrunkPlacers.register(modEventBus);
            ModEntities.register(modEventBus);
        }

        modContainer.registerConfig(ModConfig.Type.COMMON, ModCommonConfig.SPEC);
        modContainer.registerConfig(ModConfig.Type.SERVER, ModServerConfig.SPEC);
        ModLogger.CONFIG.debug("Registered common and server configuration specifications");
    }
}

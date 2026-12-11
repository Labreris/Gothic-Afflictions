package net.larchfen.gothicafflictions;

import net.larchfen.gothicafflictions.block.ModBlocks;
import net.larchfen.gothicafflictions.component.ModDataComponents;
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
import org.slf4j.Logger;

/** Common mod entry point. Lifecycle listeners live in the event package. */
@Mod(GothicAfflictions.MOD_ID)
public class GothicAfflictions {
    public static final String MOD_ID = "gothicafflictions";

    /** Retains the original public logger for compatibility with existing callers. */
    public static final Logger LOGGER = ModLogger.CORE;

    public GothicAfflictions(IEventBus modEventBus, ModContainer modContainer) {
        LOGGER.info("Initializing Gothic Afflictions");

        ModCreativeModeTabs.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModDataComponents.register(modEventBus);
        ModSounds.register(modEventBus);
        ModTrunkPlacers.register(modEventBus);
        ModEntities.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        ModLogger.CONFIG.debug("Registered common configuration specification");
        LOGGER.info("Mod registration listeners attached");
    }
}

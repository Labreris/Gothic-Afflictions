package net.larchfen.gothicafflictions.event;

import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.block.ModBlocks;
import net.larchfen.gothicafflictions.config.ModCommonConfig;
import net.larchfen.gothicafflictions.entity.ModEntities;
import net.larchfen.gothicafflictions.entity.custom.WerewolfEntity;
import net.larchfen.gothicafflictions.item.ModItems;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.larchfen.gothicafflictions.worldgen.biome.ModBiomes;
import net.larchfen.gothicafflictions.worldgen.biome.ModMaterialRules;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import terrablender.api.SurfaceRuleManager;

/** Common mod-bus lifecycle and registration events, safe on both physical sides. */
@EventBusSubscriber(modid = GothicAfflictions.MOD_ID)
public final class ModEventBusEvents {
    private ModEventBusEvents() {
    }

    /**
     * TerraBlender registration is deferred to the synchronized setup work queue
     * rather than mutating shared registries from the parallel setup event.
     */
    @SubscribeEvent
    public static void commonSetup(FMLCommonSetupEvent event) {
        ModLogger.CORE.debug("Scheduling common setup");
        event.enqueueWork(() -> {
            try (var timer = ModLogger.WORLDGEN.time("TerraBlender region and surface rule registration")) {
                ModBiomes.registerBiomes();
                SurfaceRuleManager.addSurfaceRules(SurfaceRuleManager.RuleCategory.OVERWORLD, GothicAfflictions.MOD_ID, ModMaterialRules.makeRules());
            }
            ModLogger.WORLDGEN.info("Registered overworld surface rules");
            if (ModCommonConfig.LOG_STARTUP_SUMMARY.getAsBoolean()) {
                ModLogger.CORE.info("Common setup complete: {} blocks, {} items, {} entity types", ModBlocks.BLOCKS.getEntries().size(), ModItems.ITEMS.getEntries().size(), ModEntities.ENTITY_TYPES.getEntries().size());
            }
        });
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.WEREWOLF.get(), WerewolfEntity.createAttributes().build());
        ModLogger.ENTITY.debug("Registered werewolf attributes");
    }
}

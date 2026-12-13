package net.larchfen.gothicafflictions.worldgen.biome;

import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.larchfen.gothicafflictions.worldgen.biome.region.OverworldRegion;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import terrablender.api.Regions;

public class ModBiomes {

    public static final ResourceKey<Biome> DUSKLANDS = registerBiomeKey("dusklands");

    public static void registerBiomes() {
        Regions.register(new OverworldRegion(ResourceLocation.fromNamespaceAndPath(GothicAfflictions.MOD_ID, "gothicafflictions_overworld"), 20));
        ModLogger.WORLDGEN.info("Registered Gothic Afflictions overworld region (weight 20)");
    }

    public static void bootstrap(BootstrapContext<Biome> context) {
        ModLogger.WORLDGEN.debug("Bootstrapping biomes");
        var carvers = context.lookup(Registries.CONFIGURED_CARVER);
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);

        register(context, DUSKLANDS, ModOverworldBiomes.Dusklands(placedFeatures, carvers));

    }

    private static void register(BootstrapContext<Biome> context, ResourceKey<Biome> key, Biome biome) {
        context.register(key, biome);
    }

    private static ResourceKey<Biome> registerBiomeKey(String name) {
        return ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(GothicAfflictions.MOD_ID, name));
    }
}

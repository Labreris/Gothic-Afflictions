package net.larchfen.gothicafflictions.worldgen;

import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.larchfen.gothicafflictions.worldgen.biome.ModBiomes;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModBiomeModifiers {
    public static final ResourceKey<BiomeModifier> ADD_HEMATITE_ORE = registerKey("add_hematite_ore");
    public static final ResourceKey<BiomeModifier> ADD_SILVER_ORE = registerKey("add_silver_ore");
    public static final ResourceKey<BiomeModifier> ADD_END_SILVER_ORE = registerKey("add_end_silver_ore");
    public static final ResourceKey<BiomeModifier> ADD_TALCUM_ORE = registerKey("add_talcum_ore");
    public static final ResourceKey<BiomeModifier> ADD_CALCITE_TALCUM_ORE = registerKey("add_calcite_talcum_ore");
    public static final ResourceKey<BiomeModifier> ADD_DUSKWOOD_BLACK_TREES = registerKey("add_duskwood_black_trees");
    public static final ResourceKey<BiomeModifier> ADD_DUSKWOOD_RED_TREES = registerKey("add_duskwood_red_trees");
    public static final ResourceKey<BiomeModifier> ADD_DUSKWOOD_ORANGE_TREES = registerKey("add_duskwood_orange_trees");
    public static final ResourceKey<BiomeModifier> ADD_DUSKWOOD_BLACK_TREES_SPARSE = registerKey("add_duskwood_black_trees_sparse");
    public static final ResourceKey<BiomeModifier> ADD_DUSKWOOD_RED_TREES_SPARSE = registerKey("add_duskwood_red_trees_sparse");
    public static final ResourceKey<BiomeModifier> ADD_DUSKWOOD_ORANGE_TREES_SPARSE = registerKey("add_duskwood_orange_trees_sparse");
    public static final ResourceKey<BiomeModifier> ADD_DUSKLANDS_MOSS_PATCH = registerKey("add_dusklands_moss_patch");
    public static final ResourceKey<BiomeModifier> ADD_DUSKLANDS_MOSS_IN_WATER = registerKey("add_dusklands_moss_in_water");


    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        ModLogger.WORLDGEN.debug("Bootstrapping biome modifiers");
        // CF -> PF -> BM
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        var biomes = context.lookup(Registries.BIOME);

        context.register(ADD_HEMATITE_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.HEMATITE_ORE_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_ORES));

        //Example for individual biomes:
        // context.register(ADD_HEMATITE_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
        //         HolderSet.direct(biomes.getOrThrow(Biomes.PLAINS), biomes.getOrThrow(Biomes.FOREST)),
        //         HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.HEMATITE_ORE_PLACED_KEY)),
        //         GenerationStep.Decoration.UNDERGROUND_ORES));

        context.register(ADD_SILVER_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.SILVER_ORE_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_ORES));

        context.register(ADD_END_SILVER_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_END),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.END_SILVER_ORE_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_ORES));

        context.register(ADD_TALCUM_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.TALCUM_ORE_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_ORES));

        context.register(ADD_CALCITE_TALCUM_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.CALCITE_TALCUM_ORE_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_ORES));

        context.register(ADD_DUSKWOOD_BLACK_TREES, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(ModBiomes.DUSKLANDS)),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.DUSKWOOD_BLACK_PLACED_KEY)),
                GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_DUSKWOOD_RED_TREES, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(ModBiomes.DUSKLANDS)),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.DUSKWOOD_RED_PLACED_KEY)),
                GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_DUSKWOOD_ORANGE_TREES, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(ModBiomes.DUSKLANDS)),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.DUSKWOOD_ORANGE_PLACED_KEY)),
                GenerationStep.Decoration.VEGETAL_DECORATION));

        context.register(ADD_DUSKWOOD_BLACK_TREES_SPARSE, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(ModBiomes.DUSKLANDS)),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.DUSKWOOD_BLACK_SPARSE_PLACED_KEY)),
                GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_DUSKWOOD_RED_TREES_SPARSE, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(ModBiomes.DUSKLANDS)),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.DUSKWOOD_RED_SPARSE_PLACED_KEY)),
                GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_DUSKWOOD_ORANGE_TREES_SPARSE, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(ModBiomes.DUSKLANDS)),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.DUSKWOOD_ORANGE_SPARSE_PLACED_KEY)),
                GenerationStep.Decoration.VEGETAL_DECORATION));
/*
        context.register(ADD_DUSKLANDS_MOSS_PATCH, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(ModBiomes.DUSKLANDS)),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.DUSKLANDS_MOSS_PATCH_PLACED_KEY)),
                GenerationStep.Decoration.VEGETAL_DECORATION));

        /*
        context.register(ADD_DUSKLANDS_MOSS_IN_WATER, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(ModBiomes.DUSKLANDS)),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.DUSKLANDS_MOSS_IN_WATER_PLACED_KEY)),
                GenerationStep.Decoration.VEGETAL_DECORATION));
         */

    }

    private static ResourceKey<BiomeModifier> registerKey(String name) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ResourceLocation.fromNamespaceAndPath(GothicAfflictions.MOD_ID, name));
    }
}

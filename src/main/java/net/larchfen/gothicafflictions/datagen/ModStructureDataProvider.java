package net.larchfen.gothicafflictions.datagen;

import com.google.gson.Gson;
import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public final class ModStructureDataProvider implements DataProvider {

    private static final Gson GSON = new Gson();

    private static final String MOD_ID = GothicAfflictions.MOD_ID;

    private static final String ANCIENT_OAK_TREE =
            MOD_ID + ":ancient_oak_tree";

    private final Path dataPath;

    public ModStructureDataProvider(PackOutput output) {
        this.dataPath = output
                .getOutputFolder(PackOutput.Target.DATA_PACK)
                .resolve(MOD_ID);
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        ModLogger.DATAGEN.debug("Generating structure data");

        return CompletableFuture.allOf(
                generateBiomeTags(output),
                generateStructures(output),
                generateStructureSets(output),
                generateTemplatePools(output)
        );
    }

    private CompletableFuture<?> generateBiomeTags(
            CachedOutput output
    ) {
        return save(
                output,
                "tags/worldgen/biome/has_structure/ancient_oak_tree",
                Map.of(
                        "replace", false,
                        "values", List.of(
                                "minecraft:forest",
                                "minecraft:old_growth_birch_forest",
                                "minecraft:plains",
                                "minecraft:dark_forest"
                        )
                )
        );
    }

    private CompletableFuture<?> generateStructures(
            CachedOutput output
    ) {
        return save(
                output,
                "worldgen/structure/ancient_oak_tree",
                Map.ofEntries(
                        Map.entry("type", "minecraft:jigsaw"),
                        Map.entry("biomes", "#" + MOD_ID + ":has_structure/ancient_oak_tree"),
                        Map.entry("step", "surface_structures"),
                        Map.entry("spawn_overrides", Map.of()),
                        Map.entry("terrain_adaptation", "none"),
                        Map.entry("start_pool", ANCIENT_OAK_TREE + "/start_pool"),
                        Map.entry("size", 5),
                        Map.entry("max_distance_from_center", 24),
                        Map.entry("start_height", Map.of("absolute", -4)),
                        Map.entry("project_start_to_heightmap", "WORLD_SURFACE_WG"),
                        Map.entry("valid_biome_radius_check", 1),
                        Map.entry("terrain_height_radius_check", 1),
                        Map.entry("allowed_terrain_height_range", 4),
                        Map.entry("cannot_spawn_in_liquid", true),
                        Map.entry("y_allowance", Map.of("min_y_allowed", 65)),
                        Map.entry("burying_type", "LOWEST_SIDE"),
                        Map.entry("use_bounding_box_hack", false),
                        Map.entry("use_expansion_hack", false)
                )
        );
    }

    private CompletableFuture<?> generateStructureSets(
            CachedOutput output
    ) {
        return save(
                output,
                "worldgen/structure_set/ancient_oak_tree",
                Map.of(
                        "structures", List.of(
                                Map.of(
                                        "structure", ANCIENT_OAK_TREE,
                                        "weight", 1
                                )
                        ),

                        "placement", Map.of(
                                "type", "minecraft:random_spread",
                                "salt", 1554347586,
                                "spacing", 20,
                                "separation", 10
                        )
                )
        );
    }

    private CompletableFuture<?> generateTemplatePools(
            CachedOutput output
    ) {
        return CompletableFuture.allOf(
                generateTemplatePool(
                        output,
                        "ancient_oak_tree/start_pool",
                        "ancient_oak_tree",
                        1
                ),

                generateTemplatePool(
                        output,
                        "ancient_oak_tree/side_pool",
                        "ancient_oak_tree_crown",
                        5
                )
        );
    }

    private CompletableFuture<?> generateTemplatePool(
            CachedOutput output,
            String poolName,
            String structureName,
            int weight
    ) {
        return save(
                output,
                "worldgen/template_pool/" + poolName,
                Map.of(
                        "name", MOD_ID + ":" + poolName,
                        "fallback", "minecraft:empty",
                        "elements", List.of(
                                Map.of(
                                        "weight", weight,
                                        "element", Map.of(
                                                "location",
                                                MOD_ID + ":" + structureName,
                                                "processors",
                                                "minecraft:empty",
                                                "projection",
                                                "rigid",
                                                "element_type",
                                                "minecraft:single_pool_element"
                                        )
                                )
                        )
                )
        );
    }

    private CompletableFuture<?> save(
            CachedOutput output,
            String path,
            Object value
    ) {
        return DataProvider.saveStable(
                output,
                GSON.toJsonTree(value),
                dataPath.resolve(path + ".json")
        );
    }

    @Override
    public String getName() {
        return "Gothic Afflictions Structure Data";
    }
}
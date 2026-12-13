package net.larchfen.gothicafflictions.datagen;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.block.custom.properties.ColumnType;
import net.larchfen.gothicafflictions.block.custom.properties.LargeDiscType;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public final class ModCustomModelProvider implements DataProvider {

    private static final Gson GSON = new Gson();

    private static final String MOD_ID = GothicAfflictions.MOD_ID;

    private static final String OAK_LOG =
            "minecraft:block/oak_log";

    private static final String STRIPPED_OAK_LOG =
            "minecraft:block/stripped_oak_log";

    private final Path assets;

    public ModCustomModelProvider(PackOutput output) {
        this.assets = output
                .getOutputFolder(PackOutput.Target.RESOURCE_PACK)
                .resolve(MOD_ID);
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        ModLogger.DATAGEN.debug("Generating custom models and blockstates");

        List<CompletableFuture<?>> writes = new ArrayList<>();

        generateHematitePillarModels(writes, output);
        generateHematitePillarBlockstates(writes, output);

        generateAncientOakModels(writes, output);
        generateAncientOakBlockstates(writes, output);

        generateRitualDaggerModel(writes, output);

        return CompletableFuture.allOf(writes.toArray(CompletableFuture<?>[]::new)).whenComplete((unused, failure) -> {
            if (failure != null) {
                ModLogger.DATAGEN.error("Custom model generation failed", failure);
            } else {
                ModLogger.DATAGEN.debug("Generated {} custom model and blockstate outputs", writes.size());
            }
        });
    }

    private void generateHematitePillarModels(
            List<CompletableFuture<?>> writes,
            CachedOutput output
    ) {
        for (String suffix : List.of("", "_bottom", "_middle", "_top")) {
            String name = "hematite_pillar" + suffix;

            write(writes, output,
                    "models/block/column/" + name,
                    Map.of(
                            "parent", "minecraft:block/cube_column",
                            "textures", Map.of(
                                    "end", modTexture("block/column/hematite_pillar_end"),
                                    "side", modTexture("block/column/" + name)
                            )
                    )
            );
        }
    }

    private void generateHematitePillarBlockstates(
            List<CompletableFuture<?>> writes,
            CachedOutput output
    ) {
        JsonObject variants = new JsonObject();

        for (ColumnType type : ColumnType.values()) {
            String suffix = type == ColumnType.NONE ? "" : "_" + type.getSerializedName();

            String model = modModel("column/hematite_pillar" + suffix);

            addAxisVariants(variants, type.getSerializedName(), model, type == ColumnType.NONE ? 90 : 270);
        }

        writeBlock(writes, output, "hematite_pillar", variants, modModel("column/hematite_pillar"));
    }

    private void generateAncientOakModels(
            List<CompletableFuture<?>> writes,
            CachedOutput output
    ) {
        writeAncientOakModel(writes, output, 1, oakTop(7), oakTop(4), OAK_LOG, oakTop(8), OAK_LOG);
        writeAncientOakModel(writes, output, 2, oakTop(6), oakTop(4), OAK_LOG, STRIPPED_OAK_LOG, oakTop(8));
        writeAncientOakModel(writes, output, 3, oakTop(5), OAK_LOG, OAK_LOG, oakTop(4), oakTop(8));
        writeAncientOakModel(writes, output, 4, oakTop(4), OAK_LOG, oakTop(8), oakTop(4), STRIPPED_OAK_LOG);
        writeAncientOakModel(writes, output, 5, oakTop(3), OAK_LOG, oakTop(8), OAK_LOG, oakTop(4));
        writeAncientOakModel(writes, output, 6, oakTop(2), oakTop(8), STRIPPED_OAK_LOG, OAK_LOG, oakTop(4));
        writeAncientOakModel(writes, output, 7, oakTop(1), oakTop(8), oakTop(4), OAK_LOG, OAK_LOG);
        writeAncientOakModel(writes, output, 8, oakTop(8), STRIPPED_OAK_LOG, oakTop(4), oakTop(8), OAK_LOG);
    }

    private void writeAncientOakModel(
            List<CompletableFuture<?>> writes,
            CachedOutput output,
            int index,
            String down,
            String east,
            String north,
            String south,
            String west
    ) {
        write(
                writes,
                output,
                "models/block/mega_tree/ancient_oak_log_" + index,
                Map.of(
                        "parent", "minecraft:block/cube",
                        "textures", Map.of(
                                "down", down,
                                "east", east,
                                "north", north,
                                "south", south,
                                "west", west,
                                "up", oakTop(index),
                                "particle", OAK_LOG
                        )
                )
        );
    }

    private void generateAncientOakBlockstates(
            List<CompletableFuture<?>> writes,
            CachedOutput output
    ) {
        JsonObject variants = new JsonObject();

        for (LargeDiscType type : LargeDiscType.values()) {
            String model = switch (type) {
                case NONE -> "minecraft:block/oak_log";
                case MIDDLE -> "minecraft:block/stripped_oak_log";
                case NW_CORNER -> oakModel(7);
                case NORTH_SIDE -> oakModel(6);
                case NE_CORNER -> oakModel(5);
                case EAST_SIDE -> oakModel(4);
                case SE_CORNER -> oakModel(3);
                case SOUTH_SIDE -> oakModel(2);
                case SW_CORNER -> oakModel(1);
                case WEST_SIDE -> oakModel(8);
            };

            int zRotation = type == LargeDiscType.NONE || type == LargeDiscType.MIDDLE ? 90 : 270;

            addAxisVariants(variants, type.getSerializedName(), model, zRotation);
        }

        writeBlock(writes, output, "ancient_oak_log", variants, oakModel(1));

        for (int index = 2; index <= 8; index++) {
            JsonObject decorativeVariants = new JsonObject();

            decorativeVariants.add("", variant(oakModel(index), 0, 0));

            writeBlock(writes, output, "ancient_oak_log_" + index, decorativeVariants, oakModel(index));
        }
    }

    private void generateRitualDaggerModel(
            List<CompletableFuture<?>> writes,
            CachedOutput output
    ) {
        write(
                writes,
                output,
                "models/item/ritual_dagger",
                Map.of(
                        "parent", "minecraft:item/generated",

                        "textures", Map.of(
                                "layer0", modTexture("item/ritual_dagger")
                        ),

                        "display", Map.of(
                                "thirdperson_righthand", transform(
                                        0, -90, -135,
                                        0, -7.75, 1.25,
                                        0.85, 0.85, 0.85
                                ),

                                "thirdperson_lefthand", transform(
                                        0, 90, 135,
                                        0, -7.75, 1.25,
                                        0.85, 0.85, 0.85
                                ),

                                "firstperson_righthand", transform(
                                        -70, 90, 0,
                                        1.13, 5, 1.13,
                                        0.68, 0.68, 0.68
                                ),

                                "firstperson_lefthand", transform(
                                        -70, -90, 0,
                                        1.13, 5, 1.13,
                                        0.68, 0.68, 0.68
                                ),

                                "head", transform(
                                        45, -90, -135,
                                        0, 7, 7,
                                        1.3, 1.3, 1.3
                                )
                        )
                )
        );
    }

    private static Map<String, List<Double>> transform(
            double rotationX,
            double rotationY,
            double rotationZ,
            double translationX,
            double translationY,
            double translationZ,
            double scaleX,
            double scaleY,
            double scaleZ
    ) {
        return Map.of(
                "rotation", List.of(
                        rotationX,
                        rotationY,
                        rotationZ
                ),
                "translation", List.of(
                        translationX,
                        translationY,
                        translationZ
                ),
                "scale", List.of(
                        scaleX,
                        scaleY,
                        scaleZ
                )
        );
    }

    private static void addAxisVariants(
            JsonObject variants,
            String type,
            String model,
            int zRotation
    ) {
        variants.add(
                "type=" + type + ",axis=x",
                variant(model, 90, 90)
        );

        variants.add(
                "type=" + type + ",axis=y",
                variant(model, 0, 0)
        );

        variants.add(
                "type=" + type + ",axis=z",
                variant(model, zRotation, 0)
        );
    }

    private static JsonObject variant(
            String model,
            int x,
            int y
    ) {
        JsonObject json = new JsonObject();

        json.addProperty("model", model);

        if (x != 0) {
            json.addProperty("x", x);
        }

        if (y != 0) {
            json.addProperty("y", y);
        }

        return json;
    }

    private void writeBlock(
            List<CompletableFuture<?>> writes,
            CachedOutput output,
            String name,
            JsonObject variants,
            String itemParent
    ) {
        JsonObject state = new JsonObject();
        state.add("variants", variants);

        JsonObject item = new JsonObject();
        item.addProperty("parent", itemParent);

        writes.add(DataProvider.saveStable(
                output,
                state,
                assets.resolve("blockstates/" + name + ".json")
        ));

        writes.add(DataProvider.saveStable(
                output,
                item,
                assets.resolve("models/item/" + name + ".json")
        ));
    }

    private void write(
            List<CompletableFuture<?>> writes,
            CachedOutput output,
            String path,
            Object data
    ) {
        writes.add(DataProvider.saveStable(
                output,
                GSON.toJsonTree(data),
                assets.resolve(path + ".json")
        ));
    }

    private static String modModel(String path) {
        return MOD_ID + ":block/" + path;
    }

    private static String modTexture(String path) {
        return MOD_ID + ":" + path;
    }

    private static String oakModel(int index) {
        return modModel(
                "mega_tree/ancient_oak_log_" + index
        );
    }

    private static String oakTop(int index) {
        return modTexture(
                "block/mega_tree/ancient_oak_log_" + index + "_top"
        );
    }

    @Override
    public String getName() {
        return "Gothic Afflictions Custom Models";
    }
}
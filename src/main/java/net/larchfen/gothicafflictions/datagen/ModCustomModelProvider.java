package net.larchfen.gothicafflictions.datagen;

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
import java.util.concurrent.CompletableFuture;

/**
 * Generates the custom column and ancient oak blockstates and item-model references.
 * The hand-authored geometry and textures remain in main resources. Explicit rotations
 * preserve the UV orientation of the original models instead of guessing from the axis.
 */
public final class ModCustomModelProvider implements DataProvider {
    private final Path assets;

    public ModCustomModelProvider(PackOutput output) {
        assets = output.getOutputFolder().resolve("assets").resolve(GothicAfflictions.MOD_ID);
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        ModLogger.DATAGEN.debug("Generating custom pillar and ancient oak models");
        List<CompletableFuture<?>> writes = new ArrayList<>();
        JsonObject pillar = new JsonObject();
        for (ColumnType type : ColumnType.values()) {
            String suffix = type == ColumnType.NONE ? "" : "_" + type.getSerializedName();
            addAxisVariants(pillar, type.getSerializedName(), modModel("column/hematite_pillar" + suffix), type == ColumnType.NONE ? 90 : 270);
        }
        writeBlock(writes, output, "hematite_pillar", pillar, modModel("column/hematite_pillar"));

        JsonObject oak = new JsonObject();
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
            addAxisVariants(oak, type.getSerializedName(), model, type == LargeDiscType.NONE || type == LargeDiscType.MIDDLE ? 90 : 270);
        }
        writeBlock(writes, output, "ancient_oak_log", oak, oakModel(1));

        // These separately registered decorative logs have a fixed texture in the original assets.
        for (int index = 2; index <= 8; index++) {
            JsonObject variants = new JsonObject();
            variants.add("", variant(oakModel(index), 0, 0));
            writeBlock(writes, output, "ancient_oak_log_" + index, variants, oakModel(index));
        }
        return CompletableFuture.allOf(writes.toArray(CompletableFuture<?>[]::new)).whenComplete((unused, failure) -> {
            if (failure != null) {
                ModLogger.DATAGEN.error("Custom model generation failed", failure);
            } else {
                ModLogger.DATAGEN.debug("Completed {} custom model and blockstate outputs", writes.size());
            }
        });
    }

    /** Adds the three legal pillar-axis states using the model's authored orientation. */
    private static void addAxisVariants(
            JsonObject variants,
            String type,
            String model,
            int zRotation
    ) {
        variants.add("type=" + type + ",axis=x", variant(model, 90, 90));
        variants.add("type=" + type + ",axis=y", variant(model, 0, 0));
        variants.add("type=" + type + ",axis=z", variant(model, zRotation, 0));
    }

    private static JsonObject variant(
            String model,
            int x,
            int y
    ) {
        JsonObject json = new JsonObject();
        json.addProperty("model", model);
        if (x != 0) json.addProperty("x", x);
        if (y != 0) json.addProperty("y", y);
        return json;
    }

    /** Writes a blockstate and its corresponding inventory model through the datagen cache. */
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
        writes.add(DataProvider.saveStable(output, state, assets.resolve("blockstates/" + name + ".json")));
        writes.add(DataProvider.saveStable(output, item, assets.resolve("models/item/" + name + ".json")));
    }

    private static String modModel(String path) {
        return GothicAfflictions.MOD_ID + ":block/" + path;
    }

    private static String oakModel(int index) {
        return modModel("mega_tree/ancient_oak_log_" + index);
    }

    @Override
    public String getName() {
        return "Gothic Afflictions custom column models";
    }
}

package net.larchfen.gothicafflictions.config;

import java.util.List;

import net.larchfen.gothicafflictions.util.ModLogger;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Settings that apply to the whole game instance, stored in {@code config/gothicafflictions-common.toml}.
 * Gameplay balance lives in {@link ModServerConfig} so each world can tune it.
 */
public final class ModCommonConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.ConfigValue<List<? extends String>> VERBOSE_LOG_CATEGORIES;
    public static final ModConfigSpec.BooleanValue LOG_STARTUP_SUMMARY;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.comment("Diagnostic logging. Debug output is always written to logs/debug.log; these options mirror it to the console and latest.log.").translation(ModConfigTranslations.key("logging")).push("logging");

        VERBOSE_LOG_CATEGORIES = builder.comment("Log categories whose debug and trace messages are mirrored to the console and latest.log.", "Use \"all\" for every category. Categories: " + String.join(", ", ModLogger.categoryNames())).translation(ModConfigTranslations.key("verboseCategories")).defineListAllowEmpty("verboseCategories", List.of(), () -> "worldgen", ModCommonConfig::isCategoryName);

        LOG_STARTUP_SUMMARY = builder.comment("Log a summary of registered content and active settings once common setup finishes.").translation(ModConfigTranslations.key("startupSummary")).define("startupSummary", true);

        builder.pop();

        SPEC = builder.build();
    }

    private ModCommonConfig() {
    }

    /** Pushes the loaded values into the systems that use them. */
    public static void apply() {
        ModLogger.setVerboseCategories(List.copyOf(VERBOSE_LOG_CATEGORIES.get()));
    }

    private static boolean isCategoryName(Object value) {
        return value instanceof String name && ModLogger.isCategoryName(name);
    }
}

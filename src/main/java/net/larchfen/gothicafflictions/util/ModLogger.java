package net.larchfen.gothicafflictions.util;

import net.larchfen.gothicafflictions.GothicAfflictions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Routes mod diagnostics through Minecraft's existing SLF4J backend.
 * Category names share a namespace so Log4j can filter the entire mod or individual systems.
 */
public final class ModLogger {
    public static final Logger CORE = category("core");
    public static final Logger REGISTRY = category("registry");
    public static final Logger CLIENT = category("client");
    public static final Logger SERVER = category("server");
    public static final Logger CONFIG = category("config");
    public static final Logger DATAGEN = category("datagen");
    public static final Logger WORLDGEN = category("worldgen");
    public static final Logger BLOCK = category("block");
    public static final Logger ITEM = category("item");
    public static final Logger ENTITY = category("entity");
    public static final Logger EVENT = category("event");

    private ModLogger() {
    }

    private static Logger category(String name) {
        return LoggerFactory.getLogger(GothicAfflictions.MOD_ID + "." + name);
    }
}

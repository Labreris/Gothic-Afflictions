package net.larchfen.gothicafflictions.util;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

import net.larchfen.gothicafflictions.GothicAfflictions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Category logger for Gothic Afflictions, backed by Minecraft's SLF4J and Log4j setup.
 *
 * <p>Every category writes to its own logger named {@code gothicafflictions.<category>}, so Log4j can filter the whole
 * mod or a single system. Debug and trace output always reaches {@code debug.log}; categories listed in the
 * {@code logging.verboseCategories} config option are additionally mirrored to the console and {@code latest.log} at
 * INFO level with a {@code [debug]} or {@code [trace]} tag, so a single system can be investigated without lowering
 * the log level of the whole game.</p>
 */
public final class ModLogger {
    /** Name that enables verbose output for every category. */
    public static final String ALL_CATEGORIES = "all";

    private static final Map<String, ModLogger> CATEGORIES = new LinkedHashMap<>();
    private static final Set<String> WARNED_KEYS = ConcurrentHashMap.newKeySet();

    public static final ModLogger CORE = category("core");
    public static final ModLogger REGISTRY = category("registry");
    public static final ModLogger CLIENT = category("client");
    public static final ModLogger SERVER = category("server");
    public static final ModLogger CONFIG = category("config");
    public static final ModLogger DATAGEN = category("datagen");
    public static final ModLogger WORLDGEN = category("worldgen");
    public static final ModLogger BLOCK = category("block");
    public static final ModLogger ITEM = category("item");
    public static final ModLogger ENTITY = category("entity");
    public static final ModLogger EVENT = category("event");
    public static final ModLogger COMPAT = category("compat");

    private final String name;
    private final Logger logger;
    private volatile boolean verbose;

    private ModLogger(String name) {
        this.name = name;
        this.logger = LoggerFactory.getLogger(GothicAfflictions.MOD_ID + "." + name);
    }

    /** @return the names of every category, in declaration order */
    public static Collection<String> categoryNames() {
        return Collections.unmodifiableSet(CATEGORIES.keySet());
    }

    /** @return true if the name is a known category or {@link #ALL_CATEGORIES} */
    public static boolean isCategoryName(String name) {
        return ALL_CATEGORIES.equals(name) || CATEGORIES.containsKey(name);
    }

    /**
     * Selects which categories mirror their debug and trace output to the console.
     *
     * @param names category names; {@link #ALL_CATEGORIES} selects every category
     */
    public static void setVerboseCategories(Collection<String> names) {
        boolean all = names.contains(ALL_CATEGORIES);
        for (ModLogger category : CATEGORIES.values()) {
            category.verbose = all || names.contains(category.name);
        }
    }

    /** @return the category name, such as {@code worldgen} */
    public String name() {
        return name;
    }

    /** @return the underlying SLF4J logger, for APIs that need one */
    public Logger logger() {
        return logger;
    }

    /** @return true if this category mirrors debug output to the console */
    public boolean isVerbose() {
        return verbose;
    }

    /** @return true if a debug message from this category would be written anywhere */
    public boolean isDebugEnabled() {
        return verbose || logger.isDebugEnabled();
    }

    /** @return true if a trace message from this category would be written anywhere */
    public boolean isTraceEnabled() {
        return verbose || logger.isTraceEnabled();
    }

    public void error(String message, Object... arguments) {
        logger.error(message, arguments);
    }

    public void warn(String message, Object... arguments) {
        logger.warn(message, arguments);
    }

    /**
     * Logs a warning only the first time the key is seen in this game session, for problems that would otherwise
     * repeat every tick.
     *
     * @param key identifies the problem; shared across all categories
     */
    public void warnOnce(String key, String message, Object... arguments) {
        if (WARNED_KEYS.add(name + ":" + key)) {
            logger.warn(message, arguments);
        }
    }

    public void info(String message, Object... arguments) {
        logger.info(message, arguments);
    }

    public void debug(String message, Object... arguments) {
        if (verbose) {
            logger.info("[debug] " + message, arguments);
        } else {
            logger.debug(message, arguments);
        }
    }

    /** Builds the message only when debug output is enabled, for messages that are expensive to describe. */
    public void debug(Supplier<String> message) {
        if (isDebugEnabled()) {
            debug("{}", message.get());
        }
    }

    public void trace(String message, Object... arguments) {
        if (verbose) {
            logger.info("[trace] " + message, arguments);
        } else {
            logger.trace(message, arguments);
        }
    }

    /** Builds the message only when trace output is enabled, for messages that are expensive to describe. */
    public void trace(Supplier<String> message) {
        if (isTraceEnabled()) {
            trace("{}", message.get());
        }
    }

    /**
     * Measures a block of work and logs its duration at debug level when closed.
     *
     * <pre>{@code
     * try (var timer = ModLogger.WORLDGEN.time("surface rules")) {
     *     ...
     * }
     * }</pre>
     *
     * @param label what is being measured
     * @return a timer to close when the work is done
     */
    public Timer time(String label) {
        return new Timer(this, label, System.nanoTime());
    }

    private static ModLogger category(String name) {
        ModLogger category = new ModLogger(name);
        CATEGORIES.put(name, category);
        return category;
    }

    /** Logs the time between {@link ModLogger#time(String)} and {@link #close()}. */
    public record Timer(ModLogger category, String label, long startNanoseconds) implements AutoCloseable {
        @Override
        public void close() {
            if (category.isDebugEnabled()) {
                category.debug("{} took {} ms", label, String.format("%.2f", (System.nanoTime() - startNanoseconds) / 1_000_000.0D));
            }
        }
    }
}

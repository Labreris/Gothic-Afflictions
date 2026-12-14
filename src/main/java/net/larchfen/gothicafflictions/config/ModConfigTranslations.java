package net.larchfen.gothicafflictions.config;

import net.larchfen.gothicafflictions.GothicAfflictions;

/** Translation keys shown by the in-game configuration screen; the language provider fills them in. */
public final class ModConfigTranslations {
    public static final String PREFIX = GothicAfflictions.MOD_ID + ".configuration.";

    private ModConfigTranslations() {
    }

    /** @return the translation key for a configuration section or option name */
    public static String key(String name) {
        return PREFIX + name;
    }
}

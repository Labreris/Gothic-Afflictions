package net.larchfen.gothicafflictions.config;

import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Gameplay balance, stored per world in {@code serverconfig/gothicafflictions-server.toml} and synchronized to
 * connected clients. Copy the file into {@code defaultconfigs} to apply it to new worlds.
 */
public final class ModServerConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.IntValue HAMMER_RADIUS;

    public static final ModConfigSpec.DoubleValue SILVER_UNDEAD_DAMAGE_BONUS;
    public static final ModConfigSpec.DoubleValue SILVER_REBUKE_CHANCE_PER_PIECE;
    public static final ModConfigSpec.IntValue SILVER_REBUKE_WEAKNESS_TICKS;

    public static final ModConfigSpec.IntValue RITUAL_DAGGER_WITHER_TICKS;
    public static final ModConfigSpec.IntValue RITUAL_DAGGER_WITHER_AMPLIFIER;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.comment("Hammers mine a square around the targeted block.").translation(ModConfigTranslations.key("hammer")).push("hammer");
        HAMMER_RADIUS = builder.comment("Blocks mined on each side of the targeted block: 1 mines 3x3, 2 mines 5x5, 0 mines only the targeted block.").translation(ModConfigTranslations.key("radius")).defineInRange("radius", 1, 0, 3);
        builder.pop();

        builder.comment("Silver weapons and armor against undead mobs.").translation(ModConfigTranslations.key("silver")).push("silver");
        SILVER_UNDEAD_DAMAGE_BONUS = builder.comment("Extra damage silver weapons deal to undead mobs.").translation(ModConfigTranslations.key("undeadDamageBonus")).defineInRange("undeadDamageBonus", 3.0D, 0.0D, 100.0D);
        SILVER_REBUKE_CHANCE_PER_PIECE = builder.comment("Chance, per equipped silver armor piece, that an undead attacker is rebuked (weakened) after hitting the wearer.").translation(ModConfigTranslations.key("rebukeChancePerPiece")).defineInRange("rebukeChancePerPiece", 0.2D, 0.0D, 1.0D);
        SILVER_REBUKE_WEAKNESS_TICKS = builder.comment("Duration of the Weakness a rebuke applies, in ticks (20 ticks = 1 second).").translation(ModConfigTranslations.key("rebukeWeaknessTicks")).defineInRange("rebukeWeaknessTicks", 80, 0, 72000);
        builder.pop();

        builder.comment("The ritual dagger withers whatever it strikes.").translation(ModConfigTranslations.key("ritualDagger")).push("ritualDagger");
        RITUAL_DAGGER_WITHER_TICKS = builder.comment("Duration of the Wither effect, in ticks. 0 disables it.").translation(ModConfigTranslations.key("witherTicks")).defineInRange("witherTicks", 40, 0, 72000);
        RITUAL_DAGGER_WITHER_AMPLIFIER = builder.comment("Wither amplifier: 0 is Wither I, 4 is Wither V.").translation(ModConfigTranslations.key("witherAmplifier")).defineInRange("witherAmplifier", 4, 0, 9);
        builder.pop();

        SPEC = builder.build();
    }

    private ModServerConfig() {
    }
}

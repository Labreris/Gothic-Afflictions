package net.larchfen.gothicafflictions.datagen;

import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.common.data.SoundDefinitionsProvider;

public final class ModSoundDefinitionsProvider
        extends SoundDefinitionsProvider {

    private static final String MOD_ID = GothicAfflictions.MOD_ID;

    public ModSoundDefinitionsProvider(
            PackOutput output,
            ExistingFileHelper existingFileHelper
    ) {
        super(output, MOD_ID, existingFileHelper);
    }

    @Override
    public void registerSounds() {
        ModLogger.DATAGEN.debug("Generating sound definitions");

        registerSilverArmorSounds();
    }

    private void registerSilverArmorSounds() {
        add(
                location("silver_armor_rebuke"),
                definition()
                        .subtitle(
                                "sounds." + MOD_ID + ".silver_armor_rebuke"
                        )
                        .with(
                                sound(location("silver_armor_rebuke1")),
                                sound(location("silver_armor_rebuke2")),
                                sound(location("silver_armor_rebuke3"))
                        )
        );
    }

    private static ResourceLocation location(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
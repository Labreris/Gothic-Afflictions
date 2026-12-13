package net.larchfen.gothicafflictions.datagen;

import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = GothicAfflictions.MOD_ID)
public final class DataGenerators {

    private DataGenerators() {
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        ModLogger.DATAGEN.info("Configuring data generation: server={}, client={}", event.includeServer(), event.includeClient());

        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();

        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        if (event.includeServer()) {
            registerServerProviders(generator, output, lookupProvider, existingFileHelper);
        }

        if (event.includeClient()) {
            registerClientProviders(generator, output, existingFileHelper);
        }

        ModLogger.DATAGEN.debug("Data provider configuration complete");
    }

    private static void registerServerProviders(
            DataGenerator generator,
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> lookupProvider,
            ExistingFileHelper existingFileHelper
    ) {
        generator.addProvider(true, new LootTableProvider(
                output,
                Set.of(),
                List.of(
                        new LootTableProvider.SubProviderEntry(
                                ModBlockLootTableProvider::new,
                                LootContextParamSets.BLOCK
                        )
                ),
                lookupProvider
        ));

        generator.addProvider(true, new ModRecipeProvider(output, lookupProvider));

        BlockTagsProvider blockTagsProvider = new ModBlockTagProvider(output, lookupProvider, existingFileHelper);

        generator.addProvider(true, blockTagsProvider);
        generator.addProvider(true, new ModItemTagProvider(output, lookupProvider, blockTagsProvider.contentsGetter(), existingFileHelper));
        generator.addProvider(true, new ModDataMapProvider(output, lookupProvider));
        generator.addProvider(true, new ModDatapackProvider(output, lookupProvider));
        generator.addProvider(true, new ModStructureDataProvider(output));
    }

    private static void registerClientProviders(
            DataGenerator generator,
            PackOutput output,
            ExistingFileHelper existingFileHelper
    ) {
        generator.addProvider(true, new ModBlockStateProvider(output, existingFileHelper));
        generator.addProvider(true, new ModItemModelProvider(output, existingFileHelper));
        generator.addProvider(true, new ModCustomModelProvider(output));
        generator.addProvider(true, new ModLanguageProvider(output));
        generator.addProvider(true, new ModSoundDefinitionsProvider(output, existingFileHelper));
    }
}
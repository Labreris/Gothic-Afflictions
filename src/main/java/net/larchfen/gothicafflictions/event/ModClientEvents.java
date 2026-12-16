package net.larchfen.gothicafflictions.event;

import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.block.ModBlocks;
import net.larchfen.gothicafflictions.entity.ModEntities;
import net.larchfen.gothicafflictions.entity.client.WerewolfModel;
import net.larchfen.gothicafflictions.entity.client.WerewolfRenderer;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.larchfen.gothicafflictions.worldgen.biome.ModBiomes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/** Client-only handlers; renderer and model classes are not loaded on dedicated servers. */
@EventBusSubscriber(modid = GothicAfflictions.MOD_ID, value = Dist.CLIENT)
public final class ModClientEvents {

    private static final int NO_TINT = -1;

    private ModClientEvents() {
    }

    @SubscribeEvent
    public static void onClientSetup(@NotNull FMLClientSetupEvent event) {
        ModLogger.CLIENT.info("Client setup event received");
    }

    @SubscribeEvent
    public static void registerRenderers(
            @NotNull EntityRenderersEvent.RegisterRenderers event
    ) {
        event.registerEntityRenderer(
                ModEntities.WEREWOLF.get(),
                WerewolfRenderer::new
        );

        ModLogger.CLIENT.debug("Registered werewolf renderer");
    }

    @SubscribeEvent
    public static void registerLayers(
            @NotNull EntityRenderersEvent.RegisterLayerDefinitions event
    ) {
        event.registerLayerDefinition(
                WerewolfModel.LAYER_LOCATION,
                WerewolfModel::createBodyLayer
        );

        ModLogger.CLIENT.debug("Registered werewolf model layer");
    }

    @SubscribeEvent
    public static void registerBlockColors(
            @NotNull RegisterColorHandlersEvent.Block event
    ) {
        event.register(
                ModClientEvents::getGrassyPeatColor,
                ModBlocks.GRASSY_PEAT.get()
        );

        event.register(
                ModClientEvents::getAquaticPlantColor,
                Blocks.KELP,
                Blocks.KELP_PLANT,
                Blocks.SEAGRASS,
                Blocks.TALL_SEAGRASS
        );

        ModLogger.CLIENT.debug("Registered grassy peat block tint");
        ModLogger.CLIENT.debug("Registered aquatic vegetation block tints");
    }

    @SubscribeEvent
    public static void registerItemColors(
            @NotNull RegisterColorHandlersEvent.Item event
    ) {
        event.register(
                (stack, tintIndex) -> tintIndex == 0
                        ? GrassColor.get(0.5D, 1.0D)
                        : NO_TINT,
                ModBlocks.GRASSY_PEAT.get()
        );

        ModLogger.CLIENT.debug("Registered grassy peat item tint");
    }

    private static int getGrassyPeatColor(
            @NotNull BlockState state,
            @Nullable BlockAndTintGetter level,
            @Nullable BlockPos pos,
            int tintIndex
    ) {
        if (tintIndex != 0) {
            return NO_TINT;
        }

        return level != null && pos != null
                ? BiomeColors.getAverageGrassColor(level, pos)
                : GrassColor.get(0.5D, 1.0D);
    }

    private static int getAquaticPlantColor(
            @NotNull BlockState state,
            @Nullable BlockAndTintGetter level,
            @Nullable BlockPos pos,
            int tintIndex
    ) {
        if (tintIndex != 0 || level == null || pos == null) {
            return NO_TINT;
        }

        ClientLevel clientLevel = Minecraft.getInstance().level;

        if (clientLevel == null || !clientLevel.getBiome(pos).is(ModBiomes.DUSKLANDS)) {
            return NO_TINT;
        }

        return BiomeColors.getAverageGrassColor(level, pos);
    }
}

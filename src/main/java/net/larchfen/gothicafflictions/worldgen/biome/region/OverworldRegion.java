package net.larchfen.gothicafflictions.worldgen.biome.region;

import com.mojang.datafixers.util.Pair;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.larchfen.gothicafflictions.worldgen.biome.ModBiomes;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import terrablender.api.Region;
import terrablender.api.RegionType;
import terrablender.api.VanillaParameterOverlayBuilder;

import java.util.function.Consumer;

import static terrablender.api.ParameterUtils.*;

public class OverworldRegion extends Region
{
    public OverworldRegion(ResourceLocation name, int weight)
    {
        super(name, RegionType.OVERWORLD, weight);
    }

    @Override
    public void addBiomes(
            Registry<Biome> registry,
            Consumer<Pair<Climate.ParameterPoint,
                    ResourceKey<Biome>>> mapper
    ) {
        VanillaParameterOverlayBuilder builder = new VanillaParameterOverlayBuilder();
        // Overlay the Dusklands climate range on vanilla biome parameters.
        new ParameterPointListBuilder()
                .temperature(Temperature.span(Temperature.ICY, Temperature.FROZEN))
                .humidity(Humidity.span(Humidity.NEUTRAL, Humidity.WET))
                .continentalness(Continentalness.span(Continentalness.MID_INLAND, Continentalness.FAR_INLAND))
                .erosion(Erosion.EROSION_6)
                .depth(Depth.SURFACE)
                .weirdness(Weirdness.VALLEY)
                .offset(0f)
                .build().forEach(parameterPoint -> builder.add(parameterPoint, ModBiomes.DUSKLANDS));

        builder.build().forEach(mapper);
        ModLogger.WORLDGEN.debug("Applied Dusklands biome parameter overlay");
    }
}

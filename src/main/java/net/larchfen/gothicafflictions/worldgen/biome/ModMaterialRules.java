package net.larchfen.gothicafflictions.worldgen.biome;

import net.larchfen.gothicafflictions.block.ModBlocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.VerticalAnchor;

public class ModMaterialRules {

    private static final SurfaceRules.RuleSource DIRT = makeStateRule(Blocks.DIRT);
    private static final SurfaceRules.RuleSource GRASS_BLOCK = makeStateRule(Blocks.GRASS_BLOCK);
    private static final SurfaceRules.RuleSource MUD = makeStateRule(Blocks.MUD);
    private static final SurfaceRules.RuleSource MOSS = makeStateRule(Blocks.MOSS_BLOCK);
    private static final SurfaceRules.RuleSource STONE = makeStateRule(Blocks.STONE);
    private static final SurfaceRules.RuleSource BOG_MOSS = makeStateRule(ModBlocks.BOG_MOSS_BLOCK.get());

    public static SurfaceRules.RuleSource makeRules()
    {
        SurfaceRules.ConditionSource isAtOrAboveWaterLevel = SurfaceRules.waterBlockCheck(-1, 0);

        SurfaceRules.ConditionSource isSemiHighUp = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(73), 0);

        SurfaceRules.ConditionSource isAtWaterLevel = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(60), 0);
        SurfaceRules.ConditionSource isSlightlyAboveWaterLevel = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(64), 0);
        SurfaceRules.ConditionSource isFarAboveWaterLevel = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(65), 0);

        SurfaceRules.RuleSource grassSurface = SurfaceRules.sequence(SurfaceRules.ifTrue(isAtOrAboveWaterLevel, GRASS_BLOCK), DIRT);

        SurfaceRules.RuleSource mudSurface = SurfaceRules.sequence(SurfaceRules.ifTrue(isAtOrAboveWaterLevel, SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, MUD)),
                SurfaceRules.ifTrue(SurfaceRules.DEEP_UNDER_FLOOR, MUD));

        SurfaceRules.RuleSource mossyStoneSurface = SurfaceRules.sequence(SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, MOSS), STONE);

        // isAtOrAboveWaterLevel, SurfaceRules.ifTrue(

        SurfaceRules.RuleSource peatSurface = SurfaceRules.sequence(SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, BOG_MOSS), MUD);

        // SurfaceRules.ifTrue(SurfaceRules.DEEP_UNDER_FLOOR, MUD)

        return SurfaceRules.sequence(
                SurfaceRules.ifTrue(isFarAboveWaterLevel, grassSurface), SurfaceRules.ifTrue(isSlightlyAboveWaterLevel, mossyStoneSurface), SurfaceRules.ifTrue(isAtWaterLevel, peatSurface),
                SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.DUSKLANDS), SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, grassSurface))
        /*
        return SurfaceRules.sequence(
                SurfaceRules.ifTrue(isSemiHighUp, mossyStoneSurface), SurfaceRules.ifTrue(isAtWaterLevel, peatSurface), SurfaceRules.ifTrue(isOneAboveWaterLevel, mossyStoneSurface), SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.DUSKLANDS),

                    // Default to a grass and dirt surface
                    SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, grassSurface))

         */
        );
    }

    private static SurfaceRules.RuleSource makeStateRule(Block block)
    {
        return SurfaceRules.state(block.defaultBlockState());
    }
}
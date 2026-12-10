package net.larchfen.gothicafflictions.worldgen.biome;

import net.larchfen.gothicafflictions.block.ModBlocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.VerticalAnchor;

public class ModMaterialRules {

    private static final SurfaceRules.RuleSource DIRT = makeStateRule(ModBlocks.PEAT_DIRT.get());
    private static final SurfaceRules.RuleSource GRASS_BLOCK = makeStateRule(ModBlocks.GRASSY_PEAT.get());
    private static final SurfaceRules.RuleSource MUD = makeStateRule(Blocks.MUD);
    private static final SurfaceRules.RuleSource MOSS = makeStateRule(Blocks.MOSS_BLOCK);
    private static final SurfaceRules.RuleSource STONE = makeStateRule(Blocks.STONE);
    private static final SurfaceRules.RuleSource BOG_MOSS = makeStateRule(ModBlocks.BOG_MOSS_BLOCK.get());

    public static SurfaceRules.RuleSource makeRules()
    {
        SurfaceRules.ConditionSource isAtOrAboveWaterLevel = SurfaceRules.waterBlockCheck(-1, 0);

        SurfaceRules.ConditionSource isSemiHighUp = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(73), 0);

        SurfaceRules.ConditionSource isBelowWaterLevel = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(56), 0);
        SurfaceRules.ConditionSource isAtWaterLevel = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(62), 0);
        SurfaceRules.ConditionSource isSlightlyAboveWaterLevel = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(63), 0);
        SurfaceRules.ConditionSource isFarAboveWaterLevel = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(64), 0);

        SurfaceRules.RuleSource grassSurface = SurfaceRules.sequence(SurfaceRules.ifTrue(isAtWaterLevel, SurfaceRules.sequence(SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, GRASS_BLOCK), SurfaceRules.ifTrue(SurfaceRules.DEEP_UNDER_FLOOR, DIRT))), SurfaceRules.ifTrue(SurfaceRules.not(isAtWaterLevel), STONE), DIRT);

        SurfaceRules.RuleSource mudSurface = SurfaceRules.sequence(SurfaceRules.ifTrue(isBelowWaterLevel, SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, MUD)),
                SurfaceRules.ifTrue(SurfaceRules.DEEP_UNDER_FLOOR, MUD));

        SurfaceRules.RuleSource mossyStoneSurface = SurfaceRules.sequence(SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, MOSS), STONE);

        SurfaceRules.RuleSource peatSurface = SurfaceRules.sequence(SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, BOG_MOSS), MUD);

        // The actual worldgen sequence of rules
        return SurfaceRules.sequence(

                SurfaceRules.ifTrue(SurfaceRules.yBlockCheck(
                                VerticalAnchor.absolute(62),
                                0
                        ),

                        SurfaceRules.ifTrue(
                                SurfaceRules.not(
                                        SurfaceRules.yBlockCheck(
                                                VerticalAnchor.absolute(63),
                                                0
                                        )
                                ),

                                SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, SurfaceRules.ifTrue(
                                        SurfaceRules.noiseCondition(
                                                Noises.SWAMP,
                                                0.0D,
                                                Double.MAX_VALUE
                                        ),

                                        SurfaceRules.state(
                                                Blocks.WATER.defaultBlockState()
                                        ))
                                )
                        )
                ),

                SurfaceRules.ifTrue(isFarAboveWaterLevel, grassSurface),
                //SurfaceRules.ifTrue(isSlightlyAboveWaterLevel, mossyStoneSurface),
                SurfaceRules.ifTrue(isAtWaterLevel, peatSurface), SurfaceRules.ifTrue(isBelowWaterLevel, mudSurface),
                SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.DUSKLANDS), SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, grassSurface))


        );
    }

    private static SurfaceRules.RuleSource makeStateRule(Block block)
    {
        return SurfaceRules.state(block.defaultBlockState());
    }
}
package net.larchfen.gothicafflictions.worldgen.biome;

import net.larchfen.gothicafflictions.block.ModBlocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.VerticalAnchor;

public class ModMaterialRules {

    private static final SurfaceRules.RuleSource GRASS = makeStateRule(Blocks.GRASS_BLOCK);
    private static final SurfaceRules.RuleSource DIRT = makeStateRule(Blocks.DIRT);
    private static final SurfaceRules.RuleSource PEAT_DIRT = makeStateRule(ModBlocks.PEAT.get());
    private static final SurfaceRules.RuleSource GRASSY_PEAT = makeStateRule(ModBlocks.GRASSY_PEAT.get());
    private static final SurfaceRules.RuleSource MUD = makeStateRule(Blocks.MUD);
    private static final SurfaceRules.RuleSource MOSS = makeStateRule(Blocks.MOSS_BLOCK);
    private static final SurfaceRules.RuleSource STONE = makeStateRule(Blocks.STONE);
    private static final SurfaceRules.RuleSource BOG_MOSS = makeStateRule(ModBlocks.BOG_MOSS_BLOCK.get());

    public static SurfaceRules.RuleSource makeRules()
    {
        SurfaceRules.ConditionSource isAtOrAboveWaterLevel = SurfaceRules.waterBlockCheck(-1, 0);

        SurfaceRules.ConditionSource isSemiHighUp = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(73), 0);

        SurfaceRules.ConditionSource isFarBelowWaterLevel = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(54), 0);
        SurfaceRules.ConditionSource isBelowWaterLevel = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(56), 0);
        SurfaceRules.ConditionSource isAtWaterLevel = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(62), 0);
        SurfaceRules.ConditionSource isSlightlyAboveWaterLevel = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(63), 0);
        SurfaceRules.ConditionSource isFarAboveWaterLevel = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(64), 0);
        SurfaceRules.ConditionSource isSuperFarAboveWaterLevel = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(68), 0);

        SurfaceRules.RuleSource grassSurface = SurfaceRules.sequence(SurfaceRules.ifTrue(isAtWaterLevel, SurfaceRules.sequence(SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, GRASS), SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, DIRT))), SurfaceRules.ifTrue(SurfaceRules.not(isAtWaterLevel), STONE), STONE);
        SurfaceRules.RuleSource grassyPeatSurface = SurfaceRules.sequence(SurfaceRules.ifTrue(isAtWaterLevel, SurfaceRules.sequence(SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, GRASSY_PEAT), SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, PEAT_DIRT))), SurfaceRules.ifTrue(SurfaceRules.not(isAtWaterLevel), STONE), STONE);

        SurfaceRules.RuleSource drySurface = SurfaceRules.sequence(SurfaceRules.ifTrue(isBelowWaterLevel, SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, STONE)),
                SurfaceRules.ifTrue(isSuperFarAboveWaterLevel, SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, MOSS)), STONE);

        SurfaceRules.RuleSource mudLayer = SurfaceRules.sequence(SurfaceRules.ifTrue(isFarBelowWaterLevel, SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, MUD)),
                SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, MUD));

        SurfaceRules.RuleSource peatLayer = SurfaceRules.sequence(SurfaceRules.ifTrue(isBelowWaterLevel, SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, PEAT_DIRT)),
                SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, PEAT_DIRT));

        SurfaceRules.RuleSource mossyStoneSurface = SurfaceRules.sequence(SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, MOSS), STONE);

        SurfaceRules.RuleSource bogMossSurface = SurfaceRules.sequence(SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, BOG_MOSS), SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, PEAT_DIRT));

        // The actual worldgen sequence of rules
        return SurfaceRules.sequence(

                // ADDS WATER NOISE TO THE WATER LEVEL LAYER OF BOG MOSS
                SurfaceRules.ifTrue(SurfaceRules.yBlockCheck(
                                VerticalAnchor.absolute(62),
                                0),

                        SurfaceRules.ifTrue(
                                SurfaceRules.not(
                                        SurfaceRules.yBlockCheck(
                                                VerticalAnchor.absolute(63),
                                                0)),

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

                // ADDS BOG MOSS NOISE TO THE TWO TRANSITIONING LAYERS BETWEEN BOG MOSS AND GRASSY PEAT (1/2)
                SurfaceRules.ifTrue(SurfaceRules.yBlockCheck(
                                VerticalAnchor.absolute(64),
                                0),
                        SurfaceRules.ifTrue(
                                SurfaceRules.not(
                                        SurfaceRules.yBlockCheck(
                                                VerticalAnchor.absolute(65),
                                                0)),

                                SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, SurfaceRules.ifTrue(
                                        SurfaceRules.noiseCondition(
                                                Noises.SWAMP,
                                                0.0D,
                                                Double.MAX_VALUE
                                        ),

                                        SurfaceRules.state(
                                                ModBlocks.BOG_MOSS_BLOCK.get().defaultBlockState()
                                        ))
                                )
                        )
                ),

                // ADDS BOG MOSS NOISE TO THE TWO TRANSITIONING LAYERS BETWEEN BOG MOSS AND GRASSY PEAT (2/2)
                SurfaceRules.ifTrue(SurfaceRules.yBlockCheck(
                                VerticalAnchor.absolute(65),
                                0),

                        SurfaceRules.ifTrue(
                                SurfaceRules.not(
                                        SurfaceRules.yBlockCheck(
                                                VerticalAnchor.absolute(66),
                                                0)),

                                SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, SurfaceRules.ifTrue(
                                        SurfaceRules.noiseCondition(
                                                Noises.SWAMP,
                                                0.0D,
                                                Double.MAX_VALUE
                                        ),

                                        SurfaceRules.state(
                                                ModBlocks.BOG_MOSS_BLOCK.get().defaultBlockState()
                                        ))
                                )
                        )
                ),

                //Generates grassy peat with peat under on parts that are far over water level.
                SurfaceRules.ifTrue(isFarAboveWaterLevel, grassyPeatSurface),
                //Generates a bog moss layer at water level on the surface
                SurfaceRules.ifTrue(isAtWaterLevel, bogMossSurface),
                    //Adds peat to the parts under water Y level
                    SurfaceRules.ifTrue(isBelowWaterLevel, peatLayer),
                        //Adds a layer of mud to parts that are far below water Y level and are also on the surface
                        SurfaceRules.ifTrue(isFarBelowWaterLevel, mudLayer),
                            //Defaults to grassy peat with peat dirt under
                            SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.DUSKLANDS), grassyPeatSurface)


        );
    }

    private static SurfaceRules.RuleSource makeStateRule(Block block)
    {
        return SurfaceRules.state(block.defaultBlockState());
    }
}
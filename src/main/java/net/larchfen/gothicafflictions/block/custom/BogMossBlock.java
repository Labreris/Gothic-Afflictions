package net.larchfen.gothicafflictions.block.custom;

import com.mojang.serialization.MapCodec;
import net.larchfen.gothicafflictions.util.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.AzaleaBlock;
import net.minecraft.world.level.block.MossBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.VegetationPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.util.TriState;

import java.util.List;

public class BogMossBlock extends MossBlock {

    public static final MapCodec<MossBlock> CODEC = simpleCodec(BogMossBlock::new);

    public BogMossBlock(Properties properties) {
        super(properties);
    }

    @Override
    public MapCodec<MossBlock> codec() {
        return CODEC;
    }

    private static boolean isSupportedPlant(BlockState plant) {
        return plant.is(ModTags.Blocks.PEAT_PLANTS)
                && ! plant.is(BlockTags.SAPLINGS)
                && ! (plant.getBlock() instanceof SaplingBlock)
                && ! (plant.getBlock() instanceof AzaleaBlock);
    }

    @Override
    public TriState canSustainPlant(
            BlockState state,
            BlockGetter level,
            BlockPos soilPosition,
            Direction facing,
            BlockState plant
    ) {
        return facing == Direction.UP && isSupportedPlant(plant)
                ? TriState.TRUE : TriState.FALSE;
    }

    @Override
    public void performBonemeal(
            ServerLevel level,
            RandomSource random,
            BlockPos pos,
            BlockState state
    ) {
        List<BlockState> plants = BuiltInRegistries.BLOCK
                .getTag(ModTags.Blocks.PEAT_PLANTS)
                .map(tag -> tag.stream()
                        .map(Holder::value)
                        .map(block -> block.defaultBlockState())
                        .filter(BogMossBlock::isSupportedPlant)
                        .toList())
                .orElse(List.of());

        ConfiguredFeature<?, ?> vegetation;

        if (plants.isEmpty()) {
            vegetation = new ConfiguredFeature<>(
                    Feature.NO_OP,
                    NoneFeatureConfiguration.INSTANCE
            );
        } else {
            var weights = SimpleWeightedRandomList.<BlockState>builder();

            plants.forEach(plant -> weights.add(plant, 1));

            vegetation = new ConfiguredFeature<>(
                    Feature.SIMPLE_BLOCK,
                    new SimpleBlockConfiguration(
                            new WeightedStateProvider(weights)
                    )
            );
        }

        var vegetationFeature = new PlacedFeature(
                Holder.direct(vegetation),
                List.of()
        );

        var configuration = new VegetationPatchConfiguration(
                BlockTags.MOSS_REPLACEABLE,
                BlockStateProvider.simple(this),
                Holder.direct(vegetationFeature),
                CaveSurface.FLOOR,
                ConstantInt.of(1),
                0.0F,
                5,
                0.6F,
                UniformInt.of(1, 2),
                0.75F
        );

        Feature.VEGETATION_PATCH.place(
                configuration,
                level,
                level.getChunkSource().getGenerator(),
                random,
                pos.above()
        );
    }
}

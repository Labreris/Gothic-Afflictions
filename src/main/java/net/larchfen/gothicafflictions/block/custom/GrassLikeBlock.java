package net.larchfen.gothicafflictions.block.custom;

import java.util.function.BiConsumer;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.GrassBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;

public class GrassLikeBlock extends GrassBlock {

    private final Block dirtBlock;

    public GrassLikeBlock(Properties properties, Block dirtBlock) {
        super(properties);
        this.dirtBlock = dirtBlock;
    }

    // Controls what happens when a tree grows on this block
    @Override
    public boolean onTreeGrow(
            BlockState state,
            LevelReader level,
            BiConsumer<BlockPos, BlockState> placeFunction,
            RandomSource randomSource,
            BlockPos pos,
            TreeConfiguration config
    ) {
        placeFunction.accept(pos, dirtBlock.defaultBlockState());
        return true;
    }

    // Controls what happens when the block loses light
    @Override
    protected void randomTick(
            BlockState state,
            ServerLevel level,
            BlockPos pos,
            RandomSource random
    ) {
        int light = level.getMaxLocalRawBrightness(pos.above());

        if (light < 4 &&
                level.getBlockState(pos.above()).getLightBlock(level, pos.above()) > 2) {

            level.setBlockAndUpdate(pos, dirtBlock.defaultBlockState());
        }
    }
}
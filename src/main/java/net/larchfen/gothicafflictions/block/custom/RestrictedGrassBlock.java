package net.larchfen.gothicafflictions.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.GrassBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.util.TriState;

/**
 * A grass block with a datapack-controlled plant allowlist instead of
 * unrestricted vanilla dirt compatibility.
 */
public class RestrictedGrassBlock extends GrassBlock {
    private final TagKey<Block> supportedPlants;

    public RestrictedGrassBlock(Properties properties, TagKey<Block> supportedPlants) {
        super(properties);
        this.supportedPlants = supportedPlants;
    }

    /**
     * Overrides the normal survival decision for plants that consult the
     * NeoForge soil hook. Only tagged plants on the upper face are allowed.
     * The tag is queried on each call so datapack reloads can change it.
     *
     * @param state the soil block state
     * @param level the block access
     * @param soilPosition the position of this soil block
     * @param facing the direction from the soil toward the plant
     * @param plant the plant checking its survival conditions
     * @return an explicit allow or deny decision, never the vanilla fallback
     */
    @Override
    public TriState canSustainPlant(
            BlockState state,
            BlockGetter level,
            BlockPos soilPosition,
            Direction facing,
            BlockState plant
    ) {
        return facing == Direction.UP && plant.is(supportedPlants) ? TriState.TRUE : TriState.FALSE;
    }
}

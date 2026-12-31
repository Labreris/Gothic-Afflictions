package net.larchfen.gothicafflictions.datagen;

import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.block.ModBlocks;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.larchfen.gothicafflictions.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, GothicAfflictions.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        ModLogger.DATAGEN.debug("Generating block tags");
        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.HEARTWOOD_LOG.get())
                .add(ModBlocks.HEARTWOOD_WOOD.get())
                .add(ModBlocks.HEARTWOOD_PLANKS.get())
                .add(ModBlocks.HEARTWOOD_STAIRS.get())
                .add(ModBlocks.HEARTWOOD_SLAB.get())
                .add(ModBlocks.HEARTWOOD_DOOR.get())
                .add(ModBlocks.HEARTWOOD_TRAPDOOR.get())
                .add(ModBlocks.HEARTWOOD_FENCE_GATE.get())
                .add(ModBlocks.HEARTWOOD_FENCE.get())
                .add(ModBlocks.HEARTWOOD_PRESSURE_PLATE.get())
                .add(ModBlocks.HEARTWOOD_BUTTON.get())

                .add(ModBlocks.DUSKWOOD_LOG.get())
                .add(ModBlocks.STRIPPED_DUSKWOOD_LOG.get())
                .add(ModBlocks.DUSKWOOD_WOOD.get())
                .add(ModBlocks.STRIPPED_DUSKWOOD_WOOD.get())
                .add(ModBlocks.DUSKWOOD_PLANKS.get())
                .add(ModBlocks.DUSKWOOD_STAIRS.get())
                .add(ModBlocks.DUSKWOOD_SLAB.get())
                .add(ModBlocks.DUSKWOOD_DOOR.get())
                .add(ModBlocks.DUSKWOOD_TRAPDOOR.get())
                .add(ModBlocks.DUSKWOOD_FENCE_GATE.get())
                .add(ModBlocks.DUSKWOOD_FENCE.get())
                .add(ModBlocks.DUSKWOOD_PRESSURE_PLATE.get())
                .add(ModBlocks.DUSKWOOD_BUTTON.get())

                .add(ModBlocks.ANCIENT_OAK_LOG.get())
                .add(ModBlocks.ANCIENT_OAK_LOG_2.get())
                .add(ModBlocks.ANCIENT_OAK_LOG_3.get())
                .add(ModBlocks.ANCIENT_OAK_LOG_4.get())
                .add(ModBlocks.ANCIENT_OAK_LOG_5.get())
                .add(ModBlocks.ANCIENT_OAK_LOG_6.get())
                .add(ModBlocks.ANCIENT_OAK_LOG_7.get())
                .add(ModBlocks.ANCIENT_OAK_LOG_8.get());

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.CHISELED_POLISHED_HEMATITE.get())
                .add(ModBlocks.HEMATITE_PILLAR.get())
                .add(ModBlocks.HEMATITE_ORE.get())
                .add(ModBlocks.DEEPSLATE_HEMATITE_ORE.get())
                .add(ModBlocks.POLISHED_HEMATITE.get())
                .add(ModBlocks.HEMATITE_BRICKS.get())
                .add(ModBlocks.HEMATITE_BRICK_STAIRS.get())
                .add(ModBlocks.HEMATITE_BRICK_SLAB.get())
                .add(ModBlocks.HEMATITE_BRICK_WALL.get())
                .add(ModBlocks.TALCUM_BLOCK.get())
                .add(ModBlocks.TALCUM_ORE.get())
                .add(ModBlocks.CALCITE_TALCUM_ORE.get())
                .add(ModBlocks.SANGUINITE_BLOCK.get())
                .add(ModBlocks.SILVER_ORE.get())
                .add(ModBlocks.DEEPSLATE_SILVER_ORE.get())
                .add(ModBlocks.END_SILVER_ORE.get())
                .add(ModBlocks.RAW_SILVER_BLOCK.get())
                .add(ModBlocks.SILVER_BLOCK.get());

        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(ModBlocks.BOG_MOSS_BLOCK.get());

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.CHISELED_POLISHED_HEMATITE.get())
                .add(ModBlocks.HEMATITE_PILLAR.get())
                .add(ModBlocks.HEMATITE_ORE.get())
                .add(ModBlocks.DEEPSLATE_HEMATITE_ORE.get())
                .add(ModBlocks.POLISHED_HEMATITE.get())
                .add(ModBlocks.HEMATITE_BRICKS.get())
                .add(ModBlocks.HEMATITE_BRICK_STAIRS.get())
                .add(ModBlocks.HEMATITE_BRICK_SLAB.get())
                .add(ModBlocks.HEMATITE_BRICK_WALL.get());


        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.SANGUINITE_BLOCK.get())
                .add(ModBlocks.SILVER_ORE.get())
                .add(ModBlocks.DEEPSLATE_SILVER_ORE.get())
                .add(ModBlocks.END_SILVER_ORE.get())
                .add(ModBlocks.RAW_SILVER_BLOCK.get())
                .add(ModBlocks.SILVER_BLOCK.get())
                .add(ModBlocks.SILVER_BRICKS.get());

        tag(ModTags.Blocks.NEEDS_SILVER_TOOL)
                .addTag(BlockTags.NEEDS_IRON_TOOL);

        tag(ModTags.Blocks.INCORRECT_FOR_SILVER_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_IRON_TOOL)
                .remove(ModTags.Blocks.NEEDS_SILVER_TOOL);

        tag(BlockTags.WALLS)
                .add(ModBlocks.POLISHED_HEMATITE_WALL.get())
                .add(ModBlocks.HEMATITE_BRICK_WALL.get());

        tag(BlockTags.FENCES)
                .add(ModBlocks.HEARTWOOD_FENCE.get());
        tag(BlockTags.WOODEN_FENCES)
                .add(ModBlocks.HEARTWOOD_FENCE.get())
                .add(ModBlocks.DUSKWOOD_FENCE.get());

        tag(BlockTags.FENCE_GATES)
                .add(ModBlocks.HEARTWOOD_FENCE_GATE.get())
                .add(ModBlocks.DUSKWOOD_FENCE_GATE.get());

        tag(BlockTags.WOODEN_BUTTONS)
                .add(ModBlocks.HEARTWOOD_BUTTON.get())
                .add(ModBlocks.DUSKWOOD_BUTTON.get());

        tag(BlockTags.WOODEN_PRESSURE_PLATES)
                .add(ModBlocks.HEARTWOOD_PRESSURE_PLATE.get())
                .add(ModBlocks.DUSKWOOD_PRESSURE_PLATE.get());


        tag(BlockTags.WOODEN_STAIRS)
                .add(ModBlocks.HEARTWOOD_STAIRS.get())
                .add(ModBlocks.DUSKWOOD_STAIRS.get());

        tag(BlockTags.WOODEN_SLABS)
                .add(ModBlocks.HEARTWOOD_SLAB.get())
                .add(ModBlocks.DUSKWOOD_SLAB.get());



        tag(BlockTags.PLANKS)
                .add(ModBlocks.HEARTWOOD_PLANKS.get())
                .add(ModBlocks.DUSKWOOD_PLANKS.get());

        tag(BlockTags.LOGS_THAT_BURN)
                .add(ModBlocks.DUSKWOOD_LOG.get())
                .add(ModBlocks.STRIPPED_DUSKWOOD_LOG.get())
                .add(ModBlocks.DUSKWOOD_WOOD.get())
                .add(ModBlocks.STRIPPED_DUSKWOOD_WOOD.get())
                .add(ModBlocks.HEARTWOOD_LOG.get())
                .add(ModBlocks.HEARTWOOD_WOOD.get())
                .add(ModBlocks.ANCIENT_OAK_WOOD.get())
                .add(ModBlocks.ANCIENT_OAK_LOG.get())
                .add(ModBlocks.ANCIENT_OAK_LOG_2.get())
                .add(ModBlocks.ANCIENT_OAK_LOG_3.get())
                .add(ModBlocks.ANCIENT_OAK_LOG_4.get())
                .add(ModBlocks.ANCIENT_OAK_LOG_5.get())
                .add(ModBlocks.ANCIENT_OAK_LOG_6.get())
                .add(ModBlocks.ANCIENT_OAK_LOG_7.get())
                .add(ModBlocks.ANCIENT_OAK_LOG_8.get());

        tag(BlockTags.OAK_LOGS)
                .add(ModBlocks.HEARTWOOD_LOG.get())
                .add(ModBlocks.ANCIENT_OAK_WOOD.get())
                .add(ModBlocks.ANCIENT_OAK_LOG.get());

        tag(BlockTags.DOORS)
                .add(ModBlocks.HEARTWOOD_DOOR.get())
                .add(ModBlocks.DUSKWOOD_DOOR.get());

        tag(BlockTags.TRAPDOORS)
                .add(ModBlocks.HEARTWOOD_TRAPDOOR.get())
                .add(ModBlocks.DUSKWOOD_TRAPDOOR.get());

        tag(ModTags.Blocks.MEGATREE_CENTERS)
                .add(ModBlocks.HEARTWOOD_LOG.get())
                .add(Blocks.STRIPPED_OAK_LOG);

        tag(BlockTags.BEACON_BASE_BLOCKS)
                .add(ModBlocks.SILVER_BLOCK.get())
                .add(ModBlocks.SILVER_BRICKS.get());

        tag(ModTags.Blocks.NEEDS_FLOOR_SUPPORT)
                .add(
                        Blocks.SHORT_GRASS,
                        Blocks.TALL_GRASS,
                        Blocks.FERN,
                        Blocks.BLUE_ORCHID,
                        Blocks.DARK_OAK_DOOR,
                        Blocks.OAK_BUTTON
                );

        tag(BlockTags.ANIMALS_SPAWNABLE_ON)
                .add(ModBlocks.GRASSY_PEAT.get());

        tag(BlockTags.MOSS_REPLACEABLE)
                .add(ModBlocks.GRASSY_PEAT.get());

        tag(BlockTags.VALID_SPAWN)
                .add(ModBlocks.GRASSY_PEAT.get());

        tag(BlockTags.DIRT)
                .add(ModBlocks.GRASSY_PEAT.get())
                .add(ModBlocks.PEAT.get())
                .add(ModBlocks.DRIED_PEAT.get());

        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(ModBlocks.BOG_MOSS_BLOCK.get())
                .add(ModBlocks.GRASSY_PEAT.get())
                .add(ModBlocks.PEAT.get())
                .add(ModBlocks.DRIED_PEAT.get());



        tag(BlockTags.MINEABLE_WITH_HOE)
                .add(ModBlocks.BOG_MOSS_BLOCK.get())
                .add(ModBlocks.DRIED_PEAT.get());
    }
}

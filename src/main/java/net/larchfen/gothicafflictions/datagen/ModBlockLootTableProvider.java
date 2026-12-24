package net.larchfen.gothicafflictions.datagen;

import net.larchfen.gothicafflictions.block.ModBlocks;
import net.larchfen.gothicafflictions.block.custom.GarlicCropBlock;
import net.larchfen.gothicafflictions.item.ModItems;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {

    protected ModBlockLootTableProvider(
            HolderLookup.Provider registries
    ) {
        super(
                Set.of(),
                FeatureFlags.REGISTRY.allFlags(),
                registries
        );
    }

    @Override
    protected void generate() {
        ModLogger.DATAGEN.debug("Generating block loot tables");

        registerNaturalBlocks();
        registerHematiteBlocks();
        registerMineralBlocks();

        registerHeartwoodBlocks();
        registerDuskwoodBlocks();
        registerAncientOakBlocks();

        registerOreDrops();
        registerCropDrops();
    }

    private void registerNaturalBlocks() {
        dropOther(ModBlocks.GRASSY_PEAT.get(), ModBlocks.PEAT.get());
        dropWhenSilkTouch(ModBlocks.GRASSY_PEAT.get());
        dropSelf(ModBlocks.PEAT.get());
        dropSelf(ModBlocks.DRIED_PEAT.get());
        dropSelf(ModBlocks.BOG_MOSS_BLOCK.get());
    }

    private void registerHematiteBlocks() {
        dropSelf(ModBlocks.CHISELED_POLISHED_HEMATITE.get());
        dropSelf(ModBlocks.HEMATITE_BRICKS.get());
        dropSelf(ModBlocks.HEMATITE_PILLAR.get());

        dropSelf(ModBlocks.POLISHED_HEMATITE.get());

        dropSelf(ModBlocks.HEMATITE_BRICK_STAIRS.get());
        dropSelf(ModBlocks.POLISHED_HEMATITE_STAIRS.get());

        dropSelf(ModBlocks.HEMATITE_BRICK_WALL.get());
        dropSelf(ModBlocks.POLISHED_HEMATITE_WALL.get());

        add(
                ModBlocks.HEMATITE_BRICK_SLAB.get(),
                this::createSlabItemTable
        );

        add(
                ModBlocks.POLISHED_HEMATITE_SLAB.get(),
                this::createSlabItemTable
        );
    }

    private void registerMineralBlocks() {
        dropSelf(ModBlocks.TALCUM_BLOCK.get());
        dropSelf(ModBlocks.SANGUINITE_BLOCK.get());

        dropSelf(ModBlocks.RAW_SILVER_BLOCK.get());
        dropSelf(ModBlocks.SILVER_BLOCK.get());
        dropSelf(ModBlocks.SILVER_BRICKS.get());
    }

    private void registerHeartwoodBlocks() {
        dropSelf(ModBlocks.HEARTWOOD_LOG.get());
        dropSelf(ModBlocks.HEARTWOOD_WOOD.get());

        dropSelf(ModBlocks.HEARTWOOD_PLANKS.get());
        dropSelf(ModBlocks.HEARTWOOD_STAIRS.get());

        dropSelf(ModBlocks.HEARTWOOD_PRESSURE_PLATE.get());
        dropSelf(ModBlocks.HEARTWOOD_BUTTON.get());

        dropSelf(ModBlocks.HEARTWOOD_FENCE.get());
        dropSelf(ModBlocks.HEARTWOOD_FENCE_GATE.get());

        dropSelf(ModBlocks.HEARTWOOD_TRAPDOOR.get());

        add(
                ModBlocks.HEARTWOOD_DOOR.get(),
                this::createDoorTable
        );

        add(
                ModBlocks.HEARTWOOD_SLAB.get(),
                this::createSlabItemTable
        );
    }

    private void registerDuskwoodBlocks() {
        dropSelf(ModBlocks.DUSKWOOD_LOG.get());
        dropSelf(ModBlocks.STRIPPED_DUSKWOOD_LOG.get());

        dropSelf(ModBlocks.DUSKWOOD_WOOD.get());
        dropSelf(ModBlocks.STRIPPED_DUSKWOOD_WOOD.get());

        dropSelf(ModBlocks.DUSKWOOD_PLANKS.get());
        dropSelf(ModBlocks.DUSKWOOD_STAIRS.get());

        dropSelf(ModBlocks.DUSKWOOD_PRESSURE_PLATE.get());
        dropSelf(ModBlocks.DUSKWOOD_BUTTON.get());

        dropSelf(ModBlocks.DUSKWOOD_FENCE.get());
        dropSelf(ModBlocks.DUSKWOOD_FENCE_GATE.get());

        dropSelf(ModBlocks.DUSKWOOD_TRAPDOOR.get());

        dropSelf(ModBlocks.DUSKWOOD_SAPLING_ORANGE.get());
        dropSelf(ModBlocks.DUSKWOOD_SAPLING_RED.get());
        dropSelf(ModBlocks.DUSKWOOD_SAPLING_BLACK.get());

        add(
                ModBlocks.DUSKWOOD_DOOR.get(),
                this::createDoorTable
        );

        add(
                ModBlocks.DUSKWOOD_SLAB.get(),
                this::createSlabItemTable
        );

        add(
                ModBlocks.DUSKWOOD_LEAVES_ORANGE.get(),
                block -> createLeavesDrops(
                        block,
                        ModBlocks.DUSKWOOD_SAPLING_ORANGE.get(),
                        NORMAL_LEAVES_SAPLING_CHANCES
                )
        );

        add(
                ModBlocks.DUSKWOOD_LEAVES_RED.get(),
                block -> createLeavesDrops(
                        block,
                        ModBlocks.DUSKWOOD_SAPLING_RED.get(),
                        NORMAL_LEAVES_SAPLING_CHANCES
                )
        );

        add(
                ModBlocks.DUSKWOOD_LEAVES_BLACK.get(),
                block -> createLeavesDrops(
                        block,
                        ModBlocks.DUSKWOOD_SAPLING_BLACK.get(),
                        NORMAL_LEAVES_SAPLING_CHANCES
                )
        );
    }

    private void registerAncientOakBlocks() {
        Item oakLog = Blocks.OAK_LOG.asItem();

        dropOther(ModBlocks.ANCIENT_OAK_WOOD.get(), oakLog);

        dropOther(ModBlocks.ANCIENT_OAK_LOG.get(), oakLog);
        dropOther(ModBlocks.ANCIENT_OAK_LOG_2.get(), oakLog);
        dropOther(ModBlocks.ANCIENT_OAK_LOG_3.get(), oakLog);
        dropOther(ModBlocks.ANCIENT_OAK_LOG_4.get(), oakLog);
        dropOther(ModBlocks.ANCIENT_OAK_LOG_5.get(), oakLog);
        dropOther(ModBlocks.ANCIENT_OAK_LOG_6.get(), oakLog);
        dropOther(ModBlocks.ANCIENT_OAK_LOG_7.get(), oakLog);
        dropOther(ModBlocks.ANCIENT_OAK_LOG_8.get(), oakLog);
    }

    private void registerOreDrops() {
        add(
                ModBlocks.SILVER_ORE.get(),
                block -> createOreDrop(
                        block,
                        ModItems.RAW_SILVER.get()
                )
        );

        add(
                ModBlocks.DEEPSLATE_SILVER_ORE.get(),
                block -> createOreDrop(
                        block,
                        ModItems.RAW_SILVER.get()
                )
        );

        add(
                ModBlocks.END_SILVER_ORE.get(),
                block -> createOreDrop(
                        block,
                        ModItems.RAW_SILVER.get()
                )
        );

        add(
                ModBlocks.TALCUM_ORE.get(),
                block -> createOreDrop(
                        block,
                        ModItems.TALCUM.get()
                )
        );

        add(
                ModBlocks.CALCITE_TALCUM_ORE.get(),
                block -> createOreDrop(
                        block,
                        ModItems.TALCUM.get()
                )
        );

        add(
                ModBlocks.HEMATITE_ORE.get(),
                block -> createMultipleOreDrops(
                        block,
                        ModItems.HEMATITE.get(),
                        1,
                        3
                )
        );

        add(
                ModBlocks.DEEPSLATE_HEMATITE_ORE.get(),
                block -> createMultipleOreDrops(
                        block,
                        ModItems.HEMATITE.get(),
                        1,
                        3
                )
        );
    }

    private void registerCropDrops() {
        LootItemCondition.Builder matureGarlic =
                LootItemBlockStatePropertyCondition
                        .hasBlockStateProperties(
                                ModBlocks.GARLIC_CROP.get()
                        )
                        .setProperties(
                                StatePropertiesPredicate.Builder
                                        .properties()
                                        .hasProperty(
                                                GarlicCropBlock.AGE,
                                                3
                                        )
                        );

        add(
                ModBlocks.GARLIC_CROP.get(),
                createCropDrops(
                        ModBlocks.GARLIC_CROP.get(),
                        ModItems.GARLIC.get(),
                        ModItems.GARLIC_SEEDS.get(),
                        matureGarlic
                )
        );
    }

    protected LootTable.Builder createMultipleOreDrops(
            Block block,
            Item item,
            float minDrops,
            float maxDrops
    ) {
        HolderLookup.RegistryLookup<Enchantment> enchantments =
                registries.lookupOrThrow(Registries.ENCHANTMENT);

        return createSilkTouchDispatchTable(
                block,
                applyExplosionDecay(
                        block,
                        LootItem.lootTableItem(item)
                                .apply(
                                        SetItemCountFunction.setCount(
                                                UniformGenerator.between(
                                                        minDrops,
                                                        maxDrops
                                                )
                                        )
                                )
                                .apply(
                                        ApplyBonusCount.addOreBonusCount(
                                                enchantments.getOrThrow(
                                                        Enchantments.FORTUNE
                                                )
                                        )
                                )
                )
        );
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS
                .getEntries()
                .stream()
                .map(Holder::value)::iterator;
    }
}
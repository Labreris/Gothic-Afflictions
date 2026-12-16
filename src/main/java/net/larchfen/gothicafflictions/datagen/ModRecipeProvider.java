package net.larchfen.gothicafflictions.datagen;

import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.block.ModBlocks;
import net.larchfen.gothicafflictions.item.ModItems;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.larchfen.gothicafflictions.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider
        extends RecipeProvider
        implements IConditionBuilder {

    private static final String MOD_ID = GothicAfflictions.MOD_ID;

    public ModRecipeProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> registries
    ) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        ModLogger.DATAGEN.debug("Generating recipes");

        registerMaterialRecipes(output);
        registerToolRecipes(output);
        registerWeaponRecipes(output);
        registerArmorRecipes(output);

        registerWoodRecipes(output);
        registerMineralBlockRecipes(output);
        registerHematiteRecipes(output);

        registerBuildingRecipes(output);
        registerStonecuttingRecipes(output);
        registerCookingRecipes(output);
    }

    private void registerMaterialRecipes(RecipeOutput output) {
        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        ModItems.TALCUM.get(),
                        4
                )
                .requires(ModBlocks.TALCUM_BLOCK)
                .unlockedBy("has_talcum_block", has(ModBlocks.TALCUM_BLOCK))
                .save(output, id("talcum_from_block"));

        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        ModItems.RAW_SILVER.get(),
                        9
                )
                .requires(ModBlocks.RAW_SILVER_BLOCK)
                .unlockedBy("has_raw_silver_block", has(ModBlocks.RAW_SILVER_BLOCK))
                .save(output, id("raw_silver_from_block"));

        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        ModItems.SILVER_INGOT.get(),
                        9
                )
                .requires(ModBlocks.SILVER_BLOCK)
                .unlockedBy("has_silver_block", has(ModBlocks.SILVER_BLOCK))
                .save(output, id("silver_from_block"));

        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        ModItems.SILVER_NUGGET.get(),
                        9
                )
                .requires(ModItems.SILVER_INGOT)
                .unlockedBy("has_silver_ingot", has(ModItems.SILVER_INGOT))
                .save(output);

        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        ModItems.SILVER_INGOT.get()
                )
                .requires(ModItems.SILVER_NUGGET, 9)
                .unlockedBy("has_silver_nugget", has(ModItems.SILVER_NUGGET))
                .save(output, id("silver_from_nuggets"));

        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        ModItems.HEMATITE.get()
                )
                .requires(ModItems.HEMATITE_NUGGET, 9)
                .unlockedBy("has_hematite_nugget", has(ModItems.HEMATITE_NUGGET))
                .save(output, id("hematite_from_nuggets"));

        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        ModItems.HEMATITE_NUGGET.get(),
                        9
                )
                .requires(ModItems.HEMATITE)
                .unlockedBy("has_hematite", has(ModItems.HEMATITE))
                .save(output);

        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        ModItems.SANGUINITE_INGOT.get(),
                        9
                )
                .requires(ModBlocks.SANGUINITE_BLOCK)
                .unlockedBy("has_sanguinite_block", has(ModBlocks.SANGUINITE_BLOCK))
                .save(output, id("sanguinite_ingot_from_block"));

        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        ModItems.GARLIC_SEEDS.get(),
                        2
                )
                .requires(ModItems.GARLIC)
                .unlockedBy("has_garlic", has(ModItems.GARLIC))
                .save(output);

        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        ModItems.GARLIC_SEEDS.get()
                )
                .requires(Items.ALLIUM)
                .unlockedBy("has_ALLIUM", has(Items.ALLIUM))
                .save(output, id("garlic_seeds_from_allium"));

        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        ModItems.BLOODSTONE.get()
                )
                .requires(ModItems.HEMATITE)
                .requires(Items.DIAMOND)
                .requires(Items.BLAZE_POWDER)
                .unlockedBy("has_hematite", has(ModItems.HEMATITE))
                .save(output, id("bloodstone"));

        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        ModItems.HEMATITE_POWDER.get()
                )
                .requires(ModItems.HEMATITE_NUGGET)
                .requires(ModItems.MORTAR_AND_PESTLE)
                .unlockedBy("has_hematite_nugget", has(ModItems.HEMATITE_NUGGET))
                .save(output, id("hematite_powder_from_mortaring"));
    }

    private void registerToolRecipes(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModItems.SILVER_PICKAXE.get()
                )
                .pattern("###")
                .pattern(" S ")
                .pattern(" S ")
                .define('#', ModItems.SILVER_INGOT)
                .define('S', Items.STICK)
                .unlockedBy("has_silver_ingot", has(ModItems.SILVER_INGOT))
                .save(output);

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModItems.SILVER_AXE.get()
                )
                .pattern("##")
                .pattern("#S")
                .pattern(" S")
                .define('#', ModItems.SILVER_INGOT)
                .define('S', Items.STICK)
                .unlockedBy("has_silver_ingot", has(ModItems.SILVER_INGOT))
                .save(output, id("silver_axe_left"));

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModItems.SILVER_AXE.get()
                )
                .pattern("##")
                .pattern("S#")
                .pattern("S ")
                .define('#', ModItems.SILVER_INGOT)
                .define('S', Items.STICK)
                .unlockedBy("has_silver_ingot", has(ModItems.SILVER_INGOT))
                .save(output, id("silver_axe_right"));

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModItems.SILVER_SHOVEL.get()
                )
                .pattern("#")
                .pattern("S")
                .pattern("S")
                .define('#', ModItems.SILVER_INGOT)
                .define('S', Items.STICK)
                .unlockedBy("has_silver_ingot", has(ModItems.SILVER_INGOT))
                .save(output);

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModItems.SILVER_HOE.get()
                )
                .pattern("##")
                .pattern("S ")
                .pattern("S ")
                .define('#', ModItems.SILVER_INGOT)
                .define('S', Items.STICK)
                .unlockedBy("has_silver_ingot", has(ModItems.SILVER_INGOT))
                .save(output, id("silver_hoe_right"));

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModItems.SILVER_HOE.get()
                )
                .pattern("##")
                .pattern(" S")
                .pattern(" S")
                .define('#', ModItems.SILVER_INGOT)
                .define('S', Items.STICK)
                .unlockedBy("has_silver_ingot", has(ModItems.SILVER_INGOT))
                .save(output, id("silver_hoe_left"));

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModItems.SILVER_HAMMER.get()
                )
                .pattern("#")
                .pattern("S")
                .pattern("S")
                .define('#', ModBlocks.SILVER_BLOCK)
                .define('S', Items.STICK)
                .unlockedBy("has_silver_block", has(ModBlocks.SILVER_BLOCK))
                .save(output);
    }

    private void registerWeaponRecipes(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModItems.SILVER_SWORD.get()
                )
                .pattern("#")
                .pattern("#")
                .pattern("S")
                .define('#', ModItems.SILVER_INGOT)
                .define('S', Items.STICK)
                .unlockedBy("has_silver_ingot", has(ModItems.SILVER_INGOT))
                .save(output);

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModItems.SANGUINITE_SWORD.get()
                )
                .pattern("#")
                .pattern("#")
                .pattern("S")
                .define('#', ModItems.SANGUINITE_INGOT)
                .define('S', ModItems.SILVER_INGOT)
                .unlockedBy("has_sanguinite_ingot", has(ModItems.SANGUINITE_INGOT))
                .save(output);

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModItems.RITUAL_DAGGER.get()
                )
                .pattern("#")
                .pattern("S")
                .define('#', ModItems.HEMATITE)
                .define('S', Items.STICK)
                .unlockedBy("has_hematite", has(ModItems.HEMATITE))
                .save(output);
    }

    private void registerArmorRecipes(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModItems.SILVER_HELMET.get()
                )
                .pattern("###")
                .pattern("# #")
                .define('#', ModItems.SILVER_INGOT)
                .unlockedBy("has_silver_ingot", has(ModItems.SILVER_INGOT))
                .save(output);

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModItems.SILVER_CHESTPLATE.get()
                )
                .pattern("# #")
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.SILVER_INGOT)
                .unlockedBy("has_silver_ingot", has(ModItems.SILVER_INGOT))
                .save(output);

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModItems.SILVER_LEGGINGS.get()
                )
                .pattern("###")
                .pattern("# #")
                .pattern("# #")
                .define('#', ModItems.SILVER_INGOT)
                .unlockedBy("has_silver_ingot", has(ModItems.SILVER_INGOT))
                .save(output);

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModItems.SILVER_BOOTS.get()
                )
                .pattern("# #")
                .pattern("# #")
                .define('#', ModItems.SILVER_INGOT)
                .unlockedBy("has_silver_ingot", has(ModItems.SILVER_INGOT))
                .save(output);
    }

    private void registerWoodRecipes(RecipeOutput output) {
        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        ModBlocks.DUSKWOOD_PLANKS.get(),
                        4
                )
                .requires(ModBlocks.DUSKWOOD_LOG)
                .unlockedBy("has_duskwood_log", has(ModBlocks.DUSKWOOD_LOG))
                .save(output, id("duskwood_planks_from_log"));

        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        ModBlocks.DUSKWOOD_PLANKS.get(),
                        4
                )
                .requires(ModBlocks.DUSKWOOD_WOOD)
                .unlockedBy("has_duskwood_wood", has(ModBlocks.DUSKWOOD_WOOD))
                .save(output, id("duskwood_planks_from_wood"));

        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        ModBlocks.HEARTWOOD_PLANKS.get(),
                        4
                )
                .requires(ModBlocks.HEARTWOOD_LOG)
                .unlockedBy("has_heartwood_log", has(ModBlocks.HEARTWOOD_LOG))
                .save(output, id("heartwood_planks_from_log"));

        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        ModBlocks.HEARTWOOD_PLANKS.get(),
                        4
                )
                .requires(ModBlocks.HEARTWOOD_WOOD)
                .unlockedBy("has_heartwood_wood", has(ModBlocks.HEARTWOOD_WOOD))
                .save(output, id("heartwood_planks_from_wood"));

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModBlocks.HEARTWOOD_WOOD.get(),
                        3
                )
                .pattern("##")
                .pattern("##")
                .define('#', ModBlocks.HEARTWOOD_LOG)
                .unlockedBy("has_heartwood_log", has(ModBlocks.HEARTWOOD_LOG))
                .save(output);

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModBlocks.DUSKWOOD_WOOD.get(),
                        3
                )
                .pattern("##")
                .pattern("##")
                .define('#', ModBlocks.DUSKWOOD_LOG)
                .unlockedBy("has_duskwood_log", has(ModBlocks.DUSKWOOD_LOG))
                .save(output);

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModBlocks.STRIPPED_DUSKWOOD_WOOD.get(),
                        3
                )
                .pattern("##")
                .pattern("##")
                .define('#', ModBlocks.STRIPPED_DUSKWOOD_LOG)
                .unlockedBy(
                        "has_stripped_duskwood_log",
                        has(ModBlocks.STRIPPED_DUSKWOOD_LOG)
                )
                .save(output);

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModBlocks.ANCIENT_OAK_LOG.get(),
                        8
                )
                .pattern("###")
                .pattern("# #")
                .pattern("###")
                .define('#', Blocks.OAK_LOG)
                .unlockedBy("has_ancient_oak_log", has(ModBlocks.ANCIENT_OAK_LOG))
                .save(output);
    }

    private void registerMineralBlockRecipes(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModBlocks.TALCUM_BLOCK.get()
                )
                .pattern("TT")
                .pattern("TT")
                .define('T', ModItems.TALCUM)
                .unlockedBy("has_talcum", has(ModItems.TALCUM))
                .save(output);

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModBlocks.RAW_SILVER_BLOCK.get()
                )
                .pattern("SSS")
                .pattern("SSS")
                .pattern("SSS")
                .define('S', ModItems.RAW_SILVER)
                .unlockedBy("has_raw_silver", has(ModItems.RAW_SILVER))
                .save(output);

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModBlocks.SILVER_BLOCK.get()
                )
                .pattern("SSS")
                .pattern("SSS")
                .pattern("SSS")
                .define('S', ModItems.SILVER_INGOT)
                .unlockedBy("has_silver_ingot", has(ModItems.SILVER_INGOT))
                .save(output);

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModBlocks.SILVER_BRICKS.get(),
                        16
                )
                .pattern("SS")
                .pattern("SS")
                .define('S', ModBlocks.SILVER_BLOCK)
                .unlockedBy("has_silver_block", has(ModBlocks.SILVER_BLOCK))
                .save(output);

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModBlocks.SILVER_BLOCK.get()
                )
                .pattern("SS")
                .pattern("SS")
                .define('S', ModBlocks.SILVER_BRICKS)
                .unlockedBy("has_silver_block", has(ModBlocks.SILVER_BLOCK))
                .save(output, id("silver_block_from_bricks"));

        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        ModBlocks.SANGUINITE_BLOCK.get()
                )
                .requires(ModItems.SANGUINITE_INGOT, 9)
                .unlockedBy("has_sanguinite_ingot", has(ModItems.SANGUINITE_INGOT))
                .save(output);
    }

    private void registerHematiteRecipes(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModBlocks.CHISELED_POLISHED_HEMATITE.get()
                )
                .pattern("H")
                .pattern("H")
                .define('H', ModBlocks.POLISHED_HEMATITE_SLAB)
                .unlockedBy(
                        "has_polished_hematite_slab",
                        has(ModBlocks.POLISHED_HEMATITE_SLAB)
                )
                .save(output);

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModBlocks.CHISELED_POLISHED_HEMATITE.get()
                )
                .pattern("H")
                .pattern("H")
                .define('H', ModBlocks.HEMATITE_BRICK_SLAB)
                .unlockedBy(
                        "has_hematite_brick_slab",
                        has(ModBlocks.HEMATITE_BRICK_SLAB)
                )
                .save(output, id("chiseled_polished_hematite_from_brick"));

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModBlocks.POLISHED_HEMATITE.get()
                )
                .pattern("HH")
                .pattern("HH")
                .define('H', ModItems.HEMATITE)
                .unlockedBy("has_hematite", has(ModItems.HEMATITE))
                .save(output);

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModBlocks.HEMATITE_BRICKS.get(),
                        4
                )
                .pattern("PP")
                .pattern("PP")
                .define('P', ModBlocks.POLISHED_HEMATITE)
                .unlockedBy(
                        "has_polished_hematite",
                        has(ModBlocks.POLISHED_HEMATITE)
                )
                .save(output);

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.MISC,
                        ModBlocks.HEMATITE_PILLAR.get(),
                        2
                )
                .pattern("P")
                .pattern("P")
                .define('P', ModBlocks.POLISHED_HEMATITE)
                .unlockedBy(
                        "has_polished_hematite",
                        has(ModBlocks.POLISHED_HEMATITE)
                )
                .save(output);
    }

    private void registerBuildingRecipes(RecipeOutput output) {
        wall(
                output,
                RecipeCategory.BUILDING_BLOCKS,
                ModBlocks.POLISHED_HEMATITE_WALL.get(),
                ModBlocks.POLISHED_HEMATITE.get()
        );

        wall(
                output,
                RecipeCategory.BUILDING_BLOCKS,
                ModBlocks.HEMATITE_BRICK_WALL.get(),
                ModBlocks.HEMATITE_BRICKS.get()
        );

        registerWoodBuildingRecipes(
                output,
                "heartwood",
                ModBlocks.HEARTWOOD_PLANKS.get(),
                ModBlocks.HEARTWOOD_FENCE.get(),
                ModBlocks.HEARTWOOD_FENCE_GATE.get(),
                ModBlocks.HEARTWOOD_PRESSURE_PLATE.get(),
                ModBlocks.HEARTWOOD_BUTTON.get(),
                ModBlocks.HEARTWOOD_DOOR.get(),
                ModBlocks.HEARTWOOD_TRAPDOOR.get(),
                ModBlocks.HEARTWOOD_STAIRS.get(),
                ModBlocks.HEARTWOOD_SLAB.get()
        );

        registerWoodBuildingRecipes(
                output,
                "duskwood",
                ModBlocks.DUSKWOOD_PLANKS.get(),
                ModBlocks.DUSKWOOD_FENCE.get(),
                ModBlocks.DUSKWOOD_FENCE_GATE.get(),
                ModBlocks.DUSKWOOD_PRESSURE_PLATE.get(),
                ModBlocks.DUSKWOOD_BUTTON.get(),
                ModBlocks.DUSKWOOD_DOOR.get(),
                ModBlocks.DUSKWOOD_TRAPDOOR.get(),
                ModBlocks.DUSKWOOD_STAIRS.get(),
                ModBlocks.DUSKWOOD_SLAB.get()
        );

        stairBuilder(
                ModBlocks.POLISHED_HEMATITE_STAIRS.get(),
                Ingredient.of(ModBlocks.POLISHED_HEMATITE)
        )
                .group("polished_hematite")
                .unlockedBy(
                        "has_polished_hematite",
                        has(ModBlocks.POLISHED_HEMATITE)
                )
                .save(output);

        stairBuilder(
                ModBlocks.HEMATITE_BRICK_STAIRS.get(),
                Ingredient.of(ModBlocks.HEMATITE_BRICKS)
        )
                .group("hematite_bricks")
                .unlockedBy(
                        "has_hematite_bricks",
                        has(ModBlocks.HEMATITE_BRICKS)
                )
                .save(output);

        slab(
                output,
                RecipeCategory.BUILDING_BLOCKS,
                ModBlocks.POLISHED_HEMATITE_SLAB.get(),
                ModBlocks.POLISHED_HEMATITE.get()
        );

        slab(
                output,
                RecipeCategory.BUILDING_BLOCKS,
                ModBlocks.HEMATITE_BRICK_SLAB.get(),
                ModBlocks.HEMATITE_BRICKS.get()
        );
    }

    private void registerWoodBuildingRecipes(
            RecipeOutput output,
            String group,
            ItemLike planks,
            ItemLike fence,
            ItemLike fenceGate,
            ItemLike pressurePlate,
            ItemLike button,
            ItemLike door,
            ItemLike trapdoor,
            ItemLike stairs,
            ItemLike slab
    ) {
        Ingredient ingredient = Ingredient.of(planks);
        String criterion = "has_" + group;

        fenceBuilder(fence, ingredient)
                .group(group)
                .unlockedBy(criterion, has(planks))
                .save(output);

        fenceGateBuilder(fenceGate, ingredient)
                .group(group)
                .unlockedBy(criterion, has(planks))
                .save(output);

        pressurePlateBuilder(
                RecipeCategory.BUILDING_BLOCKS,
                pressurePlate,
                ingredient
        )
                .group(group)
                .unlockedBy(criterion, has(planks))
                .save(output);

        buttonBuilder(button, ingredient)
                .group(group)
                .unlockedBy(criterion, has(planks))
                .save(output);

        doorBuilder(door, ingredient)
                .group(group)
                .unlockedBy(criterion, has(planks))
                .save(output);

        trapdoorBuilder(trapdoor, ingredient)
                .group(group)
                .unlockedBy(criterion, has(planks))
                .save(output);

        stairBuilder(stairs, ingredient)
                .group(group)
                .unlockedBy(criterion, has(planks))
                .save(output);

        slab(
                output,
                RecipeCategory.BUILDING_BLOCKS,
                slab,
                planks
        );
    }

    private void registerStonecuttingRecipes(RecipeOutput output) {
        List<ItemLike> hematiteOutputs = List.of(
                ModBlocks.POLISHED_HEMATITE_STAIRS.get().asItem(),
                ModBlocks.POLISHED_HEMATITE_SLAB.get().asItem(),
                ModBlocks.POLISHED_HEMATITE_WALL.get().asItem(),

                ModBlocks.CHISELED_POLISHED_HEMATITE.get().asItem(),
                ModBlocks.HEMATITE_BRICKS.get().asItem(),

                ModBlocks.HEMATITE_BRICK_STAIRS.get().asItem(),
                ModBlocks.HEMATITE_BRICK_SLAB.get().asItem(),
                ModBlocks.HEMATITE_BRICK_WALL.get().asItem(),

                ModBlocks.HEMATITE_PILLAR.get().asItem()
        );

        stonecutTagToOutputListPlusSlabs(
                hematiteOutputs,
                "stonecuttable_hematite",
                ModTags.Items.STONECUTTABLE_HEMATITE,
                output
        );
    }

    private void registerCookingRecipes(RecipeOutput output) {
        List<ItemLike> peatSmeltables = List.of(
                ModBlocks.GRASSY_PEAT,
                ModBlocks.PEAT
        );

        List<ItemLike> hematiteSmeltables = List.of(
                ModBlocks.HEMATITE_ORE,
                ModBlocks.DEEPSLATE_HEMATITE_ORE
        );

        List<ItemLike> talcumSmeltables = List.of(
                ModBlocks.TALCUM_ORE,
                ModBlocks.CALCITE_TALCUM_ORE
        );

        List<ItemLike> silverSmeltables = List.of(
                ModBlocks.SILVER_ORE,
                ModBlocks.DEEPSLATE_SILVER_ORE,
                ModItems.RAW_SILVER
        );

        oreSmelting(
                output,
                peatSmeltables,
                RecipeCategory.MISC,
                ModBlocks.DRIED_PEAT.get(),
                0.25F,
                200,
                "peat"
        );

        oreSmoking(
                output,
                peatSmeltables,
                RecipeCategory.MISC,
                ModBlocks.DRIED_PEAT.get(),
                0.25F,
                100,
                "peat"
        );

        oreSmelting(
                output,
                hematiteSmeltables,
                RecipeCategory.MISC,
                ModItems.HEMATITE.get(),
                0.25F,
                200,
                "hematite"
        );

        oreBlasting(
                output,
                hematiteSmeltables,
                RecipeCategory.MISC,
                ModItems.HEMATITE.get(),
                0.25F,
                100,
                "hematite"
        );

        oreSmelting(
                output,
                talcumSmeltables,
                RecipeCategory.MISC,
                ModItems.TALCUM.get(),
                0.25F,
                200,
                "talcum"
        );

        oreBlasting(
                output,
                talcumSmeltables,
                RecipeCategory.MISC,
                ModItems.TALCUM.get(),
                0.25F,
                100,
                "talcum"
        );

        oreSmelting(
                output,
                silverSmeltables,
                RecipeCategory.MISC,
                ModItems.SILVER_INGOT.get(),
                0.25F,
                200,
                "silver"
        );

        oreBlasting(
                output,
                silverSmeltables,
                RecipeCategory.MISC,
                ModItems.SILVER_INGOT.get(),
                0.25F,
                100,
                "silver"
        );
    }

    protected static void oreSmelting(
            RecipeOutput output,
            List<ItemLike> ingredients,
            RecipeCategory category,
            ItemLike result,
            float experience,
            int cookingTime,
            String group
    ) {
        oreCooking(
                output,
                RecipeSerializer.SMELTING_RECIPE,
                SmeltingRecipe::new,
                ingredients,
                category,
                result,
                experience,
                cookingTime,
                group,
                "_from_smelting"
        );
    }

    protected static void oreBlasting(
            RecipeOutput output,
            List<ItemLike> ingredients,
            RecipeCategory category,
            ItemLike result,
            float experience,
            int cookingTime,
            String group
    ) {
        oreCooking(
                output,
                RecipeSerializer.BLASTING_RECIPE,
                BlastingRecipe::new,
                ingredients,
                category,
                result,
                experience,
                cookingTime,
                group,
                "_from_blasting"
        );
    }

    protected static void oreSmoking(
            RecipeOutput output,
            List<ItemLike> ingredients,
            RecipeCategory category,
            ItemLike result,
            float experience,
            int cookingTime,
            String group
    ) {
        oreCooking(
                output,
                RecipeSerializer.SMOKING_RECIPE,
                SmokingRecipe::new,
                ingredients,
                category,
                result,
                experience,
                cookingTime,
                group,
                "_from_smoking"
        );
    }

    protected static <T extends AbstractCookingRecipe> void oreCooking(
            RecipeOutput output,
            RecipeSerializer<T> serializer,
            AbstractCookingRecipe.Factory<T> factory,
            List<ItemLike> ingredients,
            RecipeCategory category,
            ItemLike result,
            float experience,
            int cookingTime,
            String group,
            String suffix
    ) {
        for (ItemLike ingredient : ingredients) {
            SimpleCookingRecipeBuilder.generic(
                            Ingredient.of(ingredient),
                            category,
                            result,
                            experience,
                            cookingTime,
                            serializer,
                            factory
                    )
                    .group(group)
                    .unlockedBy(
                            getHasName(ingredient),
                            has(ingredient)
                    )
                    .save(
                            output,
                            id(
                                    getItemName(result)
                                            + suffix
                                            + "_"
                                            + getItemName(ingredient)
                            )
                    );
        }
    }

    protected static void stonecutInputItemOutputList(
            List<ItemLike> outputs,
            String inputName,
            Block input,
            RecipeOutput output
    ) {
        Ingredient ingredient = Ingredient.of(input);

        for (ItemLike result : outputs) {
            String resultName = BuiltInRegistries.ITEM
                    .getKey(result.asItem())
                    .getPath();

            stonecutToAmount(
                    ingredient,
                    RecipeCategory.MISC,
                    result,
                    1
            )
                    .unlockedBy(
                            getHasName(ModItems.CHISEL.get()),
                            has(ModItems.CHISEL.get())
                    )
                    .save(
                            output,
                            id(inputName + "_stonecut_to_" + resultName)
                    );
        }
    }

    protected static void stonecutTagToOutputListPlusSlabs(
            List<ItemLike> outputs,
            String inputName,
            TagKey<Item> inputTag,
            RecipeOutput output
    ) {
        Ingredient ingredient = Ingredient.of(inputTag);

        for (ItemLike result : outputs) {
            Item item = result.asItem();

            String resultName = BuiltInRegistries.ITEM
                    .getKey(item)
                    .getPath();

            int count = item instanceof BlockItem blockItem
                    && blockItem.getBlock() instanceof SlabBlock
                    ? 2
                    : 1;

            stonecutToAmount(
                    ingredient,
                    RecipeCategory.MISC,
                    result,
                    count
            )
                    .unlockedBy(
                            getHasName(ModItems.CHISEL.get()),
                            has(ModItems.CHISEL.get())
                    )
                    .save(
                            output,
                            id(inputName + "_stonecut_to_" + resultName)
                    );
        }
    }

    public static SingleItemRecipeBuilder stonecutToAmount(
            Ingredient ingredient,
            RecipeCategory category,
            ItemLike result,
            int resultCount
    ) {
        return new SingleItemRecipeBuilder(
                category,
                StonecutterRecipe::new,
                ingredient,
                result,
                resultCount
        );
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
package net.larchfen.gothicafflictions.datagen;

import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.config.ModConfigTranslations;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public final class ModLanguageProvider extends LanguageProvider {

    private static final String MOD_ID = GothicAfflictions.MOD_ID;

    public ModLanguageProvider(PackOutput output) {
        super(output, MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        ModLogger.DATAGEN.debug("Generating English translations");

        registerMaterials();
        registerTools();
        registerWeapons();
        registerArmor();

        registerNaturalBlocks();
        registerHematiteBlocks();
        registerMineralBlocks();

        registerHeartwoodBlocks();
        registerAncientOakBlocks();
        registerDuskwoodBlocks();

        registerCreativeTabs();
        registerTooltips();
        registerSounds();
        registerEntities();

        registerJeiTranslations();
        registerJadeTranslations();
        registerConfigTranslations();
    }

    private void registerMaterials() {
        item("mortar_and_pestle", "Mortar and Pestle");
        item("chisel", "Chisel");

        item("hematite", "Hematite Shard");
        item("hematite_nugget", "Hematite Nugget");
        item("hematite_powder", "Hematite Powder");

        item("talcum", "Talcum");
        item("talcum_powder", "Talcum Powder");

        item("sanguinite_ingot", "Sanguinite Ingot");

        item("raw_silver", "Raw Silver");
        item("silver_ingot", "Silver Ingot");
        item("silver_nugget", "Silver Nugget");

        item("bloodstone", "Bloodstone");

        item("garlic", "Garlic");
        item("garlic_seeds", "Garlic Seeds");

        item("burning_alkahest", "Burning Alkahest");
        item("alchemical_flame", "Alchemical Flame");
    }

    private void registerTools() {
        item("silver_pickaxe", "Silver Pickaxe");
        item("silver_axe", "Silver Axe");
        item("silver_shovel", "Silver Shovel");
        item("silver_hoe", "Silver Hoe");
        item("silver_hammer", "Silver Hammer");
    }

    private void registerWeapons() {
        item("silver_sword", "Silver Sword");

        item("sanguinite_sword", "Sanguinite Sword");
        item("sanguinite_scepter", "Sanguinite Scepter");

        item("ritual_dagger", "Ritual Dagger");
    }

    private void registerArmor() {
        item("silver_helmet", "Silver Helmet");
        item("silver_chestplate", "Silver Chestplate");
        item("silver_leggings", "Silver Leggings");
        item("silver_boots", "Silver Boots");
    }

    private void registerNaturalBlocks() {
        block("grassy_peat", "Grassy Peat");
        block("peat", "Peat");
        block("dried_peat", "Dried Peat");
        block("bog_moss_block", "Bog Moss Block");

        block("garlic_crop", "Garlic Crop");
    }

    private void registerHematiteBlocks() {
        block("chiseled_polished_hematite", "Chiseled Polished Hematite");

        block("hematite_bricks", "Hematite Bricks");
        block("hematite_brick_stairs", "Hematite Brick Stairs");
        block("hematite_brick_slab", "Hematite Brick Slab");
        block("hematite_brick_wall", "Hematite Brick Wall");

        block("polished_hematite", "Polished Hematite");
        block("polished_hematite_slab", "Polished Hematite Slab");
        block("polished_hematite_stairs", "Polished Hematite Stairs");
        block("polished_hematite_wall", "Polished Hematite Wall");

        block("hematite_pillar", "Hematite Pillar");

        block("hematite_ore", "Hematite Ore");
        block("deepslate_hematite_ore", "Deepslate Hematite Ore");
    }

    private void registerMineralBlocks() {
        block("talcum_block", "Block of Talcum");
        block("talcum_ore", "Talcum Ore");
        block("calcite_talcum_ore", "Calcite Talcum Ore");

        block("silver_ore", "Silver Ore");
        block("deepslate_silver_ore", "Deepslate Silver Ore");
        block("end_silver_ore", "End Silver Ore");

        block("raw_silver_block", "Block of Raw Silver");
        block("silver_block", "Block of Silver");
        block("silver_bricks", "Silver Bricks");

        block("sanguinite_block", "Block of Sanguinite");
    }

    private void registerHeartwoodBlocks() {
        block("heartwood_log", "Oak Heartwood Log");
        block("heartwood_wood", "Oak Heartwood Wood");

        block("heartwood_planks", "Oak Heartwood Planks");
        block("heartwood_stairs", "Oak Heartwood Stairs");
        block("heartwood_slab", "Oak Heartwood Slab");

        block("heartwood_door", "Oak Heartwood Door");
        block("heartwood_trapdoor", "Oak Heartwood Trapdoor");

        block("heartwood_fence", "Oak Heartwood Fence");
        block("heartwood_fence_gate", "Oak Heartwood Fence Gate");

        block("heartwood_pressure_plate", "Oak Heartwood Pressure Plate");
        block("heartwood_button", "Oak Heartwood Button");
    }

    private void registerAncientOakBlocks() {
        block("ancient_oak_wood", "Ancient Oak Wood");
        block("ancient_oak_log", "Ancient Oak Log");

        for (int index = 2; index <= 8; index++) {
            block("ancient_oak_log_" + index, "Oak Log");
        }
    }

    private void registerDuskwoodBlocks() {
        block("duskwood_log", "Duskwood Log");
        block("stripped_duskwood_log", "Stripped Duskwood Log");

        block("duskwood_wood", "Duskwood Wood");
        block("stripped_duskwood_wood", "Stripped Duskwood Wood");

        block("duskwood_planks", "Duskwood Planks");
        block("duskwood_stairs", "Duskwood Stairs");
        block("duskwood_slab", "Duskwood Slab");

        block("duskwood_fence", "Duskwood Fence");
        block("duskwood_fence_gate", "Duskwood Fence Gate");

        block("duskwood_pressure_plate", "Duskwood Pressure Plate");
        block("duskwood_button", "Duskwood Button");

        block("duskwood_door", "Duskwood Door");
        block("duskwood_trapdoor", "Duskwood Trapdoor");

        block("duskwood_leaves_orange", "Orange Duskwood Leaves");
        block("duskwood_leaves_red", "Red Duskwood Leaves");
        block("duskwood_leaves_black", "Black Duskwood Leaves");

        block("duskwood_sapling_orange", "Orange Duskwood Sapling");
        block("duskwood_sapling_red", "Red Duskwood Sapling");
        block("duskwood_sapling_black", "Black Duskwood Sapling");
    }

    private void registerCreativeTabs() {
        creativeTab("gothic_affliction_items", "Gothic Afflictions Items");
        creativeTab("gothic_affliction_blocks", "Gothic Afflictions Blocks");
    }

    private void registerTooltips() {
        add("tooltip.gothic_afflictions.silver_held_item.tooltip", "§9+3 damage against Undead§r");
        add("tooltip.gothic_afflictions.silver_armor.tooltip", "§9Chance to rebuke Undead§r");
        add("tooltip.gothic_afflictions.ritual_dagger.tooltip", "§9Used to carve runes into things or beings§r");
    }

    private void registerSounds() {
        add(
                "sounds." + MOD_ID + ".silver_armor_rebuke",
                "Silver armor rebukes"
        );
    }

    private void registerEntities() {
        entity("werewolf", "Werewolf");
        item("werewolf_spawn_egg", "Werewolf Spawn Egg");
    }

    private void registerJeiTranslations() {
        String prefix = "jei." + MOD_ID + ".info.";

        add(prefix + "hematite", "A mineral used in crafting and the production " + "of polished hematite building materials.");
        add(prefix + "hematite_powder", "A powdered form of hematite produced by grinding " + "hematite nuggets with a mortar and pestle.");
        add(prefix + "bloodstone", "A material crafted from hematite, diamond " + "and blaze powder.");
        add(prefix + "garlic", "A crop that can be harvested and converted " + "into garlic seeds.");
        add(prefix + "garlic_seeds", "Seeds used to grow garlic crops.");
        add(prefix + "mortar_and_pestle", "A grinding tool used to process ingredients " + "into powdered materials.");
        add(prefix + "chisel", "A tool associated with the shaping and " + "stonecutting of hematite building materials.");
        add(prefix + "silver_held_item", "Silver equipment deals additional damage " + "against undead creatures.");
        add(prefix + "silver_armor", "Silver armor has a chance to rebuke " + "undead creatures.");
        add(prefix + "ritual_dagger", "A ceremonial dagger intended for carving " + "runes into objects or beings.");
    }

    private void registerJadeTranslations() {
        String prefix = "jade." + MOD_ID + ".";
        String configPrefix = "config.jade.plugin_" + MOD_ID;

        // Plugin configuration
        add(configPrefix, "Gothic Afflictions");
        add(configPrefix + ".column_information", "Column Information");
        add(configPrefix + ".garlic_crop_information", "Garlic Crop Information");

        // Column information
        add(prefix + "column.section", "Section: %s");
        add(prefix + "column.axis", "Axis: %s");

        add(prefix + "column.type.none", "Standalone");
        add(prefix + "column.type.bottom", "Bottom");
        add(prefix + "column.type.middle", "Middle");
        add(prefix + "column.type.top", "Top");

        // Ancient oak information
        add(prefix + "trunk.section", "Trunk section: %s");

        add(prefix + "trunk.type.none", "Standalone");
        add(prefix + "trunk.type.middle", "Center");

        add(prefix + "trunk.type.nw_corner", "Northwest Corner");
        add(prefix + "trunk.type.north_side", "North Side");
        add(prefix + "trunk.type.ne_corner", "Northeast Corner");
        add(prefix + "trunk.type.east_side", "East Side");
        add(prefix + "trunk.type.se_corner", "Southeast Corner");
        add(prefix + "trunk.type.south_side", "South Side");
        add(prefix + "trunk.type.sw_corner", "Southwest Corner");
        add(prefix + "trunk.type.west_side", "West Side");

        // Garlic crop information
        add(prefix + "garlic.growth_stage", "Growth stage: %s");
    }

    private void registerConfigTranslations() {
        add(ModConfigTranslations.PREFIX + "title", "Gothic Afflictions Configuration");
        add(ModConfigTranslations.PREFIX + "section.gothicafflictions.common.toml", "Common Settings");
        add(ModConfigTranslations.PREFIX + "section.gothicafflictions.common.toml.title", "Gothic Afflictions Common Settings");
        add(ModConfigTranslations.PREFIX + "section.gothicafflictions.server.toml", "World Settings");
        add(ModConfigTranslations.PREFIX + "section.gothicafflictions.server.toml.title", "Gothic Afflictions World Settings");

        configSection("logging", "Logging");
        configOption("verboseCategories", "Verbose Log Categories");
        configOption("startupSummary", "Log Startup Summary");

        configSection("hammer", "Hammers");
        configOption("radius", "Mining Radius");

        configSection("silver", "Silver");
        configOption("undeadDamageBonus", "Bonus Damage Against Undead");
        configOption("rebukeChancePerPiece", "Rebuke Chance per Armor Piece");
        configOption("rebukeWeaknessTicks", "Rebuke Weakness Duration (ticks)");

        configSection("ritualDagger", "Ritual Dagger");
        configOption("witherTicks", "Wither Duration (ticks)");
        configOption("witherAmplifier", "Wither Amplifier");
    }

    private void configSection(String name, String translation) {
        add(ModConfigTranslations.key(name), translation);
        add(ModConfigTranslations.key(name) + ".button", "Edit " + translation + "...");
    }

    private void configOption(String name, String translation) {
        add(ModConfigTranslations.key(name), translation);
    }

    private void item(String path, String translation) {
        add("item." + MOD_ID + "." + path, translation);
    }

    private void block(String path, String translation) {
        add("block." + MOD_ID + "." + path, translation);
    }

    private void entity(String path, String translation) {
        add("entity." + MOD_ID + "." + path, translation);
    }

    private void creativeTab(String path, String translation) {
        add("creativetab." + MOD_ID + "." + path, translation);
    }
}
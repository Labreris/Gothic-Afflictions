package net.larchfen.gothicafflictions.compat.jei;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.registration.IIngredientAliasRegistration;
import net.larchfen.gothicafflictions.block.ModBlocks;
import net.larchfen.gothicafflictions.item.ModItems;
import net.minecraft.world.level.ItemLike;

import java.util.List;

public final class JeiIngredientAliases {

    private JeiIngredientAliases() {
    }

    public static void register(
            IIngredientAliasRegistration registration
    ) {
        registerMaterials(registration);
        registerTools(registration);
        registerArmor(registration);
        registerBlocks(registration);
    }

    private static void registerMaterials(
            IIngredientAliasRegistration registration
    ) {
        addAliases(registration, ModItems.HEMATITE,
                "hematite shard");

        addAliases(registration, ModItems.HEMATITE_POWDER,
                "hematite dust",
                "hematite ground powder");

        addAliases(registration, ModItems.TALCUM_POWDER,
                "talc dust",
                "talcum dust");

        addAliases(registration, ModItems.RAW_SILVER,
                "unrefined silver");

        addAliases(registration, ModItems.GARLIC,
                "garlic bulb");
    }

    private static void registerTools(
            IIngredientAliasRegistration registration
    ) {
        addAliases(registration, ModItems.MORTAR_AND_PESTLE,
                "mortar",
                "pestle",
                "grinder");

        addAliases(registration, ModItems.CHISEL,
                "stone chisel",
                "carving tool");

        addAliases(registration, ModItems.RITUAL_DAGGER,
                "ritual knife",
                "ceremonial dagger");

        addAliases(registration, ModItems.SANGUINITE_SCEPTER,
                "sceptre");
    }

    private static void registerArmor(
            IIngredientAliasRegistration registration
    ) {
        addAliases(registration, ModItems.SILVER_HELMET,
                "silver armor",
                "silver armour");

        addAliases(registration, ModItems.SILVER_CHESTPLATE,
                "silver armor",
                "silver armour");

        addAliases(registration, ModItems.SILVER_LEGGINGS,
                "silver armor",
                "silver armour");

        addAliases(registration, ModItems.SILVER_BOOTS,
                "silver armor",
                "silver armour");
    }

    private static void registerBlocks(
            IIngredientAliasRegistration registration
    ) {
        addAliases(registration, ModBlocks.HEMATITE_PILLAR,
                "column",
                "hematite column",
                "gothic pillar");

        addAliases(registration, ModBlocks.ANCIENT_OAK_LOG,
                "ancient tree",
                "large oak");

        addAliases(registration, ModBlocks.ANCIENT_OAK_WOOD,
                "ancient tree",
                "large oak");
    }

    private static void addAliases(
            IIngredientAliasRegistration registration,
            ItemLike item,
            String... aliases
    ) {
        registration.addAliases(
                VanillaTypes.ITEM_STACK,
                item.asItem().getDefaultInstance(),
                List.of(aliases)
        );
    }
}
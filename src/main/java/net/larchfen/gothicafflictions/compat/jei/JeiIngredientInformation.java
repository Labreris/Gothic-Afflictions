package net.larchfen.gothicafflictions.compat.jei;

import mezz.jei.api.registration.IRecipeRegistration;
import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.item.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import java.util.Arrays;
import java.util.List;

public final class JeiIngredientInformation {

    private static final String PREFIX =
            "jei." + GothicAfflictions.MOD_ID + ".info.";

    private JeiIngredientInformation() {
    }

    public static void register(IRecipeRegistration registration) {
        registerMaterials(registration);
        registerTools(registration);
        registerWeapons(registration);
        registerArmor(registration);
    }

    private static void registerMaterials(
            IRecipeRegistration registration
    ) {
        addInfo(registration, "hematite",
                ModItems.HEMATITE);

        addInfo(registration, "hematite_powder",
                ModItems.HEMATITE_POWDER);

        addInfo(registration, "bloodstone",
                ModItems.BLOODSTONE);

        addInfo(registration, "garlic",
                ModItems.GARLIC);

        addInfo(registration, "garlic_seeds",
                ModItems.GARLIC_SEEDS);
    }

    private static void registerTools(
            IRecipeRegistration registration
    ) {
        addInfo(registration, "mortar_and_pestle",
                ModItems.MORTAR_AND_PESTLE);

        addInfo(registration, "chisel",
                ModItems.CHISEL);

        addInfo(registration, "silver_held_item",
                ModItems.SILVER_PICKAXE,
                ModItems.SILVER_AXE,
                ModItems.SILVER_SHOVEL,
                ModItems.SILVER_HOE,
                ModItems.SILVER_HAMMER);
    }

    private static void registerWeapons(
            IRecipeRegistration registration
    ) {
        addInfo(registration, "silver_held_item",
                ModItems.SILVER_SWORD);

        addInfo(registration, "ritual_dagger",
                ModItems.RITUAL_DAGGER);
    }

    private static void registerArmor(
            IRecipeRegistration registration
    ) {
        addInfo(registration, "silver_armor",
                ModItems.SILVER_HELMET,
                ModItems.SILVER_CHESTPLATE,
                ModItems.SILVER_LEGGINGS,
                ModItems.SILVER_BOOTS);
    }

    private static void addInfo(
            IRecipeRegistration registration,
            String path,
            ItemLike... items
    ) {
        List<ItemStack> stacks = Arrays.stream(items)
                .map(item -> item.asItem().getDefaultInstance())
                .toList();

        registration.addItemStackInfo(
                stacks,
                Component.translatable(PREFIX + path)
        );
    }
}
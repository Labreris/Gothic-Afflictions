package net.larchfen.gothicafflictions.compat.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IIngredientAliasRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.larchfen.gothicafflictions.GothicAfflictions;
import net.minecraft.resources.ResourceLocation;

@JeiPlugin
public final class GothicJeiPlugin implements IModPlugin {

    private static final ResourceLocation UID =
            ResourceLocation.fromNamespaceAndPath(
                    GothicAfflictions.MOD_ID,
                    "jei_plugin"
            );

    @Override
    public ResourceLocation getPluginUid() {
        return UID;
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        JeiIngredientInformation.register(registration);
    }

    @Override
    public void registerIngredientAliases(IIngredientAliasRegistration registration) {
        JeiIngredientAliases.register(registration);
    }
}

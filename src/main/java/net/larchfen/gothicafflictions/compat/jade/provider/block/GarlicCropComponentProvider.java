package net.larchfen.gothicafflictions.compat.jade.provider.block;

import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.block.custom.GarlicCropBlock;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum GarlicCropComponentProvider implements IBlockComponentProvider {

    INSTANCE;

    private static final ResourceLocation UID =
            ResourceLocation.fromNamespaceAndPath(GothicAfflictions.MOD_ID, "garlic_crop_information");

    private static final String PREFIX =
            "jade." + GothicAfflictions.MOD_ID + ".";

    @Override
    public ResourceLocation getUid() {
        return UID;
    }

    @Override
    public void appendTooltip(
            ITooltip tooltip,
            BlockAccessor accessor,
            IPluginConfig config
    ) {
        if (!accessor.showDetails()) {
            return;
        }

        BlockState state = accessor.getBlockState();

        if (!state.hasProperty(GarlicCropBlock.AGE)) {
            return;
        }

        int age = state.getValue(GarlicCropBlock.AGE);

        int maxAge = GarlicCropBlock.AGE.getPossibleValues()
                .stream()
                .mapToInt(Integer::intValue)
                .max()
                .orElse(3);

        ChatFormatting color = age >= maxAge
                ? ChatFormatting.GREEN
                : ChatFormatting.YELLOW;

        Component stage = Component.literal(
                (age + 1) + "/" + (maxAge + 1)
        ).withStyle(color);

        tooltip.add(Component.translatable(
                PREFIX + "garlic.growth_stage",
                stage
        ));
    }
}
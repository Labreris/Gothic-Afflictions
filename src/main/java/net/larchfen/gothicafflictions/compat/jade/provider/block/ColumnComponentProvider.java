package net.larchfen.gothicafflictions.compat.jade.provider.block;

import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.block.ModBlocks;
import net.larchfen.gothicafflictions.block.custom.properties.ColumnType;
import net.larchfen.gothicafflictions.block.custom.properties.LargeDiscType;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

import java.util.Locale;

public enum ColumnComponentProvider implements IBlockComponentProvider {

    INSTANCE;

    private static final ResourceLocation UID =
            ResourceLocation.fromNamespaceAndPath(GothicAfflictions.MOD_ID, "column_information");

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
        BlockState state = accessor.getBlockState();

        if (!state.is(ModBlocks.HEMATITE_PILLAR.get()) &&
            !state.is(ModBlocks.ANCIENT_OAK_LOG.get())
        ) {
            return;
        }

        if (!accessor.showDetails()) {
            return;
        }

        appendSection(tooltip, state);
        appendAxis(tooltip, state);
    }

    private void appendSection(
            ITooltip tooltip,
            BlockState state
    ) {
        for (Comparable<?> value : state.getValues().values()) {
            if (value instanceof ColumnType columnType) {
                tooltip.add(Component.translatable(
                        PREFIX + "column.section",
                        Component.translatable(PREFIX + "column.type." + columnType.name().toLowerCase(Locale.ROOT)).withStyle(ChatFormatting.GOLD)
                ));

                return;
            }

            if (value instanceof LargeDiscType discType) {
                tooltip.add(Component.translatable(
                        PREFIX + "trunk.section",
                        Component.translatable(PREFIX + "trunk.type." + discType.name().toLowerCase(Locale.ROOT)).withStyle(ChatFormatting.GOLD)
                ));

                return;
            }
        }
    }

    private void appendAxis(
            ITooltip tooltip,
            BlockState state
    ) {
        if (!state.hasProperty(BlockStateProperties.AXIS)) {
            return;
        }

        String axis = state
                .getValue(BlockStateProperties.AXIS)
                .getSerializedName();

        tooltip.add(Component.translatable(
                PREFIX + "column.axis",
                Component.literal(axis.toUpperCase(Locale.ROOT)).withStyle(ChatFormatting.AQUA)
        ));
    }
}
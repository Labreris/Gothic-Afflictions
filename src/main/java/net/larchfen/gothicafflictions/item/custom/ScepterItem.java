package net.larchfen.gothicafflictions.item.custom;

import net.larchfen.gothicafflictions.util.ModLogger;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Map;

public class ScepterItem extends SwordItem {
    public ScepterItem(Tier tier, Properties properties) {
        super(tier, properties);
    }

    private static final Map<Block, Block> TESTING_MAP =
            Map.of(
                    Blocks.AIR, Blocks.AIR
            );

    /** Legacy shared prototype stance; not yet connected to a per-stack mechanic. */
    public static Boolean Stance = false;

    @Override
    public InteractionResult useOn(UseOnContext context) {
        //noinspection resource
        Level level = context.getLevel();
        Block clickedBlock = level.getBlockState(context.getClickedPos()).getBlock();

        if(TESTING_MAP.containsKey(clickedBlock)) {
            if (!level.isClientSide()) {
                Stance = !Boolean.TRUE.equals(Stance);
                ModLogger.ITEM.debug("Prototype scepter stance changed to {}", Stance);
            }
        }
        return InteractionResult.SUCCESS;
    }
}

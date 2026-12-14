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

/** Prototype scepter; the stance toggle is not yet connected to a per-stack mechanic. */
public class ScepterItem extends SwordItem {
    private static final Map<Block, Block> TESTING_MAP = Map.of(Blocks.AIR, Blocks.AIR);

    /** Shared prototype stance for every scepter; move to a data component when the mechanic is built. */
    private static boolean prototypeStance = false;

    public ScepterItem(Tier tier, Properties properties) {
        super(tier, properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        //noinspection resource
        Level level = context.getLevel();
        Block clickedBlock = level.getBlockState(context.getClickedPos()).getBlock();

        if (TESTING_MAP.containsKey(clickedBlock) && !level.isClientSide()) {
            prototypeStance = !prototypeStance;
            ModLogger.ITEM.debug("Prototype scepter stance changed to {}", prototypeStance);
        }
        return InteractionResult.SUCCESS;
    }
}

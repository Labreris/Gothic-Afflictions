package net.larchfen.gothicafflictions.item.custom;

import net.larchfen.gothicafflictions.block.ModBlocks;
import net.larchfen.gothicafflictions.component.ModDataComponents;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.network.chat.Component;

import java.util.List;
import java.util.Map;

/** Converts supported blocks into decorative variants and records the last changed position. */
public class ChiselItem extends Item {
    public ChiselItem(Properties properties) {
        super(properties);
    }

    /** Delays registry access until a chisel is actually used. */
    private static final class Transformations {
        private static final Map<Block, Block> CHISEL_MAP = Map.of(
                Blocks.STONE, Blocks.STONE_BRICKS,
                Blocks.END_STONE, Blocks.END_STONE_BRICKS,
                Blocks.END_STONE_BRICKS, Blocks.END_STONE,
                Blocks.DEEPSLATE, Blocks.DEEPSLATE_BRICKS,
                Blocks.DEEPSLATE_BRICKS, Blocks.CHISELED_DEEPSLATE,
                ModBlocks.HEMATITE_ORE.get(), ModBlocks.CHISELED_POLISHED_HEMATITE.get()
        );
    }

    /** Performs mutations only on the logical server; unsupported blocks remain interactable. */
    @Override
    public InteractionResult useOn(UseOnContext context) {
        //noinspection resource
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Block original = level.getBlockState(pos).getBlock();
        Block replacement = Transformations.CHISEL_MAP.get(original);
        if (replacement == null) {
            return InteractionResult.PASS;
        }
        if (!(level instanceof ServerLevel serverLevel)) {
            return InteractionResult.SUCCESS;
        }
        Player player = context.getPlayer();
        if (player != null && (!player.mayBuild() || !serverLevel.mayInteract(player, pos))) {
            return InteractionResult.FAIL;
        }
        if (!serverLevel.setBlockAndUpdate(pos, replacement.defaultBlockState())) {
            ModLogger.ITEM.debug("Chisel could not replace block at {}", pos);
            return InteractionResult.FAIL;
        }
        ItemStack stack = context.getItemInHand();
        stack.set(ModDataComponents.COORDINATES, pos);
        EquipmentSlot slot = LivingEntity.getSlotForHand(context.getHand());
        stack.hurtAndBreak(1, serverLevel, player, item -> {
            if (player != null) {
                player.onEquippedItemBroken(item, slot);
            }
        });
        serverLevel.playSound(null, pos, SoundEvents.GRINDSTONE_USE, SoundSource.BLOCKS);
        ModLogger.ITEM.debug("Chiseled {} into {} at {}", original, replacement, pos);
        return InteractionResult.CONSUME;
    }

    @Override
    public void appendHoverText(
            ItemStack stack,
            TooltipContext context,
            List<Component> tooltipComponents,
            TooltipFlag tooltipFlag
    ) {
        BlockPos lastPosition = stack.get(ModDataComponents.COORDINATES);
        if (lastPosition != null) {
            tooltipComponents.add(Component.literal("Last block changed at " + lastPosition));
        }
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}

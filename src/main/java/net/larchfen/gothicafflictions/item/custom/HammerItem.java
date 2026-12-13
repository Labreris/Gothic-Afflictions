package net.larchfen.gothicafflictions.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

/** Selects a square mining plane perpendicular to the targeted block face. */
public class HammerItem extends DiggerItem {
    private static final double TRACE_DISTANCE = 6.0D;

    public HammerItem(Tier tier, Properties properties) {
        super(tier, BlockTags.MINEABLE_WITH_PICKAXE, properties);
    }

    /**
     * Selects candidate positions, including the center, without modifying the world.
     *
     * @param range radius of the square in blocks
     * @param origin center of the square
     * @param player player whose view determines the plane
     * @return candidate positions, or an empty list on a miss or negative range
     */
    public static List<BlockPos> getBlocksToBeDestroyed(int range, BlockPos origin, ServerPlayer player) {
        if (range < 0) {
            return List.of();
        }
        BlockHitResult hit = traceTarget(player);
        if (hit.getType() == HitResult.Type.MISS) {
            return List.of();
        }
        return collectMiningPositions(range, origin, hit.getDirection().getAxis());
    }

    /** The player's level is borrowed from Minecraft and must never be closed here. */
    private static BlockHitResult traceTarget(ServerPlayer player) {
        Vec3 start = player.getEyePosition(1.0F);
        Vec3 end = start.add(player.getViewVector(1.0F).scale(TRACE_DISTANCE));
        //noinspection resource
        return player.level().clip(new ClipContext(start, end, ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE, player));
    }

    /** Keeps the face-normal axis fixed while preserving the original traversal order. */
    private static List<BlockPos> collectMiningPositions(int range, BlockPos origin, Direction.Axis axis) {
        int diameter = range * 2 + 1;
        List<BlockPos> positions = new ArrayList<>(diameter * diameter);
        for (int first = -range; first <= range; first++) {
            for (int second = -range; second <= range; second++) {
                positions.add(switch (axis) {
                    case X -> origin.offset(0, second, first);
                    case Y -> origin.offset(first, 0, second);
                    case Z -> origin.offset(first, second, 0);
                });
            }
        }
        return positions;
    }
}

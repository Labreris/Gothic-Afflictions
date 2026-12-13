package net.larchfen.gothicafflictions.block.custom;

import net.larchfen.gothicafflictions.block.ModBlocks;
import net.larchfen.gothicafflictions.block.custom.properties.LargeDiscType;
import net.larchfen.gothicafflictions.block.custom.properties.ModBlockStateProperties;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.neoforged.neoforge.common.ItemAbility;
import org.jetbrains.annotations.Nullable;

/** Resolves ancient oak cross-section textures from neighboring log blocks. */
public class WideColumnBlock extends ModFlammableRotatedPillarBlock {
    public static final EnumProperty<Direction.Axis> AXIS = BlockStateProperties.AXIS;
    public static final EnumProperty<LargeDiscType> TYPE = ModBlockStateProperties.LARGE_DISC_TYPE;

    public WideColumnBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(TYPE, LargeDiscType.NONE));
    }

    /** Rotates the authored cross-section texture along with the pillar axis. */
    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        state = super.rotate(state, rotation);

        return switch (rotation) {
            case NONE -> state;

            case CLOCKWISE_90 ->
                    state.setValue(TYPE, rotateClockwise90(state.getValue(TYPE)));

            case CLOCKWISE_180 ->
                    state.setValue(TYPE, rotate180(state.getValue(TYPE)));

            case COUNTERCLOCKWISE_90 ->
                    state.setValue(TYPE, rotateCounterClockwise90(state.getValue(TYPE)));
        };
    }
    //Helper method for turning the directional types into what they need to be on a rotation
    private static LargeDiscType rotateCounterClockwise90(LargeDiscType type) {
        return switch (type) {
            case NW_CORNER -> LargeDiscType.NE_CORNER;
            case NORTH_SIDE -> LargeDiscType.EAST_SIDE;
            case NE_CORNER -> LargeDiscType.SE_CORNER;

            case EAST_SIDE -> LargeDiscType.SOUTH_SIDE;
            case SE_CORNER -> LargeDiscType.SW_CORNER;

            case SOUTH_SIDE -> LargeDiscType.WEST_SIDE;
            case SW_CORNER -> LargeDiscType.NW_CORNER;

            case WEST_SIDE -> LargeDiscType.NORTH_SIDE;

            case MIDDLE, NONE -> type;
        };
    }
    //Helper method for turning the directional types into what they need to be on a rotation
    private static LargeDiscType rotate180(LargeDiscType type) {
        return switch (type) {
            case NW_CORNER -> LargeDiscType.SE_CORNER;
            case NORTH_SIDE -> LargeDiscType.SOUTH_SIDE;
            case NE_CORNER -> LargeDiscType.SW_CORNER;

            case EAST_SIDE -> LargeDiscType.WEST_SIDE;
            case SE_CORNER -> LargeDiscType.NW_CORNER;

            case SOUTH_SIDE -> LargeDiscType.NORTH_SIDE;
            case SW_CORNER -> LargeDiscType.NE_CORNER;

            case WEST_SIDE -> LargeDiscType.EAST_SIDE;

            case MIDDLE, NONE -> type;
        };
    }
    //Helper method for turning the directional types into what they need to be on a rotation
    private static LargeDiscType rotateClockwise90(LargeDiscType type) {
        return switch (type) {
            case NW_CORNER -> LargeDiscType.SW_CORNER;
            case NORTH_SIDE -> LargeDiscType.WEST_SIDE;
            case NE_CORNER -> LargeDiscType.NW_CORNER;

            case EAST_SIDE -> LargeDiscType.NORTH_SIDE;
            case SE_CORNER -> LargeDiscType.NE_CORNER;

            case SOUTH_SIDE -> LargeDiscType.EAST_SIDE;
            case SW_CORNER -> LargeDiscType.SE_CORNER;

            case WEST_SIDE -> LargeDiscType.SOUTH_SIDE;

            case MIDDLE, NONE -> type;
        };
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        //noinspection resource
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Direction.Axis axis = context.getClickedFace().getAxis();
        BlockState state = this.defaultBlockState().setValue(AXIS, axis);

        state = state.setValue(
                TYPE,
                getType(level, pos, ModBlocks.HEARTWOOD_LOG.get(), ModBlocks.ANCIENT_OAK_LOG.get(), context));
        if (!level.isClientSide()) {
            ModLogger.BLOCK.trace("Resolved wide column at {} to {} on axis {}", pos, state.getValue(TYPE), axis);
        }
        return state;
    }

    /**
     * The legacy texture lookup tables are indexed by x, then z, then y, skipping
     * the origin. Plane tables contain only offsets perpendicular to the log axis.
     * Keeping them static avoids allocating fifteen arrays on every placement.
     */
    // 3x3 PLACEMENT
    private static final LargeDiscType[] RELATIVE_POSITIONS_Y = {
            LargeDiscType.NE_CORNER, LargeDiscType.EAST_SIDE, LargeDiscType.SE_CORNER,
            LargeDiscType.NORTH_SIDE,                         LargeDiscType.SOUTH_SIDE,
            LargeDiscType.NW_CORNER, LargeDiscType.WEST_SIDE, LargeDiscType.SW_CORNER,
    };

    private static final LargeDiscType[] RELATIVE_POSITIONS_X = {
            LargeDiscType.NE_CORNER, LargeDiscType.EAST_SIDE, LargeDiscType.SE_CORNER,
            LargeDiscType.NORTH_SIDE,                         LargeDiscType.SOUTH_SIDE,
            LargeDiscType.NW_CORNER, LargeDiscType.WEST_SIDE, LargeDiscType.SW_CORNER,
    };

    private static final LargeDiscType[] RELATIVE_POSITIONS_Z = {
            LargeDiscType.SE_CORNER,    LargeDiscType.EAST_SIDE, LargeDiscType.NE_CORNER,
            LargeDiscType.SOUTH_SIDE,                            LargeDiscType.NORTH_SIDE,
            LargeDiscType.SW_CORNER,    LargeDiscType.WEST_SIDE, LargeDiscType.NW_CORNER,
    };
    // 2x2 PLACEMENT (corners)
    private static final LargeDiscType[] CORNER_POSITIONS_Y_SW = {
            LargeDiscType.NE_CORNER, LargeDiscType.NE_CORNER, LargeDiscType.NE_CORNER,
            LargeDiscType.SE_CORNER, LargeDiscType.SE_CORNER, LargeDiscType.SE_CORNER,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NW_CORNER, LargeDiscType.NW_CORNER, LargeDiscType.NW_CORNER,
            LargeDiscType.SW_CORNER,                          LargeDiscType.SW_CORNER,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE
    };

    private static final LargeDiscType[] CORNER_POSITIONS_Y_SE = {
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NE_CORNER, LargeDiscType.NE_CORNER, LargeDiscType.NE_CORNER,
            LargeDiscType.SE_CORNER,                          LargeDiscType.SE_CORNER,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NW_CORNER, LargeDiscType.NW_CORNER, LargeDiscType.NW_CORNER,
            LargeDiscType.SW_CORNER, LargeDiscType.SW_CORNER, LargeDiscType.SW_CORNER,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE
    };

    private static final LargeDiscType[] CORNER_POSITIONS_Y_NW = {
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NE_CORNER, LargeDiscType.NE_CORNER, LargeDiscType.NE_CORNER,
            LargeDiscType.SE_CORNER, LargeDiscType.SE_CORNER, LargeDiscType.SE_CORNER,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NW_CORNER,                          LargeDiscType.NW_CORNER,
            LargeDiscType.SW_CORNER, LargeDiscType.SW_CORNER, LargeDiscType.SW_CORNER,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE
    };

    private static final LargeDiscType[] CORNER_POSITIONS_Y_NE = {
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NE_CORNER,                          LargeDiscType.NE_CORNER,
            LargeDiscType.SE_CORNER, LargeDiscType.SE_CORNER, LargeDiscType.SE_CORNER,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NE_CORNER, LargeDiscType.NE_CORNER, LargeDiscType.NE_CORNER,
            LargeDiscType.SW_CORNER, LargeDiscType.SW_CORNER, LargeDiscType.SW_CORNER
    };

    private static final LargeDiscType[] CORNER_POSITIONS_X_SW = {
            LargeDiscType.NE_CORNER, LargeDiscType.SE_CORNER, LargeDiscType.NONE,
            LargeDiscType.NW_CORNER, LargeDiscType.SW_CORNER, LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NE_CORNER, LargeDiscType.SE_CORNER, LargeDiscType.NONE,
            LargeDiscType.NW_CORNER,                          LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NE_CORNER, LargeDiscType.SE_CORNER, LargeDiscType.NONE,
            LargeDiscType.NW_CORNER, LargeDiscType.SW_CORNER, LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE
    };

    private static final LargeDiscType[] CORNER_POSITIONS_X_SE = {
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NE_CORNER, LargeDiscType.SE_CORNER, LargeDiscType.NONE,
            LargeDiscType.NW_CORNER, LargeDiscType.SW_CORNER, LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NE_CORNER,                          LargeDiscType.NONE,
            LargeDiscType.NW_CORNER, LargeDiscType.SW_CORNER, LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NE_CORNER, LargeDiscType.SE_CORNER, LargeDiscType.NONE,
            LargeDiscType.NW_CORNER, LargeDiscType.SW_CORNER, LargeDiscType.NONE,
    };

    private static final LargeDiscType[] CORNER_POSITIONS_X_NW = {
            LargeDiscType.NONE, LargeDiscType.NE_CORNER, LargeDiscType.SE_CORNER,
            LargeDiscType.NONE, LargeDiscType.NW_CORNER, LargeDiscType.SW_CORNER,
            LargeDiscType.NONE, LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE, LargeDiscType.NE_CORNER, LargeDiscType.SE_CORNER,
            LargeDiscType.NONE,                          LargeDiscType.SW_CORNER,
            LargeDiscType.NONE, LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE, LargeDiscType.NE_CORNER, LargeDiscType.SE_CORNER,
            LargeDiscType.NONE, LargeDiscType.NW_CORNER, LargeDiscType.SW_CORNER,
            LargeDiscType.NONE, LargeDiscType.NONE,      LargeDiscType.NONE,
    };

    private static final LargeDiscType[] CORNER_POSITIONS_X_NE = {
            LargeDiscType.NONE, LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE, LargeDiscType.NE_CORNER, LargeDiscType.SE_CORNER,
            LargeDiscType.NONE, LargeDiscType.NW_CORNER, LargeDiscType.SW_CORNER,
            LargeDiscType.NONE, LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE,                          LargeDiscType.SE_CORNER,
            LargeDiscType.NONE, LargeDiscType.NW_CORNER, LargeDiscType.SW_CORNER,
            LargeDiscType.NONE, LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE, LargeDiscType.NE_CORNER, LargeDiscType.SE_CORNER,
            LargeDiscType.NONE, LargeDiscType.NW_CORNER, LargeDiscType.SW_CORNER,
    };

    private static final LargeDiscType[] CORNER_POSITIONS_Z_SW = {
            LargeDiscType.NONE,     LargeDiscType.SE_CORNER, LargeDiscType.NE_CORNER,
            LargeDiscType.NONE,     LargeDiscType.SE_CORNER, LargeDiscType.NE_CORNER,
            LargeDiscType.NONE,     LargeDiscType.SE_CORNER, LargeDiscType.NE_CORNER,
            LargeDiscType.NONE,     LargeDiscType.SW_CORNER, LargeDiscType.NW_CORNER,
            LargeDiscType.NONE,                              LargeDiscType.NW_CORNER,
            LargeDiscType.NONE,     LargeDiscType.SW_CORNER, LargeDiscType.NW_CORNER,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,

    };

    private static final LargeDiscType[] CORNER_POSITIONS_Z_SE = {
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE,      LargeDiscType.SE_CORNER, LargeDiscType.NE_CORNER,
            LargeDiscType.NONE,                               LargeDiscType.NE_CORNER,
            LargeDiscType.NONE,      LargeDiscType.SE_CORNER, LargeDiscType.NE_CORNER,
            LargeDiscType.NONE, LargeDiscType.SW_CORNER, LargeDiscType.NW_CORNER,
            LargeDiscType.NONE, LargeDiscType.SW_CORNER, LargeDiscType.NW_CORNER,
            LargeDiscType.NONE, LargeDiscType.SW_CORNER, LargeDiscType.NW_CORNER
    };

    private static final LargeDiscType[] CORNER_POSITIONS_Z_NW = {
            LargeDiscType.SE_CORNER, LargeDiscType.NE_CORNER, LargeDiscType.NONE,
            LargeDiscType.SE_CORNER, LargeDiscType.NE_CORNER, LargeDiscType.NONE,
            LargeDiscType.SE_CORNER, LargeDiscType.NE_CORNER, LargeDiscType.NONE,
            LargeDiscType.SW_CORNER, LargeDiscType.NW_CORNER, LargeDiscType.NONE,
            LargeDiscType.SW_CORNER,                          LargeDiscType.NONE,
            LargeDiscType.SW_CORNER, LargeDiscType.NW_CORNER, LargeDiscType.NONE,
            LargeDiscType.NONE, LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE, LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE, LargeDiscType.NONE,      LargeDiscType.NONE,
    };

    private static final LargeDiscType[] CORNER_POSITIONS_Z_NE = {
            LargeDiscType.NONE, LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE, LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.NONE, LargeDiscType.NONE,      LargeDiscType.NONE,
            LargeDiscType.SE_CORNER, LargeDiscType.NE_CORNER, LargeDiscType.NONE,
            LargeDiscType.SE_CORNER,                          LargeDiscType.NONE,
            LargeDiscType.SE_CORNER, LargeDiscType.NE_CORNER, LargeDiscType.NONE,
            LargeDiscType.SW_CORNER, LargeDiscType.NW_CORNER, LargeDiscType.NONE,
            LargeDiscType.SW_CORNER, LargeDiscType.NW_CORNER, LargeDiscType.NONE,
            LargeDiscType.SW_CORNER, LargeDiscType.NW_CORNER, LargeDiscType.NONE,
    };


    /**
     * Reads each requested neighbor exactly once, preserving the original iteration order.
     *
     * @param axis 1 for Y, 2 for X, 3 for Z, or any other value for all 26 neighbors
     */
    public BlockState[] getSurroundingNeighbors(Level level, BlockPos pos, int axis) {
        boolean planeOnly = axis >= 1 && axis <= 3;
        BlockState[] neighbors = new BlockState[planeOnly ? 8 : 26];
        int index = 0;
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                for (int y = -1; y <= 1; y++) {
                    if (x == 0 && y == 0 && z == 0) {
                        continue;
                    }
                    if ((axis == 1 && y != 0) || (axis == 2 && x != 0) || (axis == 3 && z != 0)) {
                        continue;
                    }
                    neighbors[index++] = level.getBlockState(cursor.setWithOffset(pos, x, y, z));
                }
            }
        }
        return neighbors;
    }

    /**
     * Prefers an aligned heartwood center over an aligned corner log. All matching
     * neighbors retain their original precedence, including a corner mapping to NONE.
     */
    public LargeDiscType getType(Level level, BlockPos pos, Block centerBlock, Block sideBlock,
                                 BlockPlaceContext context) {
        Direction.Axis axis = context.getClickedFace().getAxis();
        BlockState[] neighbors = getSurroundingNeighbors(level, pos, 0);
        LargeDiscType[] plane = switch (axis) {
            case X -> RELATIVE_POSITIONS_X;
            case Y -> RELATIVE_POSITIONS_Y;
            case Z -> RELATIVE_POSITIONS_Z;
        };
        int index = 0;
        int planeIndex = 0;
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                for (int y = -1; y <= 1; y++) {
                    if (x == 0 && y == 0 && z == 0) {
                        continue;
                    }
                    BlockState neighbor = neighbors[index++];
                    boolean inPlane = switch (axis) {
                        case X -> x == 0;
                        case Y -> y == 0;
                        case Z -> z == 0;
                    };
                    if (!inPlane) {
                        continue;
                    }
                    if (neighbor.is(centerBlock) && (axis == Direction.Axis.Z || !neighbor.is(sideBlock))
                            && neighbor.getValue(AXIS) == axis) {
                        return plane[planeIndex];
                    }
                    planeIndex++;
                }
            }
        }
        for (int i = 0; i < neighbors.length; i++) {
            BlockState neighbor = neighbors[i];
            if (neighbor.is(centerBlock) || !neighbor.is(sideBlock) || neighbor.getValue(AXIS) != axis) {
                continue;
            }
            LargeDiscType[] corners = cornerTable(axis, neighbor.getValue(TYPE));
            if (corners != null) {
                return corners[i];
            }
        }
        return LargeDiscType.NONE;
    }

    /** Returns the legacy 2x2 texture mapping for a corner; other disc types are not anchors. */
    private static LargeDiscType[] cornerTable(Direction.Axis axis, LargeDiscType type) {
        return switch (axis) {
            case X -> switch (type) {
                case NE_CORNER -> CORNER_POSITIONS_X_NE;
                case NW_CORNER -> CORNER_POSITIONS_X_NW;
                case SE_CORNER -> CORNER_POSITIONS_X_SE;
                case SW_CORNER -> CORNER_POSITIONS_X_SW;
                default -> null;
            };
            case Y -> switch (type) {
                case NE_CORNER -> CORNER_POSITIONS_Y_NE;
                case NW_CORNER -> CORNER_POSITIONS_Y_NW;
                case SE_CORNER -> CORNER_POSITIONS_Y_SE;
                case SW_CORNER -> CORNER_POSITIONS_Y_SW;
                default -> null;
            };
            case Z -> switch (type) {
                case NE_CORNER -> CORNER_POSITIONS_Z_NE;
                case NW_CORNER -> CORNER_POSITIONS_Z_NW;
                case SE_CORNER -> CORNER_POSITIONS_Z_SE;
                case SW_CORNER -> CORNER_POSITIONS_Z_SW;
                default -> null;
            };
        };
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(TYPE, AXIS);
    }

    @Override
    public @Nullable BlockState getToolModifiedState(BlockState state, UseOnContext context, ItemAbility itemAbility, boolean simulate) {

        if(context.getItemInHand().getItem() instanceof AxeItem) {
            if(state.is(ModBlocks.ANCIENT_OAK_LOG)) {
                return Blocks.STRIPPED_OAK_LOG.defaultBlockState().setValue(AXIS, state.getValue(AXIS));
            }
        }

        return super.getToolModifiedState(state, context, itemAbility, simulate);
    }
}

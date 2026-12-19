package com.redfu.triturador;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

public class CrusherBlock extends HorizontalDirectionalBlock implements EntityBlock {
    public final int tier;
    /** 0 = dormindo, 1..8 = acordando devagar, 9 = mastigando. */
    public static final IntegerProperty STAGE = IntegerProperty.create("stage", 0, 9);
    /** Frame da mastigação (0..7), só usado no stage 9. */
    public static final IntegerProperty CHEW_FRAME = IntegerProperty.create("chew_frame", 0, 7);
    /** Duração do ciclo de mastigação em ticks, por tier. */
    public static final int[] CHEW_CYCLE = {16, 14, 11, 12, 14, 12};
    public static final int[] BASE = {2, 2, 3, 3, 4, 6};
    public static final float[] BONUS_CHANCE = {0.25F, 0.60F, 0.75F, 0.50F, 0.75F, 1.00F};
    public static final int[] BONUS = {1, 1, 1, 1, 2, 3};
    public static final int[] TICKS = {60, 40, 35, 30, 20, 10};

    public CrusherBlock(int tier, Properties properties) {
        super(properties);
        this.tier = tier;
        registerDefaultState(stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(STAGE, 0).setValue(CHEW_FRAME, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, STAGE, CHEW_FRAME);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        // A cara fica sempre virada para o jogador que colocou o bloco.
        Direction facing = context.getPlayer() != null
                ? context.getPlayer().getDirection().getOpposite()
                : Direction.NORTH;
        return defaultBlockState().setValue(FACING, facing).setValue(STAGE, 0).setValue(CHEW_FRAME, 0);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CrusherBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide()) return null;
        return (lvl, pos, st, be) -> ((CrusherBlockEntity) be).tick(lvl, pos, st);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos,
                                               Player player, BlockHitResult hit) {
        if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer
                && level.getBlockEntity(pos) instanceof CrusherBlockEntity crusher) {
            serverPlayer.openMenu(crusher);
        }
        return InteractionResult.SUCCESS;
    }
}

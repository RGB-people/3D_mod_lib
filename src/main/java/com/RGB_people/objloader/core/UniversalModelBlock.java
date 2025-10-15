package com.RGB_people.threedmodellib.core;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import com.RGB_people.threedmodellib.animation.ActionAnimationSystem;

public class UniversalModelBlock extends Block implements EntityBlock {
    private final String modelPath;
    private final String texturePath;

    public UniversalModelBlock(Properties properties, String modelPath, String texturePath) {
        super(properties);
        this.modelPath = modelPath;
        this.texturePath = texturePath;
    }

    // Удаляем аннотацию @Override и используем правильный метод
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide()) {
            ActionAnimationSystem.triggerAction(pos, level, "right_click", player);
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new UniversalModelBlockEntity(pos, state);
    }

    public String getModelPath() { return modelPath; }
    public String getTexturePath() { return texturePath; }

    public static class UniversalModelBlockEntity extends BlockEntity {
        public UniversalModelBlockEntity(BlockPos pos, BlockState state) {
            super(BlockEntityType.SIGN, pos, state);
        }
    }
}

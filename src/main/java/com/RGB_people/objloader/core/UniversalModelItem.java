package com.RGB_people.threedmodellib.core;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import com.RGB_people.threedmodellib.animation.ActionAnimationSystem;

public class UniversalModelItem extends Item {
    private final String modelPath;
    private final String texturePath;

    public UniversalModelItem(Properties properties, String modelPath, String texturePath) {
        super(properties);
        this.modelPath = modelPath;
        this.texturePath = texturePath;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            ActionAnimationSystem.triggerAction(stack, "right_click", player);
        }

        return InteractionResultHolder.success(stack);
    }

    public String getModelPath() { return modelPath; }
    public String getTexturePath() { return texturePath; }
}

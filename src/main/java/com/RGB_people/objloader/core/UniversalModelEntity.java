package com.RGB_people.threedmodellib.core;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;
import net.minecraft.nbt.CompoundTag;
import com.RGB_people.threedmodellib.animation.ActionAnimationSystem;

public class UniversalModelEntity extends PathfinderMob {
    private String currentAnimation = "idle";

    public UniversalModelEntity(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public void tick() {
        super.tick();
        updateAnimations();
    }

    protected void updateAnimations() {
        // Basic animation logic
        if (getHealth() <= 0 && !currentAnimation.equals("death")) {
            playAnimation("death");
        } else if (getDeltaMovement().lengthSqr() > 0.003 && !currentAnimation.equals("walk")) {
            playAnimation("walk");
        } else if (getDeltaMovement().lengthSqr() <= 0.003 && !currentAnimation.equals("idle")) {
            playAnimation("idle");
        }
    }

    public void playAnimation(String animationName) {
        if (!currentAnimation.equals(animationName)) {
            currentAnimation = animationName;
            ActionAnimationSystem.triggerAction(this, animationName);
        }
    }

    public String getCurrentAnimation() {
        return currentAnimation;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putString("CurrentAnimation", currentAnimation);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        currentAnimation = compound.getString("CurrentAnimation");
    }
}

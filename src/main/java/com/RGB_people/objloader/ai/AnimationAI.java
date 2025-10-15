package com.RGB_people.threedmodellib.ai;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import com.RGB_people.threedmodellib.animation.ActionAnimationSystem;

public class AnimationAI extends Goal implements CustomAI {
    private final Mob entity;
    private int animationCooldown = 0;

    public AnimationAI(Mob entity) {
        this.entity = entity;
    }

    @Override
    public void setupAI() {
        System.out.println("Animation AI setup for: " + entity.getName().getString());
    }

    @Override
    public boolean canUse() {
        return animationCooldown <= 0;
    }

    @Override
    public void tick() {
        if (animationCooldown-- <= 0) {
            // Trigger random idle animation occasionally
            if (entity.getRandom().nextFloat() < 0.02f) { // 2% chance per tick
                ActionAnimationSystem.triggerAction(entity, "idle_special");
                animationCooldown = 100; // 5 second cooldown
            }
        }
    }

    @Override
    public void onUpdate() {
        // Additional update logic
    }
}

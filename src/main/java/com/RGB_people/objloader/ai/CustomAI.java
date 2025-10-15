package com.RGB_people.threedmodellib.ai;

import net.minecraft.world.entity.Mob;

public interface CustomAI {
    void setupAI();
    void onUpdate();
    default void onTargetChanged(Mob target) {}
    default boolean shouldExecute() { return true; }
    default boolean shouldContinueExecuting() { return true; }
}

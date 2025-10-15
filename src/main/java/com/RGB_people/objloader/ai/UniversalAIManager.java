package com.RGB_people.threedmodellib.ai;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import java.lang.reflect.Constructor;
import java.util.function.Predicate;

public class UniversalAIManager {
    private final String aiClass;
    private final String[] goals;
    private final String[] targets;

    public UniversalAIManager(String aiClass, String[] goals, String[] targets) {
        this.aiClass = aiClass;
        this.goals = goals;
        this.targets = targets;
    }

    public void applyTo(Mob entity) {
        // Clear existing AI
        Predicate<Goal> alwaysTrue = goal -> true;
        entity.goalSelector.removeAllGoals(alwaysTrue);
        entity.targetSelector.removeAllGoals(alwaysTrue);

        // Apply custom AI
        if (!aiClass.isEmpty()) {
            applyCustomAI(entity);
        }

        // Apply goals
        applyGoals(entity);
        applyTargets(entity);
    }

    private void applyCustomAI(Mob entity) {
        try {
            Class<?> clazz = Class.forName(aiClass);
            Constructor<?> constructor = clazz.getConstructor(Mob.class);
            CustomAI ai = (CustomAI) constructor.newInstance(entity);
            ai.setupAI();
        } catch (Exception e) {
            System.err.println("Failed to load custom AI: " + aiClass);
        }
    }

    private void applyGoals(Mob entity) {
        for (String goalStr : goals) {
            try {
                Goal goal = createGoal(goalStr, entity);
                if (goal != null) {
                    entity.goalSelector.addGoal(0, goal);
                }
            } catch (Exception e) {
                System.err.println("Failed to create goal: " + goalStr);
            }
        }
    }

    private void applyTargets(Mob entity) {
        for (String targetStr : targets) {
            try {
                TargetGoal target = createTarget(targetStr, entity);
                if (target != null) {
                    entity.targetSelector.addGoal(0, target);
                }
            } catch (Exception e) {
                System.err.println("Failed to create target: " + targetStr);
            }
        }
    }

    private Goal createGoal(String goalStr, Mob entity) {
        return switch (goalStr) {
            case "FloatGoal" -> new net.minecraft.world.entity.ai.goal.FloatGoal(entity);
            case "LookAtPlayerGoal" -> new net.minecraft.world.entity.ai.goal.LookAtPlayerGoal(
                entity, net.minecraft.world.entity.player.Player.class, 8.0f);
            default -> null;
        };
    }

    private TargetGoal createTarget(String targetStr, Mob entity) {
        // Fixed HurtByTargetGoal - check if entity is PathfinderMob
        if ("HurtByTargetGoal".equals(targetStr)) {
            if (entity instanceof PathfinderMob) {
                return new net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal((PathfinderMob) entity).setAlertOthers();
            } else {
                System.err.println("HurtByTargetGoal requires PathfinderMob, but got: " + entity.getClass().getSimpleName());
                return null;
            }
        }
        return null;
    }

    public void initialize() {
        System.out.println("AI Manager initialized");
    }
}

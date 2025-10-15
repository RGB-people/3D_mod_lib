package com.RGB_people.threedmodellib.animation;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.resources.ResourceLocation;
import com.RGB_people.threedmodellib.format.AnimationAction;

import java.util.*;

public class ActionAnimationSystem {
    private static final Map<String, List<ActionBinding>> actionBindings = new HashMap<>();
    private static final Map<String, AnimationState> activeAnimations = new HashMap<>();

    public static void registerActions(String target, AnimationAction[] actions) {
        List<ActionBinding> bindings = new ArrayList<>();
        for (AnimationAction action : actions) {
            bindings.add(new ActionBinding(
                target, action.action(), action.animation(),
                action.speed(), action.loop(), action.sound(), action.particle()
            ));
        }
        actionBindings.put(target, bindings);
    }

    public static void triggerAction(Entity entity, String action) {
        String target = "entity:" + entity.getType().toString();
        triggerAction(target, action, new EntityAnimationContext(entity));
    }

    public static void triggerAction(ItemStack stack, String action, Player player) {
        String target = "item:" + stack.getItem().toString();
        triggerAction(target, action, new ItemAnimationContext(stack, player));
    }

    public static void triggerAction(BlockEntity blockEntity, String action, Player player) {
        String target = "block:" + blockEntity.getBlockState().getBlock().toString();
        triggerAction(target, action, new BlockAnimationContext(blockEntity, player));
    }

    public static void triggerAction(BlockPos pos, Level level, String action, Player player) {
        String target = "block:" + level.getBlockState(pos).getBlock().toString();
        triggerAction(target, action, new BlockPosAnimationContext(pos, level, player));
    }

    private static void triggerAction(String target, String action, Object context) {
        List<ActionBinding> bindings = actionBindings.get(target);
        if (bindings != null) {
            for (ActionBinding binding : bindings) {
                if (binding.action.equals(action)) {
                    executeAction(binding, context);
                    break;
                }
            }
        }
    }

    private static void executeAction(ActionBinding binding, Object context) {
        String animationKey = binding.target + ":" + binding.animation;
        AnimationState state = new AnimationState(binding.animation, binding.speed, binding.loop);
        activeAnimations.put(animationKey, state);
        state.play();

        System.out.println("Playing animation: " + binding.animation + " for action: " + binding.action);
    }

    public static void updateAnimations(float deltaTime) {
        Iterator<Map.Entry<String, AnimationState>> iterator = activeAnimations.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, AnimationState> entry = iterator.next();
            AnimationState state = entry.getValue();

            if (state.isPlaying()) {
                state.update(deltaTime);
                if (!state.loop && state.getProgress() >= 1.0f) {
                    iterator.remove();
                }
            } else {
                iterator.remove();
            }
        }
    }

    public static AnimationState getAnimationState(String target, String animation) {
        return activeAnimations.get(target + ":" + animation);
    }

    public static class ActionBinding {
        public final String target;
        public final String action;
        public final String animation;
        public final float speed;
        public final boolean loop;
        public final String sound;
        public final String particle;

        public ActionBinding(String target, String action, String animation,
                           float speed, boolean loop, String sound, String particle) {
            this.target = target;
            this.action = action;
            this.animation = animation;
            this.speed = speed;
            this.loop = loop;
            this.sound = sound;
            this.particle = particle;
        }
    }

    public static class AnimationState {
        public final String name;
        public final float speed;
        public final boolean loop;
        private float currentTime = 0.0f;
        private boolean playing = false;

        public AnimationState(String name, float speed, boolean loop) {
            this.name = name;
            this.speed = speed;
            this.loop = loop;
        }

        public void play() { this.playing = true; this.currentTime = 0.0f; }
        public void stop() { this.playing = false; }
        public void update(float deltaTime) { if (playing) currentTime += deltaTime * speed; }
        public boolean isPlaying() { return playing; }
        public float getProgress() { return currentTime; }
        public float getCurrentTime() { return currentTime; }
    }

    // Context classes
    public static class EntityAnimationContext {
        public final Entity entity;
        public EntityAnimationContext(Entity entity) { this.entity = entity; }
    }

    public static class ItemAnimationContext {
        public final ItemStack stack;
        public final Player player;
        public ItemAnimationContext(ItemStack stack, Player player) { this.stack = stack; this.player = player; }
    }

    public static class BlockAnimationContext {
        public final BlockEntity blockEntity;
        public final Player player;
        public BlockAnimationContext(BlockEntity blockEntity, Player player) { this.blockEntity = blockEntity; this.player = player; }
    }

    public static class BlockPosAnimationContext {
        public final BlockPos pos;
        public final Level level;
        public final Player player;
        public BlockPosAnimationContext(BlockPos pos, Level level, Player player) { this.pos = pos; this.level = level; this.player = player; }
    }
}

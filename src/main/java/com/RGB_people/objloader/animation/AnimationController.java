package com.RGB_people.threedmodellib.animation;

import java.util.HashMap;
import java.util.Map;

public class AnimationController {
    private final String target;
    private String currentAnimation;
    private final Map<String, AnimationData> animations;

    public AnimationController(String target) {
        this.target = target;
        this.animations = new HashMap<>();
    }

    public void addAnimation(String name, AnimationData animation) {
        animations.put(name, animation);
    }

    public void playAnimation(String animationName) {
        if (currentAnimation != null) {
            animations.get(currentAnimation).stop();
        }

        AnimationData animation = animations.get(animationName);
        if (animation != null) {
            animation.play();
            currentAnimation = animationName;
        }
    }

    public void stopCurrentAnimation() {
        if (currentAnimation != null) {
            animations.get(currentAnimation).stop();
            currentAnimation = null;
        }
    }

    public void update(float deltaTime) {
        if (currentAnimation != null) {
            AnimationData animation = animations.get(currentAnimation);
            if (animation != null) {
                animation.update(deltaTime);

                // Auto-stop non-looping animations
                if (!animation.isPlaying() && currentAnimation != null) {
                    currentAnimation = null;
                }
            }
        }
    }

    public String getCurrentAnimation() {
        return currentAnimation;
    }

    public boolean isPlaying() {
        return currentAnimation != null;
    }
}

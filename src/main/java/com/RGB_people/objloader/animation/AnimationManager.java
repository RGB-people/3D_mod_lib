package com.RGB_people.threedmodellib.animation;

import java.util.HashMap;
import java.util.Map;

public class AnimationManager {
    private static final Map<String, AnimationData> animations = new HashMap<>();

    public static void registerAnimation(String id, AnimationData animation) {
        animations.put(id, animation);
    }

    public static AnimationData getAnimation(String id) {
        return animations.get(id);
    }

    public static void updateAll(float deltaTime) {
        for (AnimationData animation : animations.values()) {
            if (animation.isPlaying()) {
                animation.update(deltaTime);
            }
        }
    }
}

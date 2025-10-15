package com.RGB_people.threedmodellib.animation;

import java.util.HashMap;
import java.util.Map;

public class AnimationRegistry {
    private static final Map<String, AnimationController> controllers = new HashMap<>();

    public static void registerController(String target, AnimationController controller) {
        controllers.put(target, controller);
    }

    public static AnimationController getController(String target) {
        return controllers.get(target);
    }

    public static void updateAll(float deltaTime) {
        for (AnimationController controller : controllers.values()) {
            controller.update(deltaTime);
        }
    }
}

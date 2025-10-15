package com.RGB_people.threedmodellib.format;

import java.lang.annotation.*;

/**
 * Animation action definition for triggering animations based on game events
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface AnimationAction {
    String action();        // Action trigger
    String animation();     // Animation name to play
    float speed() default 1.0f;
    boolean loop() default false;
    String sound() default "";
    String particle() default "";

    // Available actions:
    // For items: "hold", "right_click", "left_click", "sneak", "use", "throw", "equip", "unequip"
    // For entities: "idle", "walk", "run", "attack", "hurt", "death", "interact", "special"
    // For blocks: "place", "break", "right_click", "left_click", "redstone_on", "redstone_off", "neighbor_changed"
}

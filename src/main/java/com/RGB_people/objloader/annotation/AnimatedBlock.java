package com.RGB_people.threedmodellib.annotation;

import com.RGB_people.threedmodellib.format.ModelFormat;
import com.RGB_people.threedmodellib.format.AnimationAction;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.SOURCE)
@Target(ElementType.TYPE)
public @interface AnimatedBlock {
    String modelPath();
    String texturePath();
    String name();
    String displayName();
    String creativeTab();
    String registryName();
    ModelFormat modelFormat() default ModelFormat.OBJ;

    float lightLevel() default 0.0f;
    boolean transparent() default false;
    boolean emissive() default false;

    AnimationAction[] animationActions() default {
        @AnimationAction(action = "place", animation = "appear"),
        @AnimationAction(action = "break", animation = "break"),
        @AnimationAction(action = "right_click", animation = "activate")
    };

    String idleAnimation() default "idle";
    boolean autoPlayIdle() default true;

    boolean serverRequired() default true;
    String requiredMod() default "threedmodellib";
}

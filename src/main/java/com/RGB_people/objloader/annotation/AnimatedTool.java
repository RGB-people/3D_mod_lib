package com.RGB_people.threedmodellib.annotation;

import com.RGB_people.threedmodellib.format.ModelFormat;
import com.RGB_people.threedmodellib.format.AnimationAction;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.SOURCE)
@Target(ElementType.TYPE)
public @interface AnimatedTool {
    String modelPath();
    String texturePath();
    String name();
    String displayName();
    String creativeTab();
    String registryName();
    ModelFormat modelFormat() default ModelFormat.OBJ;

    String toolType() default "SWORD";
    String material() default "DIAMOND";
    float attackDamage() default 3.0f;
    float attackSpeed() default -2.4f;
    int durability() default 1000;

    AnimationAction[] animationActions() default {
        @AnimationAction(action = "hold", animation = "idle", loop = true),
        @AnimationAction(action = "right_click", animation = "swing"),
        @AnimationAction(action = "attack", animation = "attack")
    };

    float handScale() default 1.0f;
    float guiScale() default 1.0f;
    float groundScale() default 1.0f;

    boolean serverRequired() default true;
    String requiredMod() default "threedmodellib";
}

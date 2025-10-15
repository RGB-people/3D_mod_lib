package com.RGB_people.threedmodellib.annotation;

import com.RGB_people.threedmodellib.format.ModelFormat;
import com.RGB_people.threedmodellib.format.AnimationAction;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.SOURCE)
@Target(ElementType.TYPE)
public @interface AnimatedItem {
    String modelPath();
    String texturePath();
    String name();
    String displayName();
    String creativeTab();
    String registryName();
    ModelFormat modelFormat() default ModelFormat.OBJ;

    int maxStackSize() default 64;
    int durability() default 0;
    boolean foil() default false;

    float handScale() default 1.0f;
    float groundScale() default 1.0f;
    float guiScale() default 1.0f;

    AnimationAction[] animationActions() default {
        @AnimationAction(action = "hold", animation = "idle", loop = true),
        @AnimationAction(action = "right_click", animation = "use")
    };

    boolean serverRequired() default true;
    String requiredMod() default "threedmodellib";
}

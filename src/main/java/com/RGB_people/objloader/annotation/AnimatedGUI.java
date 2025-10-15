package com.RGB_people.threedmodellib.annotation;

import com.RGB_people.threedmodellib.format.ModelFormat;
import com.RGB_people.threedmodellib.format.AnimationAction;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.SOURCE)
@Target(ElementType.TYPE)
public @interface AnimatedGUI {
    String modelPath();
    String texturePath();
    String name();
    String displayName();
    ModelFormat modelFormat() default ModelFormat.OBJ;

    int width() default 176;
    int height() default 166;
    String containerType() default "NONE";

    AnimationAction[] animationActions() default {
        @AnimationAction(action = "open", animation = "appear"),
        @AnimationAction(action = "close", animation = "disappear"),
        @AnimationAction(action = "slot_change", animation = "update")
    };

    float guiScale() default 1.0f;
    float rotationSpeed() default 0.0f;
    boolean interactiveModel() default false;

    boolean serverRequired() default true;
    String requiredMod() default "threedmodellib";
}

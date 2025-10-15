package com.RGB_people.threedmodellib.annotation;

import com.RGB_people.threedmodellib.format.ModelFormat;
import com.RGB_people.threedmodellib.format.AnimationAction;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.SOURCE)
@Target(ElementType.TYPE)
public @interface AnimatedEntity {
    String modelPath();
    String texturePath();
    String name();
    String displayName();
    String creativeTab();
    String registryName();
    ModelFormat modelFormat() default ModelFormat.OBJ;

    float width() default 0.6f;
    float height() default 1.8f;
    float health() default 20.0f;
    float speed() default 0.3f;
    float attackDamage() default 2.0f;

    String aiClass() default "";
    String[] aiGoals() default {};
    String[] aiTargets() default {};

    AnimationAction[] animationActions() default {};
    String movementAnimation() default "walk";
    String idleAnimation() default "idle";
    String hurtAnimation() default "hurt";
    String deathAnimation() default "death";

    boolean serverRequired() default true;
    String requiredMod() default "threedmodellib";
}

package com.RGB_people.threedmodellib.annotation;

import com.RGB_people.threedmodellib.format.ModelFormat;
import com.RGB_people.threedmodellib.format.AnimationAction;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.SOURCE)
@Target(ElementType.TYPE)
public @interface AnimatedArmor {
    String modelPath();
    String texturePath();
    String name();
    String displayName();
    String creativeTab();
    String registryName();
    ModelFormat modelFormat() default ModelFormat.OBJ;

    String armorMaterial() default "DIAMOND";
    String slot() default "CHESTPLATE";
    int durability() default 500;
    int protection() default 5;
    float toughness() default 0.0f;

    AnimationAction[] animationActions() default {
        @AnimationAction(action = "equip", animation = "equip"),
        @AnimationAction(action = "unequip", animation = "unequip"),
        @AnimationAction(action = "damage", animation = "damage")
    };

    float scale() default 1.0f;
    float offsetX() default 0.0f;
    float offsetY() default 0.0f;
    float offsetZ() default 0.0f;

    boolean serverRequired() default true;
    String requiredMod() default "threedmodellib";
}

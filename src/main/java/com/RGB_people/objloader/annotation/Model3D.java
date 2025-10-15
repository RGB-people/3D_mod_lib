package com.RGB_people.threedmodellib.annotation;

import com.RGB_people.threedmodellib.format.ModelFormat;
import com.RGB_people.threedmodellib.format.ContentType;
import com.RGB_people.threedmodellib.format.AnimationAction;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.SOURCE)
@Target(ElementType.TYPE)
public @interface Model3D {
    String modelPath();
    String texturePath();
    String name();
    String displayName();
    String creativeTab();
    String registryName();

    ModelFormat modelFormat() default ModelFormat.OBJ;
    ContentType contentType() default ContentType.ENTITY;

    AnimationAction[] animationActions() default {};

    float scale() default 1.0f;
    float rotationX() default 0.0f;
    float rotationY() default 0.0f;
    float rotationZ() default 0.0f;

    boolean serverRequired() default true;
    String requiredMod() default "threedmodellib";
}

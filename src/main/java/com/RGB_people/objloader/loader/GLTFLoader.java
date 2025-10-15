package com.RGB_people.threedmodellib.loader;

public class GLTFLoader {
    public static ModelLoader.ModelData loadGLTF(String modelPath) {
        ModelLoader.ModelData data = new ModelLoader.ModelData();

        data.animations = new ModelLoader.AnimationData[]{
            new ModelLoader.AnimationData("idle", 2.0f, true),
            new ModelLoader.AnimationData("walk", 1.0f, true),
            new ModelLoader.AnimationData("attack", 0.5f, false)
        };

        return data;
    }
}

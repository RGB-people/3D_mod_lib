package com.RGB_people.threedmodellib.loader;

import net.minecraft.resources.ResourceLocation;

public class OBJLoader {
    public static ModelLoader.ModelData load(ResourceLocation path) {
        System.out.println("Loading OBJ model from: " + path);
        ModelLoader.ModelData data = new ModelLoader.ModelData();

        data.vertices = new float[]{
            -0.5f, -0.5f, 0.0f,  // bottom left
             0.5f, -0.5f, 0.0f,  // bottom right
             0.5f,  0.5f, 0.0f,  // top right
            -0.5f,  0.5f, 0.0f   // top left
        };

        data.texCoords = new float[]{
            0.0f, 0.0f,  // bottom left
            1.0f, 0.0f,  // bottom right
            1.0f, 1.0f,  // top right
            0.0f, 1.0f   // top left
        };

        data.indices = new int[]{
            0, 1, 2,  // first triangle
            2, 3, 0   // second triangle
        };

        return data;
    }
}

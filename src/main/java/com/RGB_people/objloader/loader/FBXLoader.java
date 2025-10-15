package com.RGB_people.threedmodellib.loader;

import net.minecraft.resources.ResourceLocation;

public class FBXLoader {
    public static ModelLoader.ModelData load(ResourceLocation path) {
        System.out.println("Loading FBX model from: " + path);
        return new ModelLoader.ModelData();
    }
}

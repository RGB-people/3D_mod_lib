package com.RGB_people.threedmodellib.loader;

import net.minecraft.resources.ResourceLocation;

public class MDLLoader {
    public static ModelLoader.ModelData load(ResourceLocation path) {
        System.out.println("Loading MDL model from: " + path);
        // MDL format used by GoldSrc/Source engine
        return new ModelLoader.ModelData();
    }
}

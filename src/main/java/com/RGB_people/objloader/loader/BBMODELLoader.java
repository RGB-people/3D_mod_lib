package com.RGB_people.threedmodellib.loader;

public class BBMODELLoader {
    public static ModelLoader.ModelData loadBBModel(String modelPath) {
        ModelLoader.ModelData data = new ModelLoader.ModelData();
        data.materials = new ModelLoader.MaterialData[]{
            ModelLoader.MaterialData.fromString("texture")
        };

        return data;
    }
}

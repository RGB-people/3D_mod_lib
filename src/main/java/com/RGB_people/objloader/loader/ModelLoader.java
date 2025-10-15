package com.RGB_people.threedmodellib.loader;

public class ModelLoader {

    public static class ModelData {
        public float[] vertices;
        public float[] normals;
        public float[] texCoords;
        public int[] indices;
        public MaterialData[] materials;
        public AnimationData[] animations;
        public String name;

        public ModelData() {
        }
    }

    public static class MaterialData {
        public String name;
        public String diffuseTexture;

        public MaterialData() {
        }

        public MaterialData(String name) {
            this.name = name;
        }

        public static MaterialData fromString(String texture) {
            MaterialData material = new MaterialData();
            material.name = texture;
            material.diffuseTexture = texture;
            return material;
        }
    }

    public static class AnimationData {
        public String name;
        public float duration;
        public boolean loop;

        public AnimationData() {
        }

        public AnimationData(String name, float duration, boolean loop) {
            this.name = name;
            this.duration = duration;
            this.loop = loop;
        }
    }

    public static ModelData loadModel(String modelPath) {
        ModelData data = new ModelData();
        return data;
    }
}

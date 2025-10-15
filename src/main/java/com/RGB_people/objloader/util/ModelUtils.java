package com.RGB_people.threedmodellib.util;

import net.minecraft.resources.ResourceLocation;
import com.RGB_people.threedmodellib.format.ModelFormat;
import com.RGB_people.threedmodellib.loader.ModelLoader;

import java.util.Arrays;

/**
 * Utilities for 3D model manipulation and analysis
 */
public class ModelUtils {

    /**
     * Detects model format from file extension
     */
    public static ModelFormat detectModelFormat(String filePath) {
        String extension = ResourceHelper.getFileExtension(filePath);
        return ModelFormat.fromExtension(extension);
    }

    /**
     * Validates model data structure
     */
    public static boolean validateModelData(ModelLoader.ModelData data) {
        if (data == null) {
            return false;
        }

        // Check vertex data
        if (data.vertices == null || data.vertices.length == 0 || data.vertices.length % 3 != 0) {
            return false;
        }

        // Check indices
        if (data.indices != null && data.indices.length > 0 && data.indices.length % 3 != 0) {
            return false;
        }

        // Check texture coordinates
        if (data.texCoords != null && data.texCoords.length % 2 != 0) {
            return false;
        }

        return true;
    }

    /**
     * Calculates bounding box for model vertices
     */
    public static float[] calculateBoundingBox(float[] vertices) {
        if (vertices == null || vertices.length < 3) {
            return new float[]{0, 0, 0, 0, 0, 0}; // minX, minY, minZ, maxX, maxY, maxZ
        }

        float minX = vertices[0], minY = vertices[1], minZ = vertices[2];
        float maxX = vertices[0], maxY = vertices[1], maxZ = vertices[2];

        for (int i = 3; i < vertices.length; i += 3) {
            minX = Math.min(minX, vertices[i]);
            minY = Math.min(minY, vertices[i + 1]);
            minZ = Math.min(minZ, vertices[i + 2]);
            maxX = Math.max(maxX, vertices[i]);
            maxY = Math.max(maxY, vertices[i + 1]);
            maxZ = Math.max(maxZ, vertices[i + 2]);
        }

        return new float[]{minX, minY, minZ, maxX, maxY, maxZ};
    }

    /**
     * Calculates center point of model
     */
    public static float[] calculateCenter(float[] vertices) {
        float[] bbox = calculateBoundingBox(vertices);
        return new float[]{
            (bbox[0] + bbox[3]) / 2.0f,
            (bbox[1] + bbox[4]) / 2.0f,
            (bbox[2] + bbox[5]) / 2.0f
        };
    }

    /**
     * Normalizes model to fit within unit cube
     */
    public static ModelLoader.ModelData normalizeModel(ModelLoader.ModelData data) {
        if (!validateModelData(data)) {
            return data;
        }

        float[] bbox = calculateBoundingBox(data.vertices);
        float sizeX = bbox[3] - bbox[0];
        float sizeY = bbox[4] - bbox[1];
        float sizeZ = bbox[5] - bbox[2];
        float maxSize = Math.max(sizeX, Math.max(sizeY, sizeZ));

        if (maxSize > 0) {
            float scale = 1.0f / maxSize;
            float[] center = calculateCenter(data.vertices);

            // Scale and center the model
            for (int i = 0; i < data.vertices.length; i += 3) {
                data.vertices[i] = (data.vertices[i] - center[0]) * scale;
                data.vertices[i + 1] = (data.vertices[i + 1] - center[1]) * scale;
                data.vertices[i + 2] = (data.vertices[i + 2] - center[2]) * scale;
            }
        }

        return data;
    }

    /**
     * Calculates vertex normals if missing
     */
    public static float[] calculateNormals(float[] vertices, int[] indices) {
        if (vertices == null || indices == null || indices.length % 3 != 0) {
            return new float[0];
        }

        float[] normals = new float[vertices.length];

        // Initialize normals to zero
        Arrays.fill(normals, 0.0f);

        // Calculate face normals and accumulate to vertices
        for (int i = 0; i < indices.length; i += 3) {
            int i1 = indices[i] * 3;
            int i2 = indices[i + 1] * 3;
            int i3 = indices[i + 2] * 3;

            float[] v1 = {vertices[i1], vertices[i1 + 1], vertices[i1 + 2]};
            float[] v2 = {vertices[i2], vertices[i2 + 1], vertices[i2 + 2]};
            float[] v3 = {vertices[i3], vertices[i3 + 1], vertices[i3 + 2]};

            // Calculate face normal
            float[] edge1 = {v2[0] - v1[0], v2[1] - v1[1], v2[2] - v1[2]};
            float[] edge2 = {v3[0] - v1[0], v3[1] - v1[1], v3[2] - v1[2]};
            float[] normal = MathUtils.crossProduct(edge1[0], edge1[1], edge1[2], edge2[0], edge2[1], edge2[2]);

            // Normalize face normal
            normal = MathUtils.normalizeVector(normal[0], normal[1], normal[2]);

            // Accumulate to vertices
            for (int j = 0; j < 3; j++) {
                int vertexIndex = indices[i + j] * 3;
                normals[vertexIndex] += normal[0];
                normals[vertexIndex + 1] += normal[1];
                normals[vertexIndex + 2] += normal[2];
            }
        }

        // Normalize all vertex normals
        for (int i = 0; i < normals.length; i += 3) {
            float[] normalized = MathUtils.normalizeVector(normals[i], normals[i + 1], normals[i + 2]);
            normals[i] = normalized[0];
            normals[i + 1] = normalized[1];
            normals[i + 2] = normalized[2];
        }

        return normals;
    }

    /**
     * Generates simple UV coordinates if missing
     */
    public static float[] generateSimpleUVs(float[] vertices) {
        if (vertices == null || vertices.length % 3 != 0) {
            return new float[0];
        }

        float[] uvs = new float[vertices.length / 3 * 2];
        float[] bbox = calculateBoundingBox(vertices);

        for (int i = 0, uvIndex = 0; i < vertices.length; i += 3, uvIndex += 2) {
            // Simple planar projection
            uvs[uvIndex] = (vertices[i] - bbox[0]) / (bbox[3] - bbox[0]);
            uvs[uvIndex + 1] = (vertices[i + 1] - bbox[1]) / (bbox[4] - bbox[1]);
        }

        return uvs;
    }

    /**
     * Optimizes model by removing duplicate vertices
     */
    public static ModelLoader.ModelData optimizeModel(ModelLoader.ModelData data, float tolerance) {
        if (!validateModelData(data)) {
            return data;
        }

        // Simple optimization - remove exactly duplicate vertices
        // In a real implementation, this would use spatial hashing
        System.out.println("Model optimization would be implemented here");
        return data;
    }

    /**
     * Calculates model statistics
     */
    public static ModelStats calculateModelStats(ModelLoader.ModelData data) {
        ModelStats stats = new ModelStats();

        if (data.vertices != null) {
            stats.vertexCount = data.vertices.length / 3;
        }

        if (data.indices != null) {
            stats.triangleCount = data.indices.length / 3;
        }

        if (data.animations != null) {
            stats.animationCount = data.animations.length;
        }

        if (data.materials != null) {
            stats.materialCount = data.materials.length;
        }

        return stats;
    }

    /**
     * Creates a simple cube model for testing
     */
    public static ModelLoader.ModelData createCubeModel(float size) {
        float halfSize = size / 2.0f;

        ModelLoader.ModelData data = new ModelLoader.ModelData();

        // Cube vertices
        data.vertices = new float[]{
            -halfSize, -halfSize, -halfSize,  // 0: bottom back left
             halfSize, -halfSize, -halfSize,  // 1: bottom back right
             halfSize, -halfSize,  halfSize,  // 2: bottom front right
            -halfSize, -halfSize,  halfSize,  // 3: bottom front left
            -halfSize,  halfSize, -halfSize,  // 4: top back left
             halfSize,  halfSize, -halfSize,  // 5: top back right
             halfSize,  halfSize,  halfSize,  // 6: top front right
            -halfSize,  halfSize,  halfSize   // 7: top front left
        };

        // Cube indices (triangles)
        data.indices = new int[]{
            // Bottom face
            0, 1, 2, 0, 2, 3,
            // Top face
            4, 6, 5, 4, 7, 6,
            // Front face
            3, 2, 6, 3, 6, 7,
            // Back face
            0, 5, 1, 0, 4, 5,
            // Left face
            0, 3, 7, 0, 7, 4,
            // Right face
            1, 5, 6, 1, 6, 2
        };

        // Simple UV coordinates
        data.texCoords = generateSimpleUVs(data.vertices);

        // Calculate normals
        data.normals = calculateNormals(data.vertices, data.indices);

        return data;
    }

    /**
     * Model statistics container
     */
    public static class ModelStats {
        public int vertexCount = 0;
        public int triangleCount = 0;
        public int animationCount = 0;
        public int materialCount = 0;

        @Override
        public String toString() {
            return String.format("Vertices: %d, Triangles: %d, Animations: %d, Materials: %d",
                vertexCount, triangleCount, animationCount, materialCount);
        }
    }

    /**
     * Checks if model has animations
     */
    public static boolean hasAnimations(ModelLoader.ModelData data) {
        return data.animations != null && data.animations.length > 0;
    }

    /**
     * Gets animation names
     */
    public static String[] getAnimationNames(ModelLoader.ModelData data) {
        if (!hasAnimations(data)) {
            return new String[0];
        }

        String[] names = new String[data.animations.length];
        for (int i = 0; i < data.animations.length; i++) {
            names[i] = data.animations[i].name;
        }
        return names;
    }

    /**
     * Finds animation by name
     */
    public static ModelLoader.AnimationData findAnimation(ModelLoader.ModelData data, String name) {
        if (!hasAnimations(data)) {
            return null;
        }

        for (ModelLoader.AnimationData animation : data.animations) {
            if (animation.name.equals(name)) {
                return animation;
            }
        }
        return null;
    }
}

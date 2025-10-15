package com.RGB_people.threedmodellib.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.Resource;
import net.minecraftforge.fml.loading.FMLPaths;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

/**
 * Utility class for handling resources and file paths
 */
public class ResourceHelper {

    /**
     * Converts a file path to Minecraft ResourceLocation
     */
    public static ResourceLocation pathToResourceLocation(String path) {
        if (path.startsWith("src/main/resources/")) {
            path = path.substring("src/main/resources/".length());
        }

        if (path.startsWith("assets/")) {
            path = path.substring("assets/".length());
        }

        String[] parts = path.split("/", 2);
        if (parts.length == 2) {
            return new ResourceLocation(parts[0], parts[1]);
        }

        return new ResourceLocation("minecraft", "missing");
    }

    /**
     * Gets file extension from path
     */
    public static String getFileExtension(String path) {
        int lastDot = path.lastIndexOf('.');
        return lastDot > 0 ? path.substring(lastDot + 1).toLowerCase() : "";
    }

    /**
     * Gets filename without extension
     */
    public static String getFileNameWithoutExtension(String path) {
        String fileName = getFileName(path);
        int lastDot = fileName.lastIndexOf('.');
        return lastDot > 0 ? fileName.substring(0, lastDot) : fileName;
    }

    /**
     * Gets filename from path
     */
    public static String getFileName(String path) {
        int lastSlash = Math.max(path.lastIndexOf('/'), path.lastIndexOf('\\'));
        return lastSlash >= 0 ? path.substring(lastSlash + 1) : path;
    }

    /**
     * Gets directory from path
     */
    public static String getDirectory(String path) {
        int lastSlash = Math.max(path.lastIndexOf('/'), path.lastIndexOf('\\'));
        return lastSlash >= 0 ? path.substring(0, lastSlash) : "";
    }

    /**
     * Normalizes path separators
     */
    public static String normalizePath(String path) {
        return path.replace('\\', '/');
    }

    /**
     * Combines multiple path parts
     */
    public static String combinePaths(String... parts) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                result.append("/");
            }
            result.append(parts[i].replace("\\", "/").replace("//", "/"));
        }
        return result.toString();
    }

    /**
     * Gets the actual file path for development
     */
    public static Path getDevelopmentPath(String relativePath) {
        Path projectRoot = FMLPaths.GAMEDIR.get().getParent();
        return projectRoot.resolve(relativePath);
    }

    /**
     * Checks if a resource exists
     */
    public static boolean resourceExists(ResourceManager resourceManager, ResourceLocation location) {
        try {
            return resourceManager.getResource(location).isPresent();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Loads resource as InputStream
     */
    public static Optional<InputStream> loadResource(ResourceManager resourceManager, ResourceLocation location) {
        try {
            Optional<Resource> resource = resourceManager.getResource(location);
            if (resource.isPresent()) {
                return Optional.of(resource.get().open());
            }
            return Optional.empty();
        } catch (Exception e) {
            System.err.println("Failed to load resource: " + location);
            return Optional.empty();
        }
    }

    /**
     * Checks if file exists in development environment
     */
    public static boolean developmentFileExists(String relativePath) {
        Path fullPath = getDevelopmentPath(relativePath);
        return Files.exists(fullPath) && Files.isRegularFile(fullPath);
    }

    /**
     * Creates development directory if it doesn't exist
     */
    public static void ensureDevelopmentDirectory(String relativePath) {
        Path dirPath = getDevelopmentPath(relativePath);
        try {
            Files.createDirectories(dirPath);
        } catch (IOException e) {
            System.err.println("Failed to create directory: " + dirPath);
        }
    }

    /**
     * Gets resource size in bytes
     */
    public static long getResourceSize(ResourceManager resourceManager, ResourceLocation location) {
        try {
            Optional<Resource> resource = resourceManager.getResource(location);
            if (resource.isPresent()) {
                try (InputStream stream = resource.get().open()) {
                    return stream.available();
                }
            }
        } catch (Exception e) {
            // Ignore
        }
        return 0;
    }

    /**
     * Validates model file path and format
     */
    public static boolean isValidModelPath(String path) {
        if (path == null || path.trim().isEmpty()) {
            return false;
        }

        String normalized = normalizePath(path);
        String extension = getFileExtension(normalized);

        // Check if it's a supported format
        return extension.equals("obj") || extension.equals("fbx") ||
               extension.equals("mdl") || extension.equals("bbmodel") ||
               extension.equals("gltf") || extension.equals("glb");
    }

    /**
     * Validates texture file path
     */
    public static boolean isValidTexturePath(String path) {
        if (path == null || path.trim().isEmpty()) {
            return false;
        }

        String normalized = normalizePath(path);
        String extension = getFileExtension(normalized);

        return extension.equals("png") || extension.equals("jpg") ||
               extension.equals("jpeg") || extension.equals("tga");
    }
}

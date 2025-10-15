package com.RGB_people.threedmodellib.format;

/**
 * Supported 3D model formats
 */
public enum ModelFormat {
    OBJ("obj", "Wavefront OBJ", true),
    FBX("fbx", "Autodesk FBX", false), // Would need additional library
    MDL("mdl", "GoldSrc/Source Engine", true),
    BBMODEL("bbmodel", "BlockBench Model", true),
    GLTF("gltf", "GL Transmission Format", true),
    GLB("glb", "Binary GLTF", true);

    private final String extension;
    private final String description;
    private final boolean nativelySupported;

    ModelFormat(String extension, String description, boolean nativelySupported) {
        this.extension = extension;
        this.description = description;
        this.nativelySupported = nativelySupported;
    }

    public String getExtension() { return extension; }
    public String getDescription() { return description; }
    public boolean isNativelySupported() { return nativelySupported; }

    public static ModelFormat fromExtension(String ext) {
        for (ModelFormat format : values()) {
            if (format.extension.equalsIgnoreCase(ext)) {
                return format;
            }
        }
        return OBJ; // Default fallback
    }
}

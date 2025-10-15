package com.RGB_people.threedmodellib.format;

/**
 * Types of content that can be created
 */
public enum ContentType {
    ENTITY("Entity", "Living entities and mobs"),
    BLOCK("Block", "3D blocks with functionality"),
    ITEM("Item", "Holdable items and tools"),
    ARMOR("Armor", "Wearable armor pieces"),
    TOOL("Tool", "Weapons and instruments"),
    PROJECTILE("Projectile", "Throwable and ranged entities"),
    GUI("GUI", "Interface elements"),
    PARTICLE("Particle", "Animated particle effects");

    private final String displayName;
    private final String description;

    ContentType(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() { return displayName; }
    public String getDescription() { return description; }
}

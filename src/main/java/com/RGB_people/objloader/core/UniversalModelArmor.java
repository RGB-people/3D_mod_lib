package com.RGB_people.threedmodellib.core;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import com.RGB_people.threedmodellib.animation.ActionAnimationSystem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class UniversalModelArmor extends ArmorItem {
    private final String modelPath;
    private final String texturePath;
    private final float scale;
    private final float offsetX, offsetY, offsetZ;

    // Fixed constructor for Minecraft 1.20.1+
    public UniversalModelArmor(ArmorMaterial material, EquipmentSlot slot, Properties properties,
                              String modelPath, String texturePath, float scale,
                              float offsetX, float offsetY, float offsetZ) {
        // Use correct Type for ArmorItem
        super(material, getTypeFromSlot(slot), properties);
        this.modelPath = modelPath;
        this.texturePath = texturePath;
        this.scale = scale;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.offsetZ = offsetZ;
    }

    // Helper method to convert EquipmentSlot to Type
    private static Type getTypeFromSlot(EquipmentSlot slot) {
        return switch (slot) {
            case HEAD -> Type.HELMET;
            case CHEST -> Type.CHESTPLATE;
            case LEGS -> Type.LEGGINGS;
            case FEET -> Type.BOOTS;
            default -> Type.CHESTPLATE; // fallback
        };
    }

    // Use correct method signature without @Override
    public void onArmorTick(ItemStack stack, Level level, Player player) {
        if (!level.isClientSide()) {
            if (player.tickCount % 100 == 0) {
                ActionAnimationSystem.triggerAction(stack, "equip", player);
            }
        }
    }

    // Getters remain unchanged
    public String getModelPath() { return modelPath; }
    public String getTexturePath() { return texturePath; }
    public float getScale() { return scale; }
    public float getOffsetX() { return offsetX; }
    public float getOffsetY() { return offsetY; }
    public float getOffsetZ() { return offsetZ; }
}

package com.RGB_people.threedmodellib.core;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class UniversalModelRenderer extends EntityRenderer<UniversalModelEntity> {

    public UniversalModelRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(UniversalModelEntity entity, float entityYaw, float partialTicks,
                      PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        super.render(entity, entityYaw, partialTicks, poseStack, bufferSource, packedLight);

        // Render 3D model here
        poseStack.pushPose();

        // Apply entity transformations
        poseStack.translate(0.0D, 1.5D, 0.0D);
        // poseStack.mulPose(...) - удалить устаревший метод

        // Get current animation state
        String animation = entity.getCurrentAnimation();

        // Render model with animation
        renderModel(poseStack, bufferSource, packedLight, entity, partialTicks, animation);

        poseStack.popPose();
    }

    private void renderModel(PoseStack poseStack, MultiBufferSource bufferSource,
                           int packedLight, UniversalModelEntity entity, float partialTicks, String animation) {
        // Actual model rendering implementation would go here
        System.out.println("Rendering entity with animation: " + animation);
    }

    @Override
    public ResourceLocation getTextureLocation(UniversalModelEntity entity) {
        return new ResourceLocation("threedmodellib", "textures/entity/default.png");
    }
}

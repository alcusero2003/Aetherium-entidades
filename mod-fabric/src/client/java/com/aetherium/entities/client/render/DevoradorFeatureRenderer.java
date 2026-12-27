package com.aetherium.entities.client.render;

import com.aetherium.entities.client.model.DevoradorModel;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.RavagerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.RavagerEntity;
import net.minecraft.util.Identifier;

/** Draws the custom articulated beast over its invisible server-side Ravager hitbox proxy. */
public final class DevoradorFeatureRenderer extends FeatureRenderer<RavagerEntity, RavagerEntityModel> {
    private static final Identifier TEXTURE =
            Identifier.of("aetherium_entities", "textures/entity/devorador_del_umbral.png");
    private final DevoradorModel model;

    public DevoradorFeatureRenderer(FeatureRendererContext<RavagerEntity, RavagerEntityModel> context,
                                    DevoradorModel model) {
        super(context);
        this.model = model;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertices, int light,
                       RavagerEntity entity, float limbAngle, float limbDistance,
                       float tickDelta, float animationProgress, float headYaw, float headPitch) {
        if (!"El Devorador del Umbral".equals(entity.getCustomName() == null
                ? null : entity.getCustomName().getString())) return;
        model.setAngles(entity, limbAngle, limbDistance, animationProgress, headYaw, headPitch);
        model.root().render(matrices, vertices.getBuffer(model.getLayer(TEXTURE)),
                light, OverlayTexture.DEFAULT_UV);
    }
}
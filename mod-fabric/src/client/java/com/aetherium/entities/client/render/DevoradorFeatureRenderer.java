package com.aetherium.entities.client.render;

import com.aetherium.entities.client.model.DevoradorModel;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.RavagerEntityModel;
import net.minecraft.client.render.entity.state.RavagerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

/** Renders the articulated Devorador over the invisible Ravager server-side hitbox proxy. */
public final class DevoradorFeatureRenderer
        extends FeatureRenderer<RavagerEntityRenderState, RavagerEntityModel> {
    private static final Identifier TEXTURE =
            Identifier.of("aetherium_entities", "textures/entity/devorador_del_umbral.png");
    private final DevoradorModel model;

    public DevoradorFeatureRenderer(
            FeatureRendererContext<RavagerEntityRenderState, RavagerEntityModel> context,
            DevoradorModel model) {
        super(context);
        this.model = model;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertices, int light,
                       RavagerEntityRenderState state, float limbAngle, float limbDistance) {
        Text customName = state.customName;
        if (customName == null || !"El Devorador del Umbral".equals(customName.getString())) {
            return;
        }
        model.setAngles(state);
        model.render(matrices, vertices.getBuffer(model.getLayer(TEXTURE)), light, OverlayTexture.DEFAULT_UV);
    }
}

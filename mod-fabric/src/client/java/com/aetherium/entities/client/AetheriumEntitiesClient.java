package com.aetherium.entities.client;

import com.aetherium.entities.client.integration.AetheriumCoreLink;
import com.aetherium.entities.client.model.DevoradorModel;
import com.aetherium.entities.client.render.DevoradorFeatureRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.render.entity.RavagerEntityRenderer;
import net.minecraft.entity.EntityType;

public final class AetheriumEntitiesClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(DevoradorModel.LAYER, DevoradorModel::getTexturedModelData);
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((entityType, entityRenderer, helper, context) -> {
            if (entityType == EntityType.RAVAGER && entityRenderer instanceof RavagerEntityRenderer ravagerRenderer) {
                helper.register(new DevoradorFeatureRenderer(ravagerRenderer,
                        new DevoradorModel(context.getPart(DevoradorModel.LAYER))));
            }
        });
        AetheriumCoreLink.connect();
    }
}
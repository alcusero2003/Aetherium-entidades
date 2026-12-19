package com.aetherium.entities.client;

import com.aetherium.entities.client.integration.AetheriumCoreLink;

import net.fabricmc.api.ClientModInitializer;

public final class AetheriumEntitiesClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Registro de renderizadores, modelos y efectos se añadirá por etapas.
        AetheriumCoreLink.connect();
    }
}

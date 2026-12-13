package net.untamed.fabric.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.untamed.init.RenderInit;

public class UntamedFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        RenderInit.registerRenderers(new RenderInit.RendererRegistrar() {
            @Override
            public <E extends Entity> void register(EntityType<? extends E> type, EntityRendererProvider<E> provider) {
                EntityRendererRegistry.register(type, provider);
            }
        });
        RenderInit.registerLayers((layer, definition) -> ModelLayerRegistry.registerModelLayer(layer, definition::get));
    }
}

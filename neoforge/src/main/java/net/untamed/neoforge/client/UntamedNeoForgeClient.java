package net.untamed.neoforge.client;

import me.shedaniel.autoconfig.AutoConfigClient;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.untamed.UntamedMain;
import net.untamed.config.UntamedConfig;
import net.untamed.init.RenderInit;

@Mod(value = UntamedMain.MOD_ID, dist = Dist.CLIENT)
public class UntamedNeoForgeClient {

    public UntamedNeoForgeClient(IEventBus modBus, ModContainer container) {
        modBus.addListener(EntityRenderersEvent.RegisterRenderers.class, event -> RenderInit.registerRenderers(new RenderInit.RendererRegistrar() {
            @Override
            public <E extends Entity> void register(EntityType<? extends E> type, EntityRendererProvider<E> provider) {
                event.registerEntityRenderer(type, provider);
            }
        }));
        modBus.addListener(EntityRenderersEvent.RegisterLayerDefinitions.class, event -> RenderInit.registerLayers(event::registerLayerDefinition));
        container.registerExtensionPoint(IConfigScreenFactory.class,
                (modContainer, parent) -> AutoConfigClient.getConfigScreen(UntamedConfig.class, parent).get());
    }
}

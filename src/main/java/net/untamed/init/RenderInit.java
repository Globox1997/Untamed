package net.untamed.init;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.untamed.UntamedMain;
import net.untamed.entity.model.*;
import net.untamed.entity.render.*;

@Environment(EnvType.CLIENT)
public class RenderInit {

    public static final ModelLayerLocation LION_LAYER = new ModelLayerLocation(UntamedMain.identifierOf("lion_render_layer"), "lion_render_layer");
    public static final ModelLayerLocation LIONESS_LAYER = new ModelLayerLocation(UntamedMain.identifierOf("lioness_render_layer"), "lioness_render_layer");
    public static final ModelLayerLocation RHINO_LAYER = new ModelLayerLocation(UntamedMain.identifierOf("rhino_render_layer"), "rhino_render_layer");
    public static final ModelLayerLocation CAPYBARA_LAYER = new ModelLayerLocation(UntamedMain.identifierOf("capybara_render_layer"), "capybara_render_layer");
    public static final ModelLayerLocation OCTOPUS_LAYER = new ModelLayerLocation(UntamedMain.identifierOf("octopus_render_layer"), "octopus_render_layer");
    public static final ModelLayerLocation KIWI_LAYER = new ModelLayerLocation(UntamedMain.identifierOf("kiwi_render_layer"), "kiwi_render_layer");
    public static final ModelLayerLocation BLACK_BEAR_LAYER = new ModelLayerLocation(UntamedMain.identifierOf("black_bear_render_layer"), "black_bear_render_layer");
    public static final ModelLayerLocation BUFFALO_LAYER = new ModelLayerLocation(UntamedMain.identifierOf("buffalo_render_layer"), "buffalo_render_layer");
    public static final ModelLayerLocation BISON_LAYER = new ModelLayerLocation(UntamedMain.identifierOf("bison_render_layer"), "bison_render_layer");
    public static final ModelLayerLocation VULTURE_LAYER = new ModelLayerLocation(UntamedMain.identifierOf("vulture_render_layer"), "vulture_render_layer");
    public static final ModelLayerLocation BLACK_PANTHER_LAYER = new ModelLayerLocation(UntamedMain.identifierOf("black_panther_render_layer"), "black_panther_render_layer");
    public static final ModelLayerLocation HYENA_LAYER = new ModelLayerLocation(UntamedMain.identifierOf("hyena_render_layer"), "hyena_render_layer");
    public static final ModelLayerLocation GAZELLE_LAYER = new ModelLayerLocation(UntamedMain.identifierOf("gazelle_render_layer"), "gazelle_render_layer");
    public static final ModelLayerLocation RACCOON_LAYER = new ModelLayerLocation(UntamedMain.identifierOf("raccoon_render_layer"), "raccoon_render_layer");
    public static final ModelLayerLocation SNOW_LEOPARD_LAYER = new ModelLayerLocation(UntamedMain.identifierOf("snow_leopard_render_layer"), "snow_leopard_render_layer");
    public static final ModelLayerLocation QUETZAL_LAYER = new ModelLayerLocation(UntamedMain.identifierOf("quetzal_render_layer"), "quetzal_render_layer");
    public static final ModelLayerLocation BLUEWING_LAYER = new ModelLayerLocation(UntamedMain.identifierOf("bluewing_render_layer"), "bluewing_render_layer");

    public static void init() {
        // Entity Renderer
        EntityRendererRegistry.register(EntityInit.LION, LionRenderer::new);
        EntityRendererRegistry.register(EntityInit.LIONESS, LionessRenderer::new);
        EntityRendererRegistry.register(EntityInit.RHINO, RhinoRenderer::new);
        EntityRendererRegistry.register(EntityInit.CAPYBARA, CapybaraRenderer::new);
        EntityRendererRegistry.register(EntityInit.OCTOPUS, OctopusRenderer::new);
        EntityRendererRegistry.register(EntityInit.KIWI, KiwiRenderer::new);
        EntityRendererRegistry.register(EntityInit.BLACK_BEAR, BlackBearRenderer::new);
        EntityRendererRegistry.register(EntityInit.BUFFALO, BuffaloRenderer::new);
        EntityRendererRegistry.register(EntityInit.BISON, BisonRenderer::new);
        EntityRendererRegistry.register(EntityInit.VULTURE, VultureRenderer::new);
        EntityRendererRegistry.register(EntityInit.BLACK_PANTHER, BlackPantherRenderer::new);
        EntityRendererRegistry.register(EntityInit.HYENA, HyenaRenderer::new);
        EntityRendererRegistry.register(EntityInit.GAZELLE, GazelleRenderer::new);
        EntityRendererRegistry.register(EntityInit.RACCOON, RaccoonRenderer::new);
        EntityRendererRegistry.register(EntityInit.SNOW_LEOPARD, SnowLeopardRenderer::new);
        EntityRendererRegistry.register(EntityInit.QUETZAL, QuetzalRenderer::new);
        EntityRendererRegistry.register(EntityInit.BLUEWING, BluewingRenderer::new);
        // Entity Layer
        ModelLayerRegistry.registerModelLayer(LION_LAYER, LionModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(LIONESS_LAYER, LionessModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(RHINO_LAYER, RhinoModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(CAPYBARA_LAYER, CapybaraModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(OCTOPUS_LAYER, OctopusModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(KIWI_LAYER, KiwiModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(BLACK_BEAR_LAYER, BlackBearModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(BUFFALO_LAYER, BuffaloModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(BISON_LAYER, BisonModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(VULTURE_LAYER, VultureModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(BLACK_PANTHER_LAYER, BlackPantherModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(HYENA_LAYER, HyenaModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(GAZELLE_LAYER, GazelleModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(RACCOON_LAYER, RaccoonModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(SNOW_LEOPARD_LAYER, SnowLeopardModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(QUETZAL_LAYER, QuetzalModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(BLUEWING_LAYER, BluewingModel::createBodyLayer);
    }
}

package net.untamed.init;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.untamed.UntamedMain;
import net.untamed.entity.model.*;
import net.untamed.entity.render.*;

import java.util.function.BiConsumer;
import java.util.function.Supplier;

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

    public interface RendererRegistrar {
        <E extends Entity> void register(EntityType<? extends E> type, EntityRendererProvider<E> provider);
    }

    public static void registerRenderers(RendererRegistrar registrar) {
        registrar.register(EntityInit.LION, LionRenderer::new);
        registrar.register(EntityInit.LIONESS, LionessRenderer::new);
        registrar.register(EntityInit.RHINO, RhinoRenderer::new);
        registrar.register(EntityInit.CAPYBARA, CapybaraRenderer::new);
        registrar.register(EntityInit.OCTOPUS, OctopusRenderer::new);
        registrar.register(EntityInit.KIWI, KiwiRenderer::new);
        registrar.register(EntityInit.BLACK_BEAR, BlackBearRenderer::new);
        registrar.register(EntityInit.BUFFALO, BuffaloRenderer::new);
        registrar.register(EntityInit.BISON, BisonRenderer::new);
        registrar.register(EntityInit.VULTURE, VultureRenderer::new);
        registrar.register(EntityInit.BLACK_PANTHER, BlackPantherRenderer::new);
        registrar.register(EntityInit.HYENA, HyenaRenderer::new);
        registrar.register(EntityInit.GAZELLE, GazelleRenderer::new);
        registrar.register(EntityInit.RACCOON, RaccoonRenderer::new);
        registrar.register(EntityInit.SNOW_LEOPARD, SnowLeopardRenderer::new);
        registrar.register(EntityInit.QUETZAL, QuetzalRenderer::new);
        registrar.register(EntityInit.BLUEWING, BluewingRenderer::new);
    }

    public static void registerLayers(BiConsumer<ModelLayerLocation, Supplier<LayerDefinition>> registrar) {
        registrar.accept(LION_LAYER, LionModel::createBodyLayer);
        registrar.accept(LIONESS_LAYER, LionessModel::createBodyLayer);
        registrar.accept(RHINO_LAYER, RhinoModel::createBodyLayer);
        registrar.accept(CAPYBARA_LAYER, CapybaraModel::createBodyLayer);
        registrar.accept(OCTOPUS_LAYER, OctopusModel::createBodyLayer);
        registrar.accept(KIWI_LAYER, KiwiModel::createBodyLayer);
        registrar.accept(BLACK_BEAR_LAYER, BlackBearModel::createBodyLayer);
        registrar.accept(BUFFALO_LAYER, BuffaloModel::createBodyLayer);
        registrar.accept(BISON_LAYER, BisonModel::createBodyLayer);
        registrar.accept(VULTURE_LAYER, VultureModel::createBodyLayer);
        registrar.accept(BLACK_PANTHER_LAYER, BlackPantherModel::createBodyLayer);
        registrar.accept(HYENA_LAYER, HyenaModel::createBodyLayer);
        registrar.accept(GAZELLE_LAYER, GazelleModel::createBodyLayer);
        registrar.accept(RACCOON_LAYER, RaccoonModel::createBodyLayer);
        registrar.accept(SNOW_LEOPARD_LAYER, SnowLeopardModel::createBodyLayer);
        registrar.accept(QUETZAL_LAYER, QuetzalModel::createBodyLayer);
        registrar.accept(BLUEWING_LAYER, BluewingModel::createBodyLayer);
    }
}

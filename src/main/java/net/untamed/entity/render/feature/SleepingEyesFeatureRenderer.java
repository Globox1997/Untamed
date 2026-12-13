package net.untamed.entity.render.feature;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.untamed.UntamedMain;
import net.untamed.entity.render.state.UntamedRenderState;

@Environment(EnvType.CLIENT)
public class SleepingEyesFeatureRenderer<S extends UntamedRenderState, M extends EntityModel<S>> extends RenderLayer<S, M> {

    private final Identifier texture;

    public SleepingEyesFeatureRenderer(RenderLayerParent<S, M> renderLayerParent, EntityType<?> entityType) {
        super(renderLayerParent);
        this.texture = UntamedMain.identifierOf("textures/entity/" + BuiltInRegistries.ENTITY_TYPE.getKey(entityType).getPath() + "_sleeping_eyes.png");
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int light, S state, float yRot, float xRot) {
        if (state.isInvisible || !state.eyesClosed) {
            return;
        }
        submitNodeCollector.order(1).submitModel(this.getParentModel(), state, poseStack, RenderTypes.entityCutout(this.texture), light,
                LivingEntityRenderer.getOverlayCoords(state, 0.0F), -1, null, state.outlineColor);
    }
}

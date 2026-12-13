package net.untamed.entity.render.feature;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.untamed.UntamedMain;
import net.untamed.entity.model.OctopusModel;
import net.untamed.entity.render.state.OctopusRenderState;

@Environment(EnvType.CLIENT)
public class OctopusCamoLayer extends RenderLayer<OctopusRenderState, OctopusModel> {

    private static final Identifier CAMO_TEXTURE = UntamedMain.identifierOf("textures/entity/octopus_camo.png");

    public OctopusCamoLayer(RenderLayerParent<OctopusRenderState, OctopusModel> renderLayerParent) {
        super(renderLayerParent);
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int light, OctopusRenderState state, float yRot, float xRot) {
        if (state.camoAmount < 0.01F || state.isInvisible) {
            return;
        }
        int color = ARGB.colorFromFloat(state.camoAmount, state.camoRed, state.camoGreen, state.camoBlue);
        submitNodeCollector.order(1).submitModel(this.getParentModel(), state, poseStack, RenderTypes.entityTranslucent(CAMO_TEXTURE), light,
                LivingEntityRenderer.getOverlayCoords(state, 0.0F), color, null, state.outlineColor);
    }
}

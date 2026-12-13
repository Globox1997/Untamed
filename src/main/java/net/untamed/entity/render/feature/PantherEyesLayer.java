package net.untamed.entity.render.feature;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.LightCoordsUtil;
import net.untamed.UntamedMain;
import net.untamed.entity.model.BlackPantherModel;
import net.untamed.entity.render.state.BlackPantherRenderState;

@Environment(EnvType.CLIENT)
public class PantherEyesLayer extends RenderLayer<BlackPantherRenderState, BlackPantherModel> {

    private static final Identifier EYES_TEXTURE = UntamedMain.identifierOf("textures/entity/black_panther_eyes.png");
    public static final int MAX_LIGHT_FOR_SHINE = 6;

    public PantherEyesLayer(RenderLayerParent<BlackPantherRenderState, BlackPantherModel> renderLayerParent) {
        super(renderLayerParent);
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int light, BlackPantherRenderState state, float yRot, float xRot) {
        if (state.isInvisible || !state.eyesShine) {
            return;
        }
        submitNodeCollector.order(1).submitModel(this.getParentModel(), state, poseStack, RenderTypes.eyes(EYES_TEXTURE), LightCoordsUtil.FULL_BRIGHT,
                OverlayTexture.NO_OVERLAY, state.outlineColor);
    }
}

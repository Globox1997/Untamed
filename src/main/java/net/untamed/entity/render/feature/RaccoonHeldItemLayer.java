package net.untamed.entity.render.feature;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.untamed.entity.model.RaccoonModel;
import net.untamed.entity.render.state.RaccoonRenderState;

@Environment(EnvType.CLIENT)
public class RaccoonHeldItemLayer extends RenderLayer<RaccoonRenderState, RaccoonModel> {

    private static final float ITEM_SCALE = 0.5F;

    public RaccoonHeldItemLayer(RenderLayerParent<RaccoonRenderState, RaccoonModel> renderLayerParent) {
        super(renderLayerParent);
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int light, RaccoonRenderState state, float yRot, float xRot) {
        if (state.heldItem.isEmpty() || state.isInvisible) {
            return;
        }
        poseStack.pushPose();
        this.getParentModel().translateToHead(poseStack);
        poseStack.translate(0.0F, 1.5F / 16.0F, -6.5F / 16.0F);
        poseStack.rotateDegrees(Axis.XP, 90.0F);
        poseStack.scale(ITEM_SCALE, ITEM_SCALE, ITEM_SCALE);
        state.heldItem.submit(poseStack, submitNodeCollector, light, OverlayTexture.NO_OVERLAY, state.outlineColor);
        poseStack.popPose();
    }
}

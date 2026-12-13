package net.untamed.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.untamed.UntamedMain;
import net.untamed.entity.BuffaloEntity;
import net.untamed.entity.model.BuffaloModel;
import net.untamed.entity.render.feature.SleepingEyesFeatureRenderer;
import net.untamed.entity.render.state.BuffaloRenderState;
import net.untamed.init.EntityInit;
import net.untamed.init.RenderInit;

@Environment(EnvType.CLIENT)
public class BuffaloRenderer extends MobRenderer<BuffaloEntity, BuffaloRenderState, BuffaloModel> {

    private static final float ROAMER_SCALE = 1.1F;
    private static final Identifier BUFFALO_LOCATION = UntamedMain.identifierOf("textures/entity/buffalo.png");

    public BuffaloRenderer(EntityRendererProvider.Context context) {
        super(context, new BuffaloModel(context.bakeLayer(RenderInit.BUFFALO_LAYER)), 0.4F);
        this.addLayer(new SleepingEyesFeatureRenderer<>(this, EntityInit.BUFFALO));
    }

    @Override
    public BuffaloRenderState createRenderState() {
        return new BuffaloRenderState();
    }

    @Override
    public void extractRenderState(BuffaloEntity entity, BuffaloRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        state.grazeAmount = entity.getGrazeAmount(partialTick);
        state.restAmount = entity.getRestAmount(partialTick);
        state.warnAmount = entity.getWarnAmount(partialTick);
        state.chargeAmount = entity.getChargeAmount(partialTick);
        state.entityId = entity.getId();
        state.eyesClosed = entity.isResting();
        state.roamer = entity.isRoamer();
    }

    @Override
    public Identifier getTextureLocation(BuffaloRenderState state) {
        return BUFFALO_LOCATION;
    }

    @Override
    protected void scale(BuffaloRenderState state, PoseStack poseStack) {
        if (state.roamer) {
            poseStack.scale(ROAMER_SCALE, ROAMER_SCALE, ROAMER_SCALE);
        }
        if (state.isBaby) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
    }
}

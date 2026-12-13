package net.untamed.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.untamed.UntamedMain;
import net.untamed.entity.GazelleEntity;
import net.untamed.entity.model.GazelleModel;
import net.untamed.entity.render.feature.SleepingEyesFeatureRenderer;
import net.untamed.entity.render.state.GazelleRenderState;
import net.untamed.init.EntityInit;
import net.untamed.init.RenderInit;

@Environment(EnvType.CLIENT)
public class GazelleRenderer extends MobRenderer<GazelleEntity, GazelleRenderState, GazelleModel> {

    private static final Identifier GAZELLE_LOCATION = UntamedMain.identifierOf("textures/entity/gazelle.png");

    public GazelleRenderer(EntityRendererProvider.Context context) {
        super(context, new GazelleModel(context.bakeLayer(RenderInit.GAZELLE_LAYER)), 0.4F);
        this.addLayer(new SleepingEyesFeatureRenderer<>(this, EntityInit.GAZELLE));
    }

    @Override
    public GazelleRenderState createRenderState() {
        return new GazelleRenderState();
    }

    @Override
    public void extractRenderState(GazelleEntity entity, GazelleRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        state.grazeAmount = entity.getGrazeAmount(partialTick);
        state.restAmount = entity.getRestAmount(partialTick);
        state.alertAmount = entity.getAlertAmount(partialTick);
        state.restVariant = entity.getRestVariant();
        state.scanAmount = entity.getScanAmount(partialTick);
        state.stotAmount = entity.getStotAmount(partialTick);
        state.alarmAmount = entity.getAlarmAmount(partialTick);
        state.fleeAmount = entity.getFleeAmount(partialTick);
        state.entityId = entity.getId();
        state.eyesClosed = entity.isResting();
    }

    @Override
    public Identifier getTextureLocation(GazelleRenderState state) {
        return GAZELLE_LOCATION;
    }

    @Override
    protected void scale(GazelleRenderState state, PoseStack poseStack) {
        if (state.isBaby) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
    }
}

package net.untamed.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.untamed.UntamedMain;
import net.untamed.entity.KiwiEntity;
import net.untamed.entity.model.KiwiModel;
import net.untamed.entity.render.feature.SleepingEyesFeatureRenderer;
import net.untamed.entity.render.state.KiwiRenderState;
import net.untamed.init.EntityInit;
import net.untamed.init.RenderInit;

@Environment(EnvType.CLIENT)
public class KiwiRenderer extends MobRenderer<KiwiEntity, KiwiRenderState, KiwiModel> {

    private static final Identifier KIWI_LOCATION = UntamedMain.identifierOf("textures/entity/kiwi.png");

    public KiwiRenderer(EntityRendererProvider.Context context) {
        super(context, new KiwiModel(context.bakeLayer(RenderInit.KIWI_LAYER)), 0.4F);
        this.addLayer(new SleepingEyesFeatureRenderer<>(this, EntityInit.KIWI));
    }

    @Override
    public KiwiRenderState createRenderState() {
        return new KiwiRenderState();
    }

    @Override
    public void extractRenderState(KiwiEntity entity, KiwiRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        state.sleepAmount = entity.getSleepAmount(partialTick);
        state.restVariant = entity.getRestVariant();
        state.probeAmount = entity.getProbeAmount(partialTick);
        state.defendAmount = entity.getDefendAmount(partialTick);
        state.entityId = entity.getId();
        state.eyesClosed = entity.isSleeping();
    }

    @Override
    public Identifier getTextureLocation(KiwiRenderState state) {
        return KIWI_LOCATION;
    }

    @Override
    protected void scale(KiwiRenderState state, PoseStack poseStack) {
        if (state.isBaby) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
    }
}

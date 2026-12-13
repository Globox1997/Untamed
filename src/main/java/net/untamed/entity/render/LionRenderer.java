package net.untamed.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.untamed.UntamedMain;
import net.untamed.entity.LionEntity;
import net.untamed.entity.model.LionModel;
import net.untamed.entity.render.feature.SleepingEyesFeatureRenderer;
import net.untamed.entity.render.state.LionRenderState;
import net.untamed.init.EntityInit;
import net.untamed.init.RenderInit;

@Environment(EnvType.CLIENT)
public class LionRenderer extends MobRenderer<LionEntity, LionRenderState, LionModel> {

    private static final Identifier LION_LOCATION = UntamedMain.identifierOf("textures/entity/lion.png");

    public LionRenderer(EntityRendererProvider.Context context) {
        super(context, new LionModel(context.bakeLayer(RenderInit.LION_LAYER)), 0.9F);
        this.addLayer(new SleepingEyesFeatureRenderer<>(this, EntityInit.LION));
    }

    @Override
    public LionRenderState createRenderState() {
        return new LionRenderState();
    }

    @Override
    public void extractRenderState(LionEntity entity, LionRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        state.sleepAmount = entity.getSleepAmount(partialTick);
        state.stalkAmount = entity.getStalkAmount(partialTick);
        state.roarAmount = entity.getRoarAmount(partialTick);
        state.warnAmount = entity.getWarnAmount(partialTick);
        state.playAmount = entity.getPlayAmount(partialTick);
        state.sleepSide = entity.getRestVariant() == 0 ? 1.0F : -1.0F;
        state.entityId = entity.getId();
        state.eyesClosed = entity.isSleeping();
    }

    @Override
    public Identifier getTextureLocation(LionRenderState state) {
        return LION_LOCATION;
    }

    @Override
    protected void scale(LionRenderState state, PoseStack poseStack) {
        if (state.isBaby) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
    }
}

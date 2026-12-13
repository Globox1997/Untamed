package net.untamed.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.untamed.UntamedMain;
import net.untamed.entity.LionessEntity;
import net.untamed.entity.model.LionessModel;
import net.untamed.entity.render.feature.SleepingEyesFeatureRenderer;
import net.untamed.entity.render.state.LionRenderState;
import net.untamed.init.EntityInit;
import net.untamed.init.RenderInit;

@Environment(EnvType.CLIENT)
public class LionessRenderer extends MobRenderer<LionessEntity, LionRenderState, LionessModel> {

    private static final Identifier LIONESS_LOCATION = UntamedMain.identifierOf("textures/entity/lioness.png");

    public LionessRenderer(EntityRendererProvider.Context context) {
        super(context, new LionessModel(context.bakeLayer(RenderInit.LIONESS_LAYER)), 0.9F);
        this.addLayer(new SleepingEyesFeatureRenderer<>(this, EntityInit.LIONESS));
    }

    @Override
    public LionRenderState createRenderState() {
        return new LionRenderState();
    }

    @Override
    public void extractRenderState(LionessEntity entity, LionRenderState state, float partialTick) {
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
        return LIONESS_LOCATION;
    }

    @Override
    protected void scale(LionRenderState state, PoseStack poseStack) {
        if (state.isBaby) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
    }
}

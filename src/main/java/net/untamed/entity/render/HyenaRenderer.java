package net.untamed.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.untamed.UntamedMain;
import net.untamed.entity.HyenaEntity;
import net.untamed.entity.model.HyenaModel;
import net.untamed.entity.render.feature.SleepingEyesFeatureRenderer;
import net.untamed.entity.render.state.HyenaRenderState;
import net.untamed.init.EntityInit;
import net.untamed.init.RenderInit;

@Environment(EnvType.CLIENT)
public class HyenaRenderer extends MobRenderer<HyenaEntity, HyenaRenderState, HyenaModel> {

    private static final Identifier HYENA_LOCATION = UntamedMain.identifierOf("textures/entity/hyena.png");

    public HyenaRenderer(EntityRendererProvider.Context context) {
        super(context, new HyenaModel(context.bakeLayer(RenderInit.HYENA_LAYER)), 0.6F);
        this.addLayer(new SleepingEyesFeatureRenderer<>(this, EntityInit.HYENA));
    }

    @Override
    public HyenaRenderState createRenderState() {
        return new HyenaRenderState();
    }

    @Override
    public void extractRenderState(HyenaEntity entity, HyenaRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        state.restAmount = entity.getRestAmount(partialTick);
        state.restVariant = entity.getRestVariant();
        state.sniffAmount = entity.getSniffAmount(partialTick);
        state.alertAmount = entity.getAlertAmount(partialTick);
        state.excitedAmount = entity.getExcitedAmount(partialTick);
        state.whoopAmount = entity.getWhoopAmount(partialTick);
        state.eatAmount = entity.getEatAmount(partialTick);
        state.entityId = entity.getId();
        state.eyesClosed = entity.isResting();
    }

    @Override
    public Identifier getTextureLocation(HyenaRenderState state) {
        return HYENA_LOCATION;
    }

    @Override
    protected void scale(HyenaRenderState state, PoseStack poseStack) {
        if (state.isBaby) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
    }
}

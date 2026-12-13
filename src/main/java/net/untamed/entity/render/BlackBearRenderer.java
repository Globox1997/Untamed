package net.untamed.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.untamed.UntamedMain;
import net.untamed.entity.BlackBearEntity;
import net.untamed.entity.model.BlackBearModel;
import net.untamed.entity.render.feature.SleepingEyesFeatureRenderer;
import net.untamed.entity.render.state.BlackBearRenderState;
import net.untamed.init.EntityInit;
import net.untamed.init.RenderInit;

@Environment(EnvType.CLIENT)
public class BlackBearRenderer extends MobRenderer<BlackBearEntity, BlackBearRenderState, BlackBearModel> {

    private static final Identifier BLACK_BEAR_LOCATION = UntamedMain.identifierOf("textures/entity/black_bear.png");

    public BlackBearRenderer(EntityRendererProvider.Context context) {
        super(context, new BlackBearModel(context.bakeLayer(RenderInit.BLACK_BEAR_LAYER)), 0.9F);
        this.addLayer(new SleepingEyesFeatureRenderer<>(this, EntityInit.BLACK_BEAR));
    }

    @Override
    public BlackBearRenderState createRenderState() {
        return new BlackBearRenderState();
    }

    @Override
    public void extractRenderState(BlackBearEntity entity, BlackBearRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        state.standAmount = entity.getStandAmount(partialTick);
        state.restAmount = entity.getRestAmount(partialTick);
        state.forageAmount = entity.getForageAmount(partialTick);
        state.eatAmount = entity.getEatAmount(partialTick);
        state.huffAmount = entity.getHuffAmount(partialTick);
        state.rubAmount = entity.getRubAmount(partialTick);
        state.entityId = entity.getId();
        state.eyesClosed = entity.isResting();
    }

    @Override
    public Identifier getTextureLocation(BlackBearRenderState state) {
        return BLACK_BEAR_LOCATION;
    }

    @Override
    protected void scale(BlackBearRenderState state, PoseStack poseStack) {
        if (state.isBaby) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
    }
}

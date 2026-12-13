package net.untamed.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.untamed.UntamedMain;
import net.untamed.entity.CapybaraEntity;
import net.untamed.entity.model.CapybaraModel;
import net.untamed.entity.render.feature.SleepingEyesFeatureRenderer;
import net.untamed.entity.render.state.CapybaraRenderState;
import net.untamed.init.EntityInit;
import net.untamed.init.RenderInit;

@Environment(EnvType.CLIENT)
public class CapybaraRenderer extends MobRenderer<CapybaraEntity, CapybaraRenderState, CapybaraModel> {

    private static final Identifier CAPYBARA_LOCATION = UntamedMain.identifierOf("textures/entity/capybara.png");

    public CapybaraRenderer(EntityRendererProvider.Context context) {
        super(context, new CapybaraModel(context.bakeLayer(RenderInit.CAPYBARA_LAYER)), 0.5F);
        this.addLayer(new SleepingEyesFeatureRenderer<>(this, EntityInit.CAPYBARA));
    }

    @Override
    public CapybaraRenderState createRenderState() {
        return new CapybaraRenderState();
    }

    @Override
    public void extractRenderState(CapybaraEntity entity, CapybaraRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        state.entityId = entity.getId();
        state.eyesClosed = entity.isResting();
        state.diving = entity.isDiving();
        state.riverbed = entity.isRiverbed();
        state.resting = entity.isResting();
        state.grazing = entity.isGrazing();
        state.onGround = entity.onGround();
    }

    @Override
    public Identifier getTextureLocation(CapybaraRenderState state) {
        return CAPYBARA_LOCATION;
    }

    @Override
    protected void scale(CapybaraRenderState state, PoseStack poseStack) {
        if (state.isBaby) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
    }
}

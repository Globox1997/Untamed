package net.untamed.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.untamed.UntamedMain;
import net.untamed.entity.VultureEntity;
import net.untamed.entity.model.VultureModel;
import net.untamed.entity.render.feature.SleepingEyesFeatureRenderer;
import net.untamed.entity.render.state.VultureRenderState;
import net.untamed.init.EntityInit;
import net.untamed.init.RenderInit;

@Environment(EnvType.CLIENT)
public class VultureRenderer extends MobRenderer<VultureEntity, VultureRenderState, VultureModel> {

    private static final Identifier VULTURE_LOCATION = UntamedMain.identifierOf("textures/entity/vulture.png");

    public VultureRenderer(EntityRendererProvider.Context context) {
        super(context, new VultureModel(context.bakeLayer(RenderInit.VULTURE_LAYER)), 0.4F);
        this.addLayer(new SleepingEyesFeatureRenderer<>(this, EntityInit.VULTURE));
    }

    @Override
    public VultureRenderState createRenderState() {
        return new VultureRenderState();
    }

    @Override
    public void extractRenderState(VultureEntity entity, VultureRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        state.entityId = entity.getId();
        state.eyesClosed = entity.isPerched();
        state.perched = entity.isPerched();
        state.flightState = entity.getFlightState();
        state.action = entity.getAction();
        state.flapping = entity.isFlapping();
        state.bank = entity.getBank(partialTick);
    }

    @Override
    public Identifier getTextureLocation(VultureRenderState state) {
        return VULTURE_LOCATION;
    }

    @Override
    protected void scale(VultureRenderState state, PoseStack poseStack) {
        if (state.isBaby) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
    }
}

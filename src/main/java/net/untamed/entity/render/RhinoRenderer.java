package net.untamed.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.untamed.UntamedMain;
import net.untamed.entity.RhinoEntity;
import net.untamed.entity.model.RhinoModel;
import net.untamed.entity.render.feature.SleepingEyesFeatureRenderer;
import net.untamed.entity.render.state.RhinoRenderState;
import net.untamed.init.EntityInit;
import net.untamed.init.RenderInit;

@Environment(EnvType.CLIENT)
public class RhinoRenderer extends MobRenderer<RhinoEntity, RhinoRenderState, RhinoModel> {

    private static final float ROAMER_SCALE = 1.15F;
    private static final Identifier RHINO_LOCATION = UntamedMain.identifierOf("textures/entity/rhino.png");

    public RhinoRenderer(EntityRendererProvider.Context context) {
        super(context, new RhinoModel(context.bakeLayer(RenderInit.RHINO_LAYER)), 0.9F);
        this.addLayer(new SleepingEyesFeatureRenderer<>(this, EntityInit.RHINO));
    }

    @Override
    public RhinoRenderState createRenderState() {
        return new RhinoRenderState();
    }

    @Override
    public void extractRenderState(RhinoEntity entity, RhinoRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        state.grazeAmount = entity.getGrazeAmount(partialTick);
        state.restAmount = entity.getRestAmount(partialTick);
        state.restVariant = entity.getRestVariant();
        state.warnAmount = entity.getWarnAmount(partialTick);
        state.chargeAmount = entity.getChargeAmount(partialTick);
        state.alertAmount = entity.getAlertAmount(partialTick);
        state.entityId = entity.getId();
        state.eyesClosed = entity.isResting();
        state.roamer = entity.isRoamer();
    }

    @Override
    public Identifier getTextureLocation(RhinoRenderState state) {
        return RHINO_LOCATION;
    }

    @Override
    protected void scale(RhinoRenderState state, PoseStack poseStack) {
        if (state.roamer) {
            poseStack.scale(ROAMER_SCALE, ROAMER_SCALE, ROAMER_SCALE);
        }
        if (state.isBaby) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
    }
}

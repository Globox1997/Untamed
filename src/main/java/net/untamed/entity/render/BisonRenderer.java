package net.untamed.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.untamed.UntamedMain;
import net.untamed.entity.BisonEntity;
import net.untamed.entity.model.BisonModel;
import net.untamed.entity.render.feature.SleepingEyesFeatureRenderer;
import net.untamed.entity.render.state.BisonRenderState;
import net.untamed.init.EntityInit;
import net.untamed.init.RenderInit;

@Environment(EnvType.CLIENT)
public class BisonRenderer extends MobRenderer<BisonEntity, BisonRenderState, BisonModel> {

    private static final float ROAMER_SCALE = 1.1F;
    private static final Identifier BISON_LOCATION = UntamedMain.identifierOf("textures/entity/bison.png");

    public BisonRenderer(EntityRendererProvider.Context context) {
        super(context, new BisonModel(context.bakeLayer(RenderInit.BISON_LAYER)), 0.9F);
        this.addLayer(new SleepingEyesFeatureRenderer<>(this, EntityInit.BISON));
    }

    @Override
    public BisonRenderState createRenderState() {
        return new BisonRenderState();
    }

    @Override
    public void extractRenderState(BisonEntity entity, BisonRenderState state, float partialTick) {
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
    public Identifier getTextureLocation(BisonRenderState state) {
        return BISON_LOCATION;
    }

    @Override
    protected void scale(BisonRenderState state, PoseStack poseStack) {
        if (state.roamer) {
            poseStack.scale(ROAMER_SCALE, ROAMER_SCALE, ROAMER_SCALE);
        }
        if (state.isBaby) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
    }
}

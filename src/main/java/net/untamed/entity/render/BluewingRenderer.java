package net.untamed.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.untamed.UntamedMain;
import net.untamed.entity.BluewingEntity;
import net.untamed.entity.model.BluewingModel;
import net.untamed.entity.render.feature.SleepingEyesFeatureRenderer;
import net.untamed.entity.render.state.BluewingRenderState;
import net.untamed.init.EntityInit;
import net.untamed.init.RenderInit;

@Environment(EnvType.CLIENT)
public class BluewingRenderer extends MobRenderer<BluewingEntity, BluewingRenderState, BluewingModel> {

    private static final Identifier BLUEWING_LOCATION = UntamedMain.identifierOf("textures/entity/bluewing.png");

    public BluewingRenderer(EntityRendererProvider.Context context) {
        super(context, new BluewingModel(context.bakeLayer(RenderInit.BLUEWING_LAYER)), 0.3F);
        this.addLayer(new SleepingEyesFeatureRenderer<>(this, EntityInit.BLUEWING));
    }

    @Override
    public BluewingRenderState createRenderState() {
        return new BluewingRenderState();
    }

    @Override
    public void extractRenderState(BluewingEntity entity, BluewingRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        state.flyAmount = entity.getFlyAmount(partialTick);
        state.sleepAmount = entity.getSleepAmount(partialTick);
        state.beatAmount = entity.getBeatAmount(partialTick);
        state.frozenAmount = entity.getFrozenAmount(partialTick);
        state.entityId = entity.getId();
        state.eyesClosed = entity.isAsleep();
    }

    @Override
    public Identifier getTextureLocation(BluewingRenderState state) {
        return BLUEWING_LOCATION;
    }

    @Override
    protected void scale(BluewingRenderState state, PoseStack poseStack) {
        if (state.isBaby) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
    }
}

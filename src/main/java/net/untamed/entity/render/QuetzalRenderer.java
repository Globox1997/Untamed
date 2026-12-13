package net.untamed.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.untamed.UntamedMain;
import net.untamed.entity.QuetzalEntity;
import net.untamed.entity.model.QuetzalModel;
import net.untamed.entity.render.feature.SleepingEyesFeatureRenderer;
import net.untamed.entity.render.state.QuetzalRenderState;
import net.untamed.init.EntityInit;
import net.untamed.init.RenderInit;

@Environment(EnvType.CLIENT)
public class QuetzalRenderer extends MobRenderer<QuetzalEntity, QuetzalRenderState, QuetzalModel> {

    private static final Identifier QUETZAL_LOCATION = UntamedMain.identifierOf("textures/entity/quetzal.png");

    public QuetzalRenderer(EntityRendererProvider.Context context) {
        super(context, new QuetzalModel(context.bakeLayer(RenderInit.QUETZAL_LAYER)), 0.3F);
        this.addLayer(new SleepingEyesFeatureRenderer<>(this, EntityInit.QUETZAL));
    }

    @Override
    public QuetzalRenderState createRenderState() {
        return new QuetzalRenderState();
    }

    @Override
    public void extractRenderState(QuetzalEntity entity, QuetzalRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        state.flyAmount = entity.getFlyAmount(partialTick);
        state.hoverAmount = entity.getHoverAmount(partialTick);
        state.sleepAmount = entity.getSleepAmount(partialTick);
        state.frozenAmount = entity.getFrozenAmount(partialTick);
        state.longPlumes = entity.hasPlumes();
        state.entityId = entity.getId();
        state.eyesClosed = entity.isAsleep();
    }

    @Override
    public Identifier getTextureLocation(QuetzalRenderState state) {
        return QUETZAL_LOCATION;
    }

    @Override
    protected void scale(QuetzalRenderState state, PoseStack poseStack) {
        if (state.isBaby) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
    }
}

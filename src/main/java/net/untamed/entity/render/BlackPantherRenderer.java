package net.untamed.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.untamed.UntamedMain;
import net.untamed.entity.BlackPantherEntity;
import net.untamed.entity.model.BlackPantherModel;
import net.untamed.entity.render.feature.PantherEyesLayer;
import net.untamed.entity.render.feature.SleepingEyesFeatureRenderer;
import net.untamed.entity.render.state.BlackPantherRenderState;
import net.untamed.init.EntityInit;
import net.untamed.init.RenderInit;

@Environment(EnvType.CLIENT)
public class BlackPantherRenderer extends MobRenderer<BlackPantherEntity, BlackPantherRenderState, BlackPantherModel> {

    private static final Identifier BLACK_PANTHER_LOCATION = UntamedMain.identifierOf("textures/entity/black_panther.png");

    public BlackPantherRenderer(EntityRendererProvider.Context context) {
        super(context, new BlackPantherModel(context.bakeLayer(RenderInit.BLACK_PANTHER_LAYER)), 0.9F);
        this.addLayer(new SleepingEyesFeatureRenderer<>(this, EntityInit.BLACK_PANTHER));
        this.addLayer(new PantherEyesLayer(this));
    }

    @Override
    public BlackPantherRenderState createRenderState() {
        return new BlackPantherRenderState();
    }

    @Override
    public void extractRenderState(BlackPantherEntity entity, BlackPantherRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        state.stalkAmount = entity.getStalkAmount(partialTick);
        state.pounceAmount = entity.getPounceAmount(partialTick);
        state.restAmount = entity.getRestAmount(partialTick);
        state.restVariant = entity.getRestVariant();
        state.snarlAmount = entity.getSnarlAmount(partialTick);
        state.fishAmount = entity.getFishAmount(partialTick);
        state.entityId = entity.getId();
        state.eyesClosed = entity.isResting();
        state.eyesShine = !entity.isResting() && entity.level().getMaxLocalRawBrightness(entity.blockPosition().above()) <= PantherEyesLayer.MAX_LIGHT_FOR_SHINE;
    }

    @Override
    public Identifier getTextureLocation(BlackPantherRenderState state) {
        return BLACK_PANTHER_LOCATION;
    }

    @Override
    protected void scale(BlackPantherRenderState state, PoseStack poseStack) {
        if (state.isBaby) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
    }
}

package net.untamed.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.untamed.UntamedMain;
import net.untamed.entity.SnowLeopardEntity;
import net.untamed.entity.model.SnowLeopardModel;
import net.untamed.entity.render.feature.SleepingEyesFeatureRenderer;
import net.untamed.entity.render.state.SnowLeopardRenderState;
import net.untamed.init.EntityInit;
import net.untamed.init.RenderInit;

@Environment(EnvType.CLIENT)
public class SnowLeopardRenderer extends MobRenderer<SnowLeopardEntity, SnowLeopardRenderState, SnowLeopardModel> {

    private static final float MODEL_SCALE = 0.8F;
    private static final Identifier SNOW_LEOPARD_LOCATION = UntamedMain.identifierOf("textures/entity/snow_leopard.png");

    public SnowLeopardRenderer(EntityRendererProvider.Context context) {
        super(context, new SnowLeopardModel(context.bakeLayer(RenderInit.SNOW_LEOPARD_LAYER)), 0.7F);
        this.addLayer(new SleepingEyesFeatureRenderer<>(this, EntityInit.SNOW_LEOPARD));
    }

    @Override
    public SnowLeopardRenderState createRenderState() {
        return new SnowLeopardRenderState();
    }

    @Override
    public void extractRenderState(SnowLeopardEntity entity, SnowLeopardRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        state.stalkAmount = entity.getStalkAmount(partialTick);
        state.pounceAmount = entity.getPounceAmount(partialTick);
        state.restAmount = entity.getRestAmount(partialTick);
        state.restVariant = entity.getRestVariant();
        state.snarlAmount = entity.getSnarlAmount(partialTick);
        state.airborne = !entity.onGround() && !entity.isInWater() && !entity.isPassenger();
        BlockPos pos = entity.blockPosition();
        state.cold = entity.level().getBiome(pos).value().coldEnoughToSnow(pos, entity.level().getSeaLevel());
        state.turnRate = Mth.clamp(Mth.wrapDegrees(entity.getYRot() - entity.yRotO), -15.0F, 15.0F);
        state.entityId = entity.getId();
        state.eyesClosed = entity.isResting();
    }

    @Override
    public Identifier getTextureLocation(SnowLeopardRenderState state) {
        return SNOW_LEOPARD_LOCATION;
    }

    @Override
    protected void scale(SnowLeopardRenderState state, PoseStack poseStack) {
        poseStack.scale(MODEL_SCALE, MODEL_SCALE, MODEL_SCALE);
        if (state.isBaby) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
    }
}

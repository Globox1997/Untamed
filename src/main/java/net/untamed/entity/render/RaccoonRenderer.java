package net.untamed.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemDisplayContext;
import net.untamed.UntamedMain;
import net.untamed.entity.RaccoonEntity;
import net.untamed.entity.model.RaccoonModel;
import net.untamed.entity.render.feature.RaccoonHeldItemLayer;
import net.untamed.entity.render.feature.SleepingEyesFeatureRenderer;
import net.untamed.entity.render.state.RaccoonRenderState;
import net.untamed.init.EntityInit;
import net.untamed.init.RenderInit;

@Environment(EnvType.CLIENT)
public class RaccoonRenderer extends MobRenderer<RaccoonEntity, RaccoonRenderState, RaccoonModel> {

    private static final Identifier RACCOON_LOCATION = UntamedMain.identifierOf("textures/entity/raccoon.png");

    public RaccoonRenderer(EntityRendererProvider.Context context) {
        super(context, new RaccoonModel(context.bakeLayer(RenderInit.RACCOON_LAYER)), 0.4F);
        this.addLayer(new SleepingEyesFeatureRenderer<>(this, EntityInit.RACCOON));
        this.addLayer(new RaccoonHeldItemLayer(this));
    }

    @Override
    public RaccoonRenderState createRenderState() {
        return new RaccoonRenderState();
    }

    @Override
    public void extractRenderState(RaccoonEntity entity, RaccoonRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        state.restAmount = entity.getRestAmount(partialTick);
        state.douseAmount = entity.getDouseAmount(partialTick);
        state.sitAmount = entity.getSitAmount(partialTick);
        state.hissAmount = entity.getHissAmount(partialTick);
        state.forageAmount = entity.getForageAmount(partialTick);
        state.restVariant = entity.getRestVariant();
        state.entityId = entity.getId();
        state.eyesClosed = entity.isResting();
        this.itemModelResolver.updateForLiving(state.heldItem, entity.getItemBySlot(EquipmentSlot.MAINHAND), ItemDisplayContext.GROUND, entity);
    }

    @Override
    public Identifier getTextureLocation(RaccoonRenderState state) {
        return RACCOON_LOCATION;
    }

    @Override
    protected void scale(RaccoonRenderState state, PoseStack poseStack) {
        if (state.isBaby) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
    }
}

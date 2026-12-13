package net.untamed.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.untamed.UntamedMain;
import net.untamed.entity.OctopusEntity;
import net.untamed.entity.model.OctopusModel;
import net.untamed.entity.render.feature.OctopusCamoLayer;
import net.untamed.entity.render.feature.SleepingEyesFeatureRenderer;
import net.untamed.entity.render.state.OctopusRenderState;
import net.untamed.init.EntityInit;
import net.untamed.init.RenderInit;

@Environment(EnvType.CLIENT)
public class OctopusRenderer extends MobRenderer<OctopusEntity, OctopusRenderState, OctopusModel> {

    private static final Identifier OCTOPUS_LOCATION = UntamedMain.identifierOf("textures/entity/octopus.png");

    public OctopusRenderer(EntityRendererProvider.Context context) {
        super(context, new OctopusModel(context.bakeLayer(RenderInit.OCTOPUS_LAYER)), 0.5F);
        this.addLayer(new SleepingEyesFeatureRenderer<>(this, EntityInit.OCTOPUS));
        this.addLayer(new OctopusCamoLayer(this));
    }

    @Override
    public OctopusRenderState createRenderState() {
        return new OctopusRenderState();
    }

    @Override
    public void extractRenderState(OctopusEntity entity, OctopusRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        state.restAmount = entity.getRestAmount(partialTick);
        state.jetAmount = entity.getJetAmount(partialTick);
        state.threatAmount = entity.getThreatAmount(partialTick);
        state.pounceAmount = entity.getPounceAmount(partialTick);
        state.reachAmount = entity.getReachAmount(partialTick);
        state.stalkAmount = entity.getStalkAmount(partialTick);
        float threat = state.threatAmount;
        state.tint = ARGB.colorFromFloat(1.0F, Mth.lerp(threat, 1.0F, 0.55F), Mth.lerp(threat, 1.0F, 0.2F), Mth.lerp(threat, 1.0F, 0.15F));
        state.entityId = entity.getId();
        state.eyesClosed = entity.isResting();
        state.crawling = entity.isCrawling();
        state.camoAmount = entity.getCamoAmount(partialTick);
        state.camoRed = entity.getCamoRed(partialTick);
        state.camoGreen = entity.getCamoGreen(partialTick);
        state.camoBlue = entity.getCamoBlue(partialTick);
    }

    @Override
    public Identifier getTextureLocation(OctopusRenderState state) {
        return OCTOPUS_LOCATION;
    }

    @Override
    protected void scale(OctopusRenderState state, PoseStack poseStack) {
        if (state.isBaby) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
    }

    @Override
    protected int getModelTint(OctopusRenderState state) {
        return state.tint;
    }
}

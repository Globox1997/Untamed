package net.untamed.entity.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class GazelleRenderState extends UntamedRenderState {

    public float grazeAmount;
    public float restAmount;
    public float alertAmount;
    public int restVariant;
    public float scanAmount;
    public float stotAmount;
    public float alarmAmount;
    public float fleeAmount;
}

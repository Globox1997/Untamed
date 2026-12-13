package net.untamed.entity.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class RhinoRenderState extends UntamedRenderState {
    public boolean roamer;

    public float grazeAmount;
    public float restAmount;
    public int restVariant;
    public float warnAmount;
    public float chargeAmount;
    public float alertAmount;
}

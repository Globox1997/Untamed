package net.untamed.entity.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class BuffaloRenderState extends UntamedRenderState {
    public boolean roamer;

    public float grazeAmount;
    public float restAmount;
    public float warnAmount;
    public float chargeAmount;
}

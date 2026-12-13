package net.untamed.entity.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class HyenaRenderState extends UntamedRenderState {

    public float restAmount;
    public int restVariant;
    public float sniffAmount;
    public float alertAmount;
    public float excitedAmount;
    public float whoopAmount;
    public float eatAmount;
}

package net.untamed.entity.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class SnowLeopardRenderState extends UntamedRenderState {

    public float stalkAmount;
    public float pounceAmount;
    public float restAmount;
    public int restVariant;
    public float snarlAmount;
    public boolean airborne;
    public boolean cold;
    public float turnRate;
}

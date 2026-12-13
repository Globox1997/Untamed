package net.untamed.entity.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class BlackPantherRenderState extends UntamedRenderState {
    public boolean eyesShine;

    public float stalkAmount;
    public float pounceAmount;
    public float restAmount;
    public int restVariant;
    public float snarlAmount;
    public float fishAmount;
}

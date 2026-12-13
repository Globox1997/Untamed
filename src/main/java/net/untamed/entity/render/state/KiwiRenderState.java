package net.untamed.entity.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class KiwiRenderState extends UntamedRenderState {

    public float sleepAmount;
    public int restVariant;
    public float probeAmount;
    public float defendAmount;
}

package net.untamed.entity.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class LionRenderState extends UntamedRenderState {

    public float sleepAmount;
    public float stalkAmount;
    public float roarAmount;
    public float warnAmount;
    public float playAmount;
    public float sleepSide;
}

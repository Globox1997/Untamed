package net.untamed.entity.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class BluewingRenderState extends UntamedRenderState {

    public float flyAmount;
    public float sleepAmount;
    public float beatAmount;
    public float frozenAmount;
}

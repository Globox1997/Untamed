package net.untamed.entity.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class VultureRenderState extends UntamedRenderState {

    public boolean perched;
    public int flightState;
    public int action;
    public boolean flapping;
    public float bank;
}

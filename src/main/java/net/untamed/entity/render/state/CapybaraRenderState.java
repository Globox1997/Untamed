package net.untamed.entity.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class CapybaraRenderState extends UntamedRenderState {

    public boolean diving;
    public boolean riverbed;
    public boolean resting;
    public boolean grazing;
    public boolean onGround;
}

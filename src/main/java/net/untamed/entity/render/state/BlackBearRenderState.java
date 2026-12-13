package net.untamed.entity.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class BlackBearRenderState extends UntamedRenderState {

    public float standAmount;
    public float restAmount;
    public float forageAmount;
    public float eatAmount;
    public float huffAmount;
    public float rubAmount;
}

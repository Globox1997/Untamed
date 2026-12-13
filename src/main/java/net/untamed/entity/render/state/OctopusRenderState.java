package net.untamed.entity.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class OctopusRenderState extends UntamedRenderState {
    public boolean crawling;
    public float camoAmount;
    public float camoRed;
    public float camoGreen;
    public float camoBlue;

    public float restAmount;
    public float jetAmount;
    public float threatAmount;
    public float pounceAmount;
    public float reachAmount;
    public float stalkAmount;
    public int tint;
}

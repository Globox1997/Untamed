package net.untamed.entity.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class QuetzalRenderState extends UntamedRenderState {

    public float flyAmount;
    public float hoverAmount;
    public float sleepAmount;
    public float frozenAmount;
    public boolean longPlumes;
}

package net.untamed.entity.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.item.ItemStackRenderState;

@Environment(EnvType.CLIENT)
public class RaccoonRenderState extends UntamedRenderState {
    public final ItemStackRenderState heldItem = new ItemStackRenderState();

    public float restAmount;
    public float douseAmount;
    public float sitAmount;
    public float hissAmount;
    public float forageAmount;
    public int restVariant;
}

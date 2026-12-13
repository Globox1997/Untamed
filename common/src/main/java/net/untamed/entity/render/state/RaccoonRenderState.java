package net.untamed.entity.render.state;

import net.minecraft.client.renderer.item.ItemStackRenderState;

public class RaccoonRenderState extends UntamedRenderState {
    public final ItemStackRenderState heldItem = new ItemStackRenderState();

    public float restAmount;
    public float douseAmount;
    public float sitAmount;
    public float hissAmount;
    public float forageAmount;
    public int restVariant;
}

package net.untamed.mixin;

import net.minecraft.world.entity.schedule.Activity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

// Target: Activity.<init>(String). Reason: the constructor is private in vanilla and common code needs to create the vulture night activity.
@Mixin(Activity.class)
public interface ActivityInvoker {

    @Invoker("<init>")
    static Activity untamed$create(String name) {
        throw new AssertionError();
    }
}

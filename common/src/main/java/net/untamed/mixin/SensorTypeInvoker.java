package net.untamed.mixin;

import net.minecraft.world.entity.ai.sensing.Sensor;
import net.minecraft.world.entity.ai.sensing.SensorType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.function.Supplier;

// Target: SensorType.<init>(Supplier). Reason: the constructor is private in vanilla and common code needs to create the capybara sensors.
@Mixin(SensorType.class)
public interface SensorTypeInvoker {

    @Invoker("<init>")
    static <U extends Sensor<?>> SensorType<U> untamed$create(Supplier<U> factory) {
        throw new AssertionError();
    }
}

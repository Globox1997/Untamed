package net.untamed.init;

import com.mojang.datafixers.util.Unit;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.sensing.Sensor;
import net.minecraft.world.entity.ai.sensing.SensorType;
import net.minecraft.world.entity.ai.sensing.TemptingSensor;
import net.minecraft.world.entity.schedule.Activity;
import net.untamed.UntamedMain;
import net.untamed.entity.ai.capybara.CapybaraAi;
import net.untamed.entity.ai.sensor.CapybaraPredatorsSensor;
import net.untamed.entity.ai.sensor.HerdSensor;
import net.untamed.mixin.ActivityInvoker;
import net.untamed.mixin.SensorTypeInvoker;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

public class BrainInit {

    private static final Map<Identifier, MemoryModuleType<?>> MEMORIES = new LinkedHashMap<>();
    private static final Map<Identifier, SensorType<?>> SENSORS = new LinkedHashMap<>();
    private static final Map<Identifier, Activity> ACTIVITIES = new LinkedHashMap<>();

    public static final MemoryModuleType<LivingEntity> NEAREST_VISIBLE_PREDATOR = registerMemory("nearest_visible_predator");
    public static final MemoryModuleType<List<LivingEntity>> NEAREST_HERD_MEMBERS = registerMemory("nearest_herd_members");
    public static final MemoryModuleType<Unit> LOOK_AT_PLAYER_COOLDOWN = registerMemory("look_at_player_cooldown");
    public static final MemoryModuleType<Unit> IDLE_REST = registerMemory("idle_rest");
    public static final MemoryModuleType<Unit> IS_DAYTIME = registerMemory("is_daytime");

    public static final SensorType<CapybaraPredatorsSensor> CAPYBARA_PREDATORS = registerSensor("capybara_predators", CapybaraPredatorsSensor::new);
    public static final SensorType<HerdSensor> CAPYBARA_HERD = registerSensor("capybara_herd", () -> new HerdSensor(40, 8));
    public static final SensorType<TemptingSensor> CAPYBARA_TEMPTATIONS = registerSensor("capybara_temptations", () -> new TemptingSensor(CapybaraAi.getTemptations()));

    public static final Activity NIGHT = registerActivity("night");

    private static <U> MemoryModuleType<U> registerMemory(String name) {
        MemoryModuleType<U> memory = new MemoryModuleType<>(Optional.empty());
        MEMORIES.put(UntamedMain.identifierOf(name), memory);
        return memory;
    }

    private static <U extends Sensor<?>> SensorType<U> registerSensor(String name, Supplier<U> factory) {
        SensorType<U> sensor = SensorTypeInvoker.untamed$create(factory);
        SENSORS.put(UntamedMain.identifierOf(name), sensor);
        return sensor;
    }

    private static Activity registerActivity(String name) {
        Activity activity = ActivityInvoker.untamed$create(name);
        ACTIVITIES.put(UntamedMain.identifierOf(name), activity);
        return activity;
    }

    public static void registerMemories(BiConsumer<Identifier, MemoryModuleType<?>> registrar) {
        MEMORIES.forEach(registrar);
    }

    public static void registerSensors(BiConsumer<Identifier, SensorType<?>> registrar) {
        SENSORS.forEach(registrar);
    }

    public static void registerActivities(BiConsumer<Identifier, Activity> registrar) {
        ACTIVITIES.forEach(registrar);
    }
}

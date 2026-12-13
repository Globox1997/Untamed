package net.untamed.init;

import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.untamed.UntamedMain;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

public class SoundInit {

    private static final List<SoundEvent> SOUNDS = new ArrayList<>();

    public static SoundEvent KIWI_IDLE_EVENT = create("kiwi_idle");
    public static SoundEvent KIWI_HURT_EVENT = create("kiwi_hurt");
    public static SoundEvent KIWI_DEATH_EVENT = create("kiwi_death");
    public static SoundEvent KIWI_STEP_EVENT = create("kiwi_step");

    public static SoundEvent BISON_IDLE_EVENT = create("bison_idle");
    public static SoundEvent BISON_HURT_EVENT = create("bison_hurt");
    public static SoundEvent BISON_DEATH_EVENT = create("bison_death");
    public static SoundEvent BISON_STEP_EVENT = create("bison_step");
    public static SoundEvent BISON_WARNING_EVENT = create("bison_warning");

    public static SoundEvent BUFFALO_IDLE_EVENT = create("buffalo_idle");
    public static SoundEvent BUFFALO_HURT_EVENT = create("buffalo_hurt");
    public static SoundEvent BUFFALO_DEATH_EVENT = create("buffalo_death");
    public static SoundEvent BUFFALO_STEP_EVENT = create("buffalo_step");
    public static SoundEvent BUFFALO_WARNING_EVENT = create("buffalo_warning");

    public static SoundEvent LION_IDLE_EVENT = create("lion_idle");
    public static SoundEvent LION_HURT_EVENT = create("lion_hurt");
    public static SoundEvent LION_DEATH_EVENT = create("lion_death");
    public static SoundEvent LION_STEP_EVENT = create("lion_step");
    public static SoundEvent LION_ROARING_EVENT = create("lion_roaring");
    public static SoundEvent LION_SLEEPING_EVENT = create("lion_sleeping");

    public static SoundEvent OCTOPUS_IDLE_EVENT = create("octopus_idle");
    public static SoundEvent OCTOPUS_HURT_EVENT = create("octopus_hurt");
    public static SoundEvent OCTOPUS_DEATH_EVENT = create("octopus_death");
    public static SoundEvent OCTOPUS_STEP_EVENT = create("octopus_step");

    public static SoundEvent BLACK_BEAR_IDLE_EVENT = create("black_bear_idle");
    public static SoundEvent BLACK_BEAR_HURT_EVENT = create("black_bear_hurt");
    public static SoundEvent BLACK_BEAR_DEATH_EVENT = create("black_bear_death");
    public static SoundEvent BLACK_BEAR_STEP_EVENT = create("black_bear_step");
    public static SoundEvent BLACK_BEAR_ATTACK_EVENT = create("black_bear_attack");

    public static SoundEvent BLACK_PANTHER_IDLE_EVENT = create("black_panther_idle");
    public static SoundEvent BLACK_PANTHER_HURT_EVENT = create("black_panther_hurt");
    public static SoundEvent BLACK_PANTHER_DEATH_EVENT = create("black_panther_death");
    public static SoundEvent BLACK_PANTHER_STEP_EVENT = create("black_panther_step");
    public static SoundEvent BLACK_PANTHER_ATTACK_EVENT = create("black_panther_attack");

    public static SoundEvent CAPYBARA_IDLE_EVENT = create("capybara_idle");
    public static SoundEvent CAPYBARA_HURT_EVENT = create("capybara_hurt");
    public static SoundEvent CAPYBARA_DEATH_EVENT = create("capybara_death");
    public static SoundEvent CAPYBARA_STEP_EVENT = create("capybara_step");

    public static SoundEvent RHINO_IDLE_EVENT = create("rhino_idle");
    public static SoundEvent RHINO_HURT_EVENT = create("rhino_hurt");
    public static SoundEvent RHINO_DEATH_EVENT = create("rhino_death");
    public static SoundEvent RHINO_STEP_EVENT = create("rhino_step");
    public static SoundEvent RHINO_ATTACK_EVENT = create("rhino_attack");

    public static SoundEvent VULTURE_IDLE_EVENT = create("vulture_idle");
    public static SoundEvent VULTURE_HURT_EVENT = create("vulture_hurt");
    public static SoundEvent VULTURE_DEATH_EVENT = create("vulture_death");
    public static SoundEvent VULTURE_FLAP_EVENT = create("vulture_flap");

    public static SoundEvent HYENA_IDLE_EVENT = create("hyena_idle");
    public static SoundEvent HYENA_HURT_EVENT = create("hyena_hurt");
    public static SoundEvent HYENA_DEATH_EVENT = create("hyena_death");
    public static SoundEvent HYENA_STEP_EVENT = create("hyena_step");
    public static SoundEvent HYENA_ATTACK_EVENT = create("hyena_attack");
    public static SoundEvent HYENA_WHOOP_EVENT = create("hyena_whoop");

    public static SoundEvent GAZELLE_IDLE_EVENT = create("gazelle_idle");
    public static SoundEvent GAZELLE_HURT_EVENT = create("gazelle_hurt");
    public static SoundEvent GAZELLE_DEATH_EVENT = create("gazelle_death");
    public static SoundEvent GAZELLE_STEP_EVENT = create("gazelle_step");

    public static SoundEvent RACCOON_IDLE_EVENT = create("raccoon_idle");
    public static SoundEvent RACCOON_HURT_EVENT = create("raccoon_hurt");
    public static SoundEvent RACCOON_DEATH_EVENT = create("raccoon_death");
    public static SoundEvent RACCOON_STEP_EVENT = create("raccoon_step");

    public static SoundEvent SNOW_LEOPARD_IDLE_EVENT = create("snow_leopard_idle");
    public static SoundEvent SNOW_LEOPARD_HURT_EVENT = create("snow_leopard_hurt");
    public static SoundEvent SNOW_LEOPARD_DEATH_EVENT = create("snow_leopard_death");
    public static SoundEvent SNOW_LEOPARD_STEP_EVENT = create("snow_leopard_step");
    public static SoundEvent SNOW_LEOPARD_ATTACK_EVENT = create("snow_leopard_attack");
    public static SoundEvent SNOW_LEOPARD_PRUSTEN_EVENT = create("snow_leopard_prusten");
    public static SoundEvent SNOW_LEOPARD_YOWL_EVENT = create("snow_leopard_yowl");

    public static SoundEvent BIRD_IDLE_EVENT = create("bird_idle");
    public static SoundEvent BIRD_HURT_EVENT = create("bird_hurt");
    public static SoundEvent BIRD_DEATH_EVENT = create("bird_death");
    public static SoundEvent BIRD_FLAP_EVENT = create("bird_flap");

    private static SoundEvent create(String id) {
        SoundEvent soundEvent = SoundEvent.createVariableRangeEvent(UntamedMain.identifierOf(id));
        SOUNDS.add(soundEvent);
        return soundEvent;
    }

    public static void register(BiConsumer<Identifier, SoundEvent> registrar) {
        for (SoundEvent soundEvent : SOUNDS) {
            registrar.accept(soundEvent.location(), soundEvent);
        }
    }

}

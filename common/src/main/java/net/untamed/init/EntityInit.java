package net.untamed.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.untamed.UntamedMain;
import net.untamed.entity.*;

import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

public class EntityInit {

    public static EntityType<LionEntity> LION;
    public static EntityType<LionessEntity> LIONESS;
    public static EntityType<RhinoEntity> RHINO;
    public static EntityType<CapybaraEntity> CAPYBARA;
    public static EntityType<OctopusEntity> OCTOPUS;
    public static EntityType<KiwiEntity> KIWI;
    public static EntityType<BlackBearEntity> BLACK_BEAR;
    public static EntityType<BuffaloEntity> BUFFALO;
    public static EntityType<BisonEntity> BISON;
    public static EntityType<VultureEntity> VULTURE;
    public static EntityType<BlackPantherEntity> BLACK_PANTHER;
    public static EntityType<HyenaEntity> HYENA;
    public static EntityType<GazelleEntity> GAZELLE;
    public static EntityType<RaccoonEntity> RACCOON;
    public static EntityType<SnowLeopardEntity> SNOW_LEOPARD;
    public static EntityType<QuetzalEntity> QUETZAL;
    public static EntityType<BluewingEntity> BLUEWING;

    public static void register(BiConsumer<Identifier, EntityType<?>> registrar) {
        LION = create(registrar, "lion", EntityType.Builder.of(LionEntity::new, MobCategory.CREATURE).sized(1.5F, 1.5F).clientTrackingRange(10));
        LIONESS = create(registrar, "lioness", EntityType.Builder.of(LionessEntity::new, MobCategory.CREATURE).sized(1.4F, 1.4F).clientTrackingRange(10));
        RHINO = create(registrar, "rhino", EntityType.Builder.of(RhinoEntity::new, MobCategory.CREATURE).sized(1.6F, 1.5F).clientTrackingRange(10));
        CAPYBARA = create(registrar, "capybara", EntityType.Builder.of(CapybaraEntity::new, MobCategory.CREATURE).sized(0.9F, 0.75F).clientTrackingRange(10));
        OCTOPUS = create(registrar, "octopus", EntityType.Builder.of(OctopusEntity::new, MobCategory.WATER_CREATURE).sized(0.9F, 0.8F).clientTrackingRange(10));
        KIWI = create(registrar, "kiwi", EntityType.Builder.of(KiwiEntity::new, MobCategory.CREATURE).sized(0.54F, 0.64F).clientTrackingRange(10));
        BLACK_BEAR = create(registrar, "black_bear", EntityType.Builder.of(BlackBearEntity::new, MobCategory.CREATURE).sized(1.2F, 1.0F).clientTrackingRange(10));
        BUFFALO = create(registrar, "buffalo", EntityType.Builder.of(BuffaloEntity::new, MobCategory.CREATURE).sized(1.4F, 1.7F).clientTrackingRange(10));
        BISON = create(registrar, "bison", EntityType.Builder.of(BisonEntity::new, MobCategory.CREATURE).sized(1.8F, 1.7F).clientTrackingRange(10));
        VULTURE = create(registrar, "vulture", EntityType.Builder.of(VultureEntity::new, MobCategory.CREATURE).sized(0.85F, 1.0F).clientTrackingRange(10));
        BLACK_PANTHER = create(registrar, "black_panther", EntityType.Builder.of(BlackPantherEntity::new, MobCategory.CREATURE).sized(1.55F, 1.5F).clientTrackingRange(10));
        HYENA = create(registrar, "hyena", EntityType.Builder.of(HyenaEntity::new, MobCategory.CREATURE).sized(0.9F, 1.2F).clientTrackingRange(10));
        GAZELLE = create(registrar, "gazelle", EntityType.Builder.of(GazelleEntity::new, MobCategory.CREATURE).sized(0.7F, 1.45F).clientTrackingRange(10).eyeHeight(1.4f));
        RACCOON = create(registrar, "raccoon", EntityType.Builder.of(RaccoonEntity::new, MobCategory.CREATURE).sized(0.75F, 0.7F).clientTrackingRange(10));
        SNOW_LEOPARD = create(registrar, "snow_leopard", EntityType.Builder.of(SnowLeopardEntity::new, MobCategory.CREATURE).sized(1.25F, 1.2F).clientTrackingRange(10));
        QUETZAL = create(registrar, "quetzal", EntityType.Builder.of(QuetzalEntity::new, MobCategory.CREATURE).sized(0.4F, 0.9F).clientTrackingRange(8));
        BLUEWING = create(registrar, "bluewing", EntityType.Builder.of(BluewingEntity::new, MobCategory.CREATURE).sized(0.5F, 0.5F).clientTrackingRange(8));
    }

    public static void registerAttributes(BiConsumer<EntityType<? extends LivingEntity>, AttributeSupplier> registrar) {
        registrar.accept(LION, LionEntity.createAttributes().build());
        registrar.accept(LIONESS, LionessEntity.createAttributes().build());
        registrar.accept(RHINO, RhinoEntity.createAttributes().build());
        registrar.accept(CAPYBARA, CapybaraEntity.createAttributes().build());
        registrar.accept(OCTOPUS, OctopusEntity.createAttributes().build());
        registrar.accept(KIWI, KiwiEntity.createAttributes().build());
        registrar.accept(BLACK_BEAR, BlackBearEntity.createAttributes().build());
        registrar.accept(BUFFALO, BuffaloEntity.createAttributes().build());
        registrar.accept(BISON, BisonEntity.createAttributes().build());
        registrar.accept(VULTURE, VultureEntity.createAttributes().build());
        registrar.accept(BLACK_PANTHER, BlackPantherEntity.createAttributes().build());
        registrar.accept(HYENA, HyenaEntity.createAttributes().build());
        registrar.accept(GAZELLE, GazelleEntity.createAttributes().build());
        registrar.accept(RACCOON, RaccoonEntity.createAttributes().build());
        registrar.accept(SNOW_LEOPARD, SnowLeopardEntity.createAttributes().build());
        registrar.accept(QUETZAL, QuetzalEntity.createAttributes().build());
        registrar.accept(BLUEWING, BluewingEntity.createAttributes().build());
    }

    public static List<Map.Entry<String, EntityType<?>>> spawnEggEntities() {
        return List.of(
                Map.entry("lion", LION),
                Map.entry("lioness", LIONESS),
                Map.entry("rhino", RHINO),
                Map.entry("capybara", CAPYBARA),
                Map.entry("octopus", OCTOPUS),
                Map.entry("kiwi", KIWI),
                Map.entry("black_bear", BLACK_BEAR),
                Map.entry("buffalo", BUFFALO),
                Map.entry("bison", BISON),
                Map.entry("vulture", VULTURE),
                Map.entry("black_panther", BLACK_PANTHER),
                Map.entry("hyena", HYENA),
                Map.entry("gazelle", GAZELLE),
                Map.entry("raccoon", RACCOON),
                Map.entry("snow_leopard", SNOW_LEOPARD),
                Map.entry("quetzal", QUETZAL),
                Map.entry("bluewing", BLUEWING));
    }

    private static <T extends Entity> EntityType<T> create(BiConsumer<Identifier, EntityType<?>> registrar, String id, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, UntamedMain.identifierOf(id));
        EntityType<T> entityType = builder.build(key);
        registrar.accept(key.identifier(), entityType);
        return entityType;
    }
}

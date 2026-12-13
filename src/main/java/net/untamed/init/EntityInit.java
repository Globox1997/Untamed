package net.untamed.init;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.untamed.UntamedMain;
import net.untamed.entity.*;

public class EntityInit {

    public static final EntityType<LionEntity> LION = register(
            "lion", EntityType.Builder.of(LionEntity::new, MobCategory.CREATURE).sized(1.5F, 1.5F).clientTrackingRange(10));
    public static final EntityType<LionessEntity> LIONESS = register(
            "lioness", EntityType.Builder.of(LionessEntity::new, MobCategory.CREATURE).sized(1.4F, 1.4F).clientTrackingRange(10));
    public static final EntityType<RhinoEntity> RHINO = register(
            "rhino", EntityType.Builder.of(RhinoEntity::new, MobCategory.CREATURE).sized(1.6F, 1.5F).clientTrackingRange(10));
    public static final EntityType<CapybaraEntity> CAPYBARA = register(
            "capybara", EntityType.Builder.of(CapybaraEntity::new, MobCategory.CREATURE).sized(0.9F, 0.75F).clientTrackingRange(10));
    public static final EntityType<OctopusEntity> OCTOPUS = register(
            "octopus", EntityType.Builder.of(OctopusEntity::new, MobCategory.WATER_CREATURE).sized(0.9F, 0.8F).clientTrackingRange(10));
    public static final EntityType<KiwiEntity> KIWI = register(
            "kiwi", EntityType.Builder.of(KiwiEntity::new, MobCategory.CREATURE).sized(0.54F, 0.64F).clientTrackingRange(10));
    public static final EntityType<BlackBearEntity> BLACK_BEAR = register(
            "black_bear", EntityType.Builder.of(BlackBearEntity::new, MobCategory.CREATURE).sized(1.2F, 1.0F).clientTrackingRange(10));
    public static final EntityType<BuffaloEntity> BUFFALO = register(
            "buffalo", EntityType.Builder.of(BuffaloEntity::new, MobCategory.CREATURE).sized(1.4F, 1.7F).clientTrackingRange(10));
    public static final EntityType<BisonEntity> BISON = register(
            "bison", EntityType.Builder.of(BisonEntity::new, MobCategory.CREATURE).sized(1.8F, 1.7F).clientTrackingRange(10));
    public static final EntityType<VultureEntity> VULTURE = register(
            "vulture", EntityType.Builder.of(VultureEntity::new, MobCategory.CREATURE).sized(0.85F, 1.0F).clientTrackingRange(10));
    public static final EntityType<BlackPantherEntity> BLACK_PANTHER = register(
            "black_panther", EntityType.Builder.of(BlackPantherEntity::new, MobCategory.CREATURE).sized(1.55F, 1.5F).clientTrackingRange(10));
    public static final EntityType<HyenaEntity> HYENA = register(
            "hyena", EntityType.Builder.of(HyenaEntity::new, MobCategory.CREATURE).sized(0.9F, 1.2F).clientTrackingRange(10));
    public static final EntityType<GazelleEntity> GAZELLE = register(
            "gazelle", EntityType.Builder.of(GazelleEntity::new, MobCategory.CREATURE).sized(0.7F, 1.45F).clientTrackingRange(10).eyeHeight(1.4f));
    public static final EntityType<RaccoonEntity> RACCOON = register(
            "raccoon", EntityType.Builder.of(RaccoonEntity::new, MobCategory.CREATURE).sized(0.75F, 0.7F).clientTrackingRange(10));
    public static final EntityType<SnowLeopardEntity> SNOW_LEOPARD = register(
            "snow_leopard", EntityType.Builder.of(SnowLeopardEntity::new, MobCategory.CREATURE).sized(1.25F, 1.2F).clientTrackingRange(10));
    public static final EntityType<QuetzalEntity> QUETZAL = register(
            "quetzal", EntityType.Builder.of(QuetzalEntity::new, MobCategory.CREATURE).sized(0.4F, 0.9F).clientTrackingRange(8));
    public static final EntityType<BluewingEntity> BLUEWING = register(
            "bluewing", EntityType.Builder.of(BluewingEntity::new, MobCategory.CREATURE).sized(0.5F, 0.5F).clientTrackingRange(8));

    private static <T extends Entity> EntityType<T> register(String id, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, UntamedMain.identifierOf(id));
        EntityType<T> entityType = Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
        ResourceKey<Item> eggKey = ResourceKey.create(Registries.ITEM, UntamedMain.identifierOf(id + "_spawn_egg"));
        Item item = Registry.register(BuiltInRegistries.ITEM, eggKey, new SpawnEggItem(new Item.Properties().spawnEgg(entityType).setId(eggKey)));
        CreativeModeTabEvents.modifyOutputEvent(ItemInit.UNTAMED_ITEM_GROUP).register(entries -> entries.prepend(item));
        return entityType;
    }

    public static void init() {
        // Attributes
        FabricDefaultAttributeRegistry.register(LION, LionEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(LIONESS, LionessEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(RHINO, RhinoEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(CAPYBARA, CapybaraEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(OCTOPUS, OctopusEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(KIWI, KiwiEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(BLACK_BEAR, BlackBearEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(BUFFALO, BuffaloEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(BISON, BisonEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(VULTURE, VultureEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(BLACK_PANTHER, BlackPantherEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(HYENA, HyenaEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(GAZELLE, GazelleEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(RACCOON, RaccoonEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(SNOW_LEOPARD, SnowLeopardEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(QUETZAL, QuetzalEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(BLUEWING, BluewingEntity.createAttributes());
    }
}

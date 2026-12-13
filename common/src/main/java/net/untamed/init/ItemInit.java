package net.untamed.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.untamed.UntamedMain;
import net.untamed.item.ClawArrowItem;

import com.google.common.collect.Lists;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class ItemInit {

    public static final ResourceKey<CreativeModeTab> UNTAMED_ITEM_GROUP = ResourceKey.create(Registries.CREATIVE_MODE_TAB, UntamedMain.identifierOf("item_group"));

    private static final List<Item> TAB_ORDER = new ArrayList<>();

    public static Item RAW_LION;
    public static Item COOKED_LION;
    public static Item RAW_RHINO;
    public static Item COOKED_RHINO;
    public static Item RAW_CAPYBARA;
    public static Item COOKED_CAPYBARA;
    public static Item RAW_OCTOPUS;
    public static Item COOKED_OCTOPUS;
    public static Item RAW_KIWI;
    public static Item COOKED_KIWI;
    public static Item RAW_BEAR;
    public static Item COOKED_BEAR;
    public static Item RAW_BUFFALO;
    public static Item COOKED_BUFFALO;
    public static Item RAW_BISON;
    public static Item COOKED_BISON;
    public static Item RAW_VULTURE;
    public static Item COOKED_VULTURE;
    public static Item RAW_PANTHER;
    public static Item COOKED_PANTHER;
    public static Item RAW_HYENA;
    public static Item COOKED_HYENA;
    public static Item RAW_GAZELLE;
    public static Item COOKED_GAZELLE;
    public static Item RAW_RACCOON;
    public static Item COOKED_RACCOON;
    public static Item RAW_LEOPARD;
    public static Item COOKED_LEOPARD;
    public static Item RAW_BIRD;
    public static Item COOKED_BIRD;
    public static Item BISON_FUR;
    public static Item BISON_HORN;
    public static Item BLACK_BEAR_PELT;
    public static Item CAPYBARA_HIDE;
    public static Item HEAVY_BONE;
    public static Item LION_CLAW;
    public static Item LION_PELT;
    public static Item PANTHER_CLAW;
    public static Item RACCOON_FUR;
    public static Item SNOW_LEOPARD_FUR;
    public static Item CLAW_ARROW;
    public static Item SPOTTED_PELT;

    public static void register(BiConsumer<Identifier, Item> registrar) {
        RAW_LION = create(registrar, "raw_lion", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3F).build(), Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F)).build()));
        COOKED_LION = create(registrar, "cooked_lion", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.6F).build(), Consumables.defaultFood().build()));
        RAW_RHINO = create(registrar, "raw_rhino", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).build(), Consumables.defaultFood().build()));
        COOKED_RHINO = create(registrar, "cooked_rhino", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(9).saturationModifier(0.8F).build(), Consumables.defaultFood().build()));
        RAW_CAPYBARA = create(registrar, "raw_capybara", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).build(), Consumables.defaultFood().build()));
        COOKED_CAPYBARA = create(registrar, "cooked_capybara", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(7).saturationModifier(0.7F).build(), Consumables.defaultFood().build()));
        RAW_OCTOPUS = create(registrar, "raw_octopus", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3F).build(), Consumables.defaultFood().build()));
        COOKED_OCTOPUS = create(registrar, "cooked_octopus", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.8F).build(), Consumables.defaultFood().build()));
        RAW_KIWI = create(registrar, "raw_kiwi", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3F).build(), Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F)).build()));
        COOKED_KIWI = create(registrar, "cooked_kiwi", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.6F).build(), Consumables.defaultFood().build()));
        RAW_BEAR = create(registrar, "raw_bear", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).build(), Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F)).build()));
        COOKED_BEAR = create(registrar, "cooked_bear", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(7).saturationModifier(0.8F).build(), Consumables.defaultFood().build()));
        RAW_BUFFALO = create(registrar, "raw_buffalo", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).build(), Consumables.defaultFood().build()));
        COOKED_BUFFALO = create(registrar, "cooked_buffalo", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(0.8F).build(), Consumables.defaultFood().build()));
        RAW_BISON = create(registrar, "raw_bison", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).build(), Consumables.defaultFood().build()));
        COOKED_BISON = create(registrar, "cooked_bison", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(0.8F).build(), Consumables.defaultFood().build()));
        RAW_VULTURE = create(registrar, "raw_vulture", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).build(), Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.8F)).build()));
        COOKED_VULTURE = create(registrar, "cooked_vulture", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.4F).build(), Consumables.defaultFood().build()));
        RAW_PANTHER = create(registrar, "raw_panther", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3F).build(), Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F)).build()));
        COOKED_PANTHER = create(registrar, "cooked_panther", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.6F).build(), Consumables.defaultFood().build()));
        RAW_HYENA = create(registrar, "raw_hyena", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).build(), Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.5F)).build()));
        COOKED_HYENA = create(registrar, "cooked_hyena", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationModifier(0.5F).build(), Consumables.defaultFood().build()));
        RAW_GAZELLE = create(registrar, "raw_gazelle", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).build(), Consumables.defaultFood().build()));
        COOKED_GAZELLE = create(registrar, "cooked_gazelle", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.8F).build(), Consumables.defaultFood().build()));
        RAW_RACCOON = create(registrar, "raw_raccoon", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3F).build(), Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F)).build()));
        COOKED_RACCOON = create(registrar, "cooked_raccoon", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationModifier(0.6F).build(), Consumables.defaultFood().build()));
        RAW_LEOPARD = create(registrar, "raw_leopard", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3F).build(), Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F)).build()));
        COOKED_LEOPARD = create(registrar, "cooked_leopard", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.6F).build(), Consumables.defaultFood().build()));
        RAW_BIRD = create(registrar, "raw_bird", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(1).saturationModifier(0.3F).build(), Consumables.defaultFood().consumeSeconds(0.8F).onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F)).build()));
        COOKED_BIRD = create(registrar, "cooked_bird", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.6F).build(), Consumables.defaultFood().consumeSeconds(0.8F).build()));
        BISON_FUR = create(registrar, "bison_fur", Item::new, new Item.Properties());
        BISON_HORN = create(registrar, "bison_horn", Item::new, new Item.Properties());
        BLACK_BEAR_PELT = create(registrar, "black_bear_pelt", Item::new, new Item.Properties());
        CAPYBARA_HIDE = create(registrar, "capybara_hide", Item::new, new Item.Properties());
        HEAVY_BONE = create(registrar, "heavy_bone", Item::new, new Item.Properties());
        LION_CLAW = create(registrar, "lion_claw", Item::new, new Item.Properties());
        LION_PELT = create(registrar, "lion_pelt", Item::new, new Item.Properties());
        PANTHER_CLAW = create(registrar, "panther_claw", Item::new, new Item.Properties());
        RACCOON_FUR = create(registrar, "raccoon_fur", Item::new, new Item.Properties());
        SNOW_LEOPARD_FUR = create(registrar, "snow_leopard_fur", Item::new, new Item.Properties());
        CLAW_ARROW = create(registrar, "claw_arrow", ClawArrowItem::new, new Item.Properties());
        SPOTTED_PELT = create(registrar, "spotted_pelt", Item::new, new Item.Properties());
        for (Map.Entry<String, EntityType<?>> entry : EntityInit.spawnEggEntities()) {
            create(registrar, entry.getKey() + "_spawn_egg", SpawnEggItem::new, new Item.Properties().spawnEgg(entry.getValue()));
        }
    }

    public static CreativeModeTab createItemGroup(CreativeModeTab.Builder builder) {
        return builder.icon(() -> new ItemStack(RAW_OCTOPUS)).title(Component.translatable("item.untamed.item_group")).build();
    }

    public static List<Item> itemGroupContents() {
        return Lists.reverse(TAB_ORDER);
    }

    private static Item create(BiConsumer<Identifier, Item> registrar, String id, Function<Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, UntamedMain.identifierOf(id));
        Item item = factory.apply(properties.setId(key));
        registrar.accept(key.identifier(), item);
        TAB_ORDER.add(item);
        return item;
    }
}

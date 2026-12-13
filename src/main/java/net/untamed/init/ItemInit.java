package net.untamed.init;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.untamed.UntamedMain;
import net.untamed.item.ClawArrowItem;

import java.util.function.Function;

public class ItemInit {

    // ALSO MAYBE CHANGE SOUND VOLUMES AGAIN

    // Item Group
    public static final ResourceKey<CreativeModeTab> UNTAMED_ITEM_GROUP = ResourceKey.create(Registries.CREATIVE_MODE_TAB, UntamedMain.identifierOf("item_group"));

    public static final Item RAW_LION = register("raw_lion", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3F).build(), Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F)).build()));
    public static final Item COOKED_LION = register("cooked_lion", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.6F).build(), Consumables.defaultFood().build()));

    public static final Item RAW_RHINO = register("raw_rhino", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).build(), Consumables.defaultFood().build()));
    public static final Item COOKED_RHINO = register("cooked_rhino", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(9).saturationModifier(0.8F).build(), Consumables.defaultFood().build()));

    public static final Item RAW_CAPYBARA = register("raw_capybara", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).build(), Consumables.defaultFood().build()));
    public static final Item COOKED_CAPYBARA = register("cooked_capybara", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(7).saturationModifier(0.7F).build(), Consumables.defaultFood().build()));

    public static final Item RAW_OCTOPUS = register("raw_octopus", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3F).build(), Consumables.defaultFood().build()));
    public static final Item COOKED_OCTOPUS = register("cooked_octopus", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.8F).build(), Consumables.defaultFood().build()));

    public static final Item RAW_KIWI = register("raw_kiwi", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3F).build(), Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F)).build()));
    public static final Item COOKED_KIWI = register("cooked_kiwi", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.6F).build(), Consumables.defaultFood().build()));

    public static final Item RAW_BEAR = register("raw_bear", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).build(), Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F)).build()));
    public static final Item COOKED_BEAR = register("cooked_bear", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(7).saturationModifier(0.8F).build(), Consumables.defaultFood().build()));

    public static final Item RAW_BUFFALO = register("raw_buffalo", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).build(), Consumables.defaultFood().build()));
    public static final Item COOKED_BUFFALO = register("cooked_buffalo", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(0.8F).build(), Consumables.defaultFood().build()));

    public static final Item RAW_BISON = register("raw_bison", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).build(), Consumables.defaultFood().build()));
    public static final Item COOKED_BISON = register("cooked_bison", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(0.8F).build(), Consumables.defaultFood().build()));

    public static final Item RAW_VULTURE = register("raw_vulture", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).build(), Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.8F)).build()));
    public static final Item COOKED_VULTURE = register("cooked_vulture", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.4F).build(), Consumables.defaultFood().build()));

    public static final Item RAW_PANTHER = register("raw_panther", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3F).build(), Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F)).build()));
    public static final Item COOKED_PANTHER = register("cooked_panther", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.6F).build(), Consumables.defaultFood().build()));

    public static final Item RAW_HYENA = register("raw_hyena", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).build(), Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.5F)).build()));
    public static final Item COOKED_HYENA = register("cooked_hyena", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationModifier(0.5F).build(), Consumables.defaultFood().build()));

    public static final Item RAW_GAZELLE = register("raw_gazelle", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).build(), Consumables.defaultFood().build()));
    public static final Item COOKED_GAZELLE = register("cooked_gazelle", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.8F).build(), Consumables.defaultFood().build()));

    public static final Item RAW_RACCOON = register("raw_raccoon", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3F).build(), Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F)).build()));
    public static final Item COOKED_RACCOON = register("cooked_raccoon", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationModifier(0.6F).build(), Consumables.defaultFood().build()));

    public static final Item RAW_LEOPARD = register("raw_leopard", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3F).build(), Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F)).build()));
    public static final Item COOKED_LEOPARD = register("cooked_leopard", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.6F).build(), Consumables.defaultFood().build()));

    public static final Item RAW_BIRD = register("raw_bird", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(1).saturationModifier(0.3F).build(), Consumables.defaultFood().consumeSeconds(0.8F).onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F)).build()));
    public static final Item COOKED_BIRD = register("cooked_bird", Item::new, new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.6F).build(), Consumables.defaultFood().consumeSeconds(0.8F).build()));

    public static final Item BISON_FUR = register("bison_fur", Item::new, new Item.Properties());
    public static final Item BISON_HORN = register("bison_horn", Item::new, new Item.Properties());
    public static final Item BLACK_BEAR_PELT = register("black_bear_pelt", Item::new, new Item.Properties());
    public static final Item CAPYBARA_HIDE = register("capybara_hide", Item::new, new Item.Properties());
    public static final Item HEAVY_BONE = register("heavy_bone", Item::new, new Item.Properties());
    public static final Item LION_CLAW = register("lion_claw", Item::new, new Item.Properties());
    public static final Item LION_PELT = register("lion_pelt", Item::new, new Item.Properties());
    public static final Item PANTHER_CLAW = register("panther_claw", Item::new, new Item.Properties());
    public static final Item RACCOON_FUR = register("raccoon_fur", Item::new, new Item.Properties());
    public static final Item SNOW_LEOPARD_FUR = register("snow_leopard_fur", Item::new, new Item.Properties());
    public static final Item CLAW_ARROW = register("claw_arrow", ClawArrowItem::new, new Item.Properties());
    public static final Item SPOTTED_PELT = register("spotted_pelt", Item::new, new Item.Properties());

    private static Item register(String id, Function<Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, UntamedMain.identifierOf(id));
        Item item = Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties.setId(key)));
        CreativeModeTabEvents.modifyOutputEvent(UNTAMED_ITEM_GROUP).register(entries -> entries.prepend(item));
        return item;
    }

    public static void init() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, UNTAMED_ITEM_GROUP,
                FabricCreativeModeTab.builder().icon(() -> new ItemStack(RAW_OCTOPUS)).title(Component.translatable("item.untamed.item_group")).build());
    }
}

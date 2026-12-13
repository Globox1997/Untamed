package net.untamed.neoforge;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.untamed.UntamedMain;
import net.untamed.entity.ai.CarcassTracker;
import net.untamed.init.BrainInit;
import net.untamed.init.CompatInit;
import net.untamed.init.EntityInit;
import net.untamed.init.ItemInit;
import net.untamed.init.SoundInit;
import net.untamed.init.SpawnInit;
import net.untamed.neoforge.world.UntamedSpawnsBiomeModifier;

@Mod(UntamedMain.MOD_ID)
public class UntamedNeoForge {

    public UntamedNeoForge(IEventBus modBus) {
        UntamedMain.init();

        modBus.addListener(RegisterEvent.class, UntamedNeoForge::register);
        modBus.addListener(EntityAttributeCreationEvent.class, event -> EntityInit.registerAttributes(event::put));
        modBus.addListener(RegisterSpawnPlacementsEvent.class, UntamedNeoForge::registerSpawnPlacements);
        modBus.addListener(BuildCreativeModeTabContentsEvent.class, UntamedNeoForge::buildItemGroup);
        modBus.addListener(AddPackFindersEvent.class, UntamedNeoForge::addPackFinders);
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, LivingDeathEvent.class, event -> {
            if (!event.getEntity().level().isClientSide()) {
                CarcassTracker.onDeath(event.getEntity());
            }
        });
    }

    private static void register(RegisterEvent event) {
        event.register(Registries.MEMORY_MODULE_TYPE, helper -> BrainInit.registerMemories(helper::register));
        event.register(Registries.SENSOR_TYPE, helper -> BrainInit.registerSensors(helper::register));
        event.register(Registries.ACTIVITY, helper -> BrainInit.registerActivities(helper::register));
        event.register(Registries.SOUND_EVENT, helper -> SoundInit.register(helper::register));
        event.register(Registries.ENTITY_TYPE, helper -> EntityInit.register(helper::register));
        event.register(Registries.ITEM, helper -> ItemInit.register(helper::register));
        event.register(Registries.CREATIVE_MODE_TAB, helper -> helper.register(ItemInit.UNTAMED_ITEM_GROUP, ItemInit.createItemGroup(CreativeModeTab.builder())));
        event.register(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, helper -> helper.register(UntamedMain.identifierOf("spawns"), UntamedSpawnsBiomeModifier.CODEC));
    }

    private static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        SpawnInit.registerSpawnPlacements(new SpawnInit.PlacementRegistrar() {
            @Override
            public <T extends Mob> void register(EntityType<T> type, SpawnPlacementType placementType, Heightmap.Types heightmap, SpawnPlacements.SpawnPredicate<T> predicate) {
                event.register(type, placementType, heightmap, predicate, RegisterSpawnPlacementsEvent.Operation.REPLACE);
            }
        });
    }

    private static void buildItemGroup(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == ItemInit.UNTAMED_ITEM_GROUP) {
            for (Item item : ItemInit.itemGroupContents()) {
                event.accept(item);
            }
        }
    }

    private static void addPackFinders(AddPackFindersEvent event) {
        if (CompatInit.isEnvironmentzLoaded()) {
            event.addPackFinders(Identifier.fromNamespaceAndPath(UntamedMain.MOD_ID, CompatInit.ENVIRONMENTZ_PACK_PATH), PackType.SERVER_DATA,
                    CompatInit.environmentzPackTitle(), PackSource.BUILT_IN, true, Pack.Position.TOP);
        }
    }
}

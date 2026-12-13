package net.untamed.fabric;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;
import net.untamed.UntamedMain;
import net.untamed.entity.ai.CarcassTracker;
import net.untamed.init.BrainInit;
import net.untamed.init.CompatInit;
import net.untamed.init.EntityInit;
import net.untamed.init.ItemInit;
import net.untamed.init.SoundInit;
import net.untamed.init.SpawnInit;

public class UntamedFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        UntamedMain.init();

        BrainInit.registerMemories((id, memory) -> Registry.register(BuiltInRegistries.MEMORY_MODULE_TYPE, id, memory));
        BrainInit.registerSensors((id, sensor) -> Registry.register(BuiltInRegistries.SENSOR_TYPE, id, sensor));
        BrainInit.registerActivities((id, activity) -> Registry.register(BuiltInRegistries.ACTIVITY, id, activity));
        SoundInit.register((id, sound) -> Registry.register(BuiltInRegistries.SOUND_EVENT, id, sound));
        EntityInit.register((id, entityType) -> Registry.register(BuiltInRegistries.ENTITY_TYPE, id, entityType));
        ItemInit.register((id, item) -> Registry.register(BuiltInRegistries.ITEM, id, item));
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, ItemInit.UNTAMED_ITEM_GROUP, ItemInit.createItemGroup(FabricCreativeModeTab.builder()));
        CreativeModeTabEvents.modifyOutputEvent(ItemInit.UNTAMED_ITEM_GROUP).register(output -> ItemInit.itemGroupContents().forEach(output::accept));

        EntityInit.registerAttributes(FabricDefaultAttributeRegistry::register);
        SpawnInit.registerSpawnPlacements(new SpawnInit.PlacementRegistrar() {
            @Override
            public <T extends Mob> void register(EntityType<T> type, SpawnPlacementType placementType, Heightmap.Types heightmap, SpawnPlacements.SpawnPredicate<T> predicate) {
                SpawnPlacements.register(type, placementType, heightmap, predicate);
            }
        });
        for (SpawnInit.SpawnEntry entry : SpawnInit.spawnEntries()) {
            BiomeModifications.addSpawn(context -> entry.biomes().stream().anyMatch(context::hasTag), entry.category(), entry.type().get(),
                    entry.weight().getAsInt(), entry.minCount(), entry.maxCount());
        }

        ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> CarcassTracker.onDeath(entity));

        if (CompatInit.isEnvironmentzLoaded()) {
            FabricLoader.getInstance().getModContainer(UntamedMain.MOD_ID).ifPresent(container -> ResourceManagerHelper.registerBuiltinResourcePack(
                    CompatInit.ENVIRONMENTZ_PACK, container, CompatInit.environmentzPackTitle(), ResourcePackActivationType.ALWAYS_ENABLED));
        }
    }
}

package net.untamed.init;

import net.minecraft.core.Holder;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.Heightmap;
import net.untamed.entity.*;

import java.util.List;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

public class SpawnInit {

    public record SpawnEntry(List<TagKey<Biome>> biomes, MobCategory category, Supplier<EntityType<?>> type, IntSupplier weight, int minCount, int maxCount) {

        public boolean matches(Holder<Biome> biome) {
            for (TagKey<Biome> tag : this.biomes) {
                if (biome.is(tag)) {
                    return true;
                }
            }
            return false;
        }
    }

    public interface PlacementRegistrar {
        <T extends Mob> void register(EntityType<T> type, SpawnPlacementType placementType, Heightmap.Types heightmap, SpawnPlacements.SpawnPredicate<T> predicate);
    }

    public static List<SpawnEntry> spawnEntries() {
        return List.of(
                new SpawnEntry(List.of(BiomeTags.IS_SAVANNA), MobCategory.CREATURE, () -> EntityInit.LION, () -> ConfigInit.CONFIG.lionSpawnweight, 1, 2),
                new SpawnEntry(List.of(BiomeTags.IS_SAVANNA), MobCategory.CREATURE, () -> EntityInit.LIONESS, () -> ConfigInit.CONFIG.lionessSpawnWeight, 2, 4),
                new SpawnEntry(List.of(BiomeTags.IS_SAVANNA), MobCategory.CREATURE, () -> EntityInit.RHINO, () -> ConfigInit.CONFIG.rhinoSpawnWeight, 2, 4),
                new SpawnEntry(List.of(BiomeTags.IS_RIVER, TagInit.IS_SWAMP), MobCategory.CREATURE, () -> EntityInit.CAPYBARA, () -> ConfigInit.CONFIG.capybaraSpawnWeight, 3, 6),
                new SpawnEntry(List.of(BiomeTags.IS_OCEAN), MobCategory.WATER_CREATURE, () -> EntityInit.OCTOPUS, () -> ConfigInit.CONFIG.octopusSpawnWeight, 1, 1),
                new SpawnEntry(List.of(BiomeTags.IS_TAIGA), MobCategory.CREATURE, () -> EntityInit.KIWI, () -> ConfigInit.CONFIG.kiwiSpawnWeight, 2, 2),
                new SpawnEntry(List.of(BiomeTags.IS_FOREST), MobCategory.CREATURE, () -> EntityInit.BLACK_BEAR, () -> ConfigInit.CONFIG.blackBearSpawnWeight, 1, 2),
                new SpawnEntry(List.of(BiomeTags.IS_SAVANNA), MobCategory.CREATURE, () -> EntityInit.BUFFALO, () -> ConfigInit.CONFIG.buffaloSpawnWeight, 2, 4),
                new SpawnEntry(List.of(TagInit.IS_PLAINS), MobCategory.CREATURE, () -> EntityInit.BISON, () -> ConfigInit.CONFIG.bisonSpawnWeight, 2, 4),
                new SpawnEntry(List.of(BiomeTags.IS_SAVANNA, BiomeTags.IS_BADLANDS), MobCategory.CREATURE, () -> EntityInit.VULTURE, () -> ConfigInit.CONFIG.vultureSpawnWeight, 2, 4),
                new SpawnEntry(List.of(BiomeTags.IS_JUNGLE), MobCategory.CREATURE, () -> EntityInit.BLACK_PANTHER, () -> ConfigInit.CONFIG.blackPantherSpawnWeight, 1, 2),
                new SpawnEntry(List.of(BiomeTags.IS_SAVANNA), MobCategory.CREATURE, () -> EntityInit.HYENA, () -> ConfigInit.CONFIG.hyenaSpawnWeight, 1, 1),
                new SpawnEntry(List.of(BiomeTags.IS_SAVANNA), MobCategory.CREATURE, () -> EntityInit.GAZELLE, () -> ConfigInit.CONFIG.gazelleSpawnWeight, 2, 4),
                new SpawnEntry(List.of(BiomeTags.IS_FOREST), MobCategory.CREATURE, () -> EntityInit.RACCOON, () -> ConfigInit.CONFIG.raccoonSpawnWeight, 1, 4),
                new SpawnEntry(List.of(TagInit.SNOW_LEOPARD_HABITAT), MobCategory.CREATURE, () -> EntityInit.SNOW_LEOPARD, () -> ConfigInit.CONFIG.snowLeopardSpawnWeight, 1, 2),
                new SpawnEntry(List.of(BiomeTags.IS_JUNGLE), MobCategory.CREATURE, () -> EntityInit.QUETZAL, () -> ConfigInit.CONFIG.quetzalSpawnWeight, 1, 2),
                new SpawnEntry(List.of(BiomeTags.IS_FOREST), MobCategory.CREATURE, () -> EntityInit.BLUEWING, () -> ConfigInit.CONFIG.bluewingSpawnWeight, 2, 4));

//        ConventionalBiomeTags.IS_ICY Penguin
//        BiomeTags.IS_FOREST Raccoon
//        BiomeTags.IS_SAVANNA Elephant
//        IS_MOUNTAIN Snow Leopard
        // Swamp and river alligator
//        ConventionalBiomeTags.IS_AQUATIC_ICY seal
        // IS_RIVER hippo
        // IS_SAVANNA Giraffe

//        Raccoon        minecraft:sweet_berries, minecraft:apple, minecraft:melon_slice, minecraft:cod
//        Elephant        minecraft:wheat, minecraft:hay_block, minecraft:apple
//        snow leopard    all meat
//        Penguin        minecraft:cod, minecraft:salmon, minecraft:tropical_fish
//        Alligator        minecraft:cod, minecraft:salmon, minecraft:chicken, minecraft:rabbit
//        Seal        minecraft:cod, minecraft:salmon
//        Hippo        minecraft:wheat, minecraft:hay_block, minecraft:melon_slice
//        Giraffe        minecraft:wheat, minecraft:hay_block, minecraft:apple
    }

    public static void registerSpawnPlacements(PlacementRegistrar registrar) {
        registrar.register(EntityInit.LION, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, LionEntity::checkLionEntitySpawnRules);
        registrar.register(EntityInit.LIONESS, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, LionessEntity::checkLionessEntitySpawnRules);
        registrar.register(EntityInit.RHINO, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, RhinoEntity::checkRhinoEntitySpawnRules);
        registrar.register(EntityInit.CAPYBARA, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, CapybaraEntity::checkCapybaraEntitySpawnRules);
        registrar.register(EntityInit.OCTOPUS, SpawnPlacementTypes.IN_WATER, Heightmap.Types.OCEAN_FLOOR, OctopusEntity::checkOctopusEntitySpawnRules);
        registrar.register(EntityInit.KIWI, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, KiwiEntity::checkKiwiEntitySpawnRules);
        registrar.register(EntityInit.BLACK_BEAR, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, BlackBearEntity::checkBlackBearEntitySpawnRules);
        registrar.register(EntityInit.BUFFALO, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, BuffaloEntity::checkBuffaloEntitySpawnRules);
        registrar.register(EntityInit.BISON, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, BisonEntity::checkBisonEntitySpawnRules);
        registrar.register(EntityInit.VULTURE, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, VultureEntity::checkVultureEntitySpawnRules);
        registrar.register(EntityInit.BLACK_PANTHER, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, BlackPantherEntity::checkBlackPantherEntitySpawnRules);
        registrar.register(EntityInit.HYENA, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, HyenaEntity::checkHyenaEntitySpawnRules);
        registrar.register(EntityInit.GAZELLE, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, GazelleEntity::checkGazelleEntitySpawnRules);
        registrar.register(EntityInit.RACCOON, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, RaccoonEntity::checkRaccoonEntitySpawnRules);
        registrar.register(EntityInit.SNOW_LEOPARD, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, SnowLeopardEntity::checkSnowLeopardEntitySpawnRules);
        registrar.register(EntityInit.QUETZAL, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING, QuetzalEntity::checkQuetzalEntitySpawnRules);
        registrar.register(EntityInit.BLUEWING, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING, BluewingEntity::checkBluewingEntitySpawnRules);
    }
}

package net.untamed.neoforge.world;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.level.biome.Biome;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.ModifiableBiomeInfo;
import net.untamed.init.SpawnInit;

public final class UntamedSpawnsBiomeModifier implements BiomeModifier {

    public static final UntamedSpawnsBiomeModifier INSTANCE = new UntamedSpawnsBiomeModifier();
    public static final MapCodec<UntamedSpawnsBiomeModifier> CODEC = MapCodec.unit(INSTANCE);

    private UntamedSpawnsBiomeModifier() {
    }

    @Override
    public void modify(RegistryAccess registries, Holder<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
        if (phase != Phase.ADD) {
            return;
        }
        for (SpawnInit.SpawnEntry entry : SpawnInit.spawnEntries()) {
            if (entry.matches(biome)) {
                builder.getMobSpawnSettings().addSpawn(entry.type().get(), entry.weight().getAsInt(), entry.minCount(), entry.maxCount());
            }
        }
    }

    @Override
    public MapCodec<? extends BiomeModifier> codec() {
        return CODEC;
    }
}

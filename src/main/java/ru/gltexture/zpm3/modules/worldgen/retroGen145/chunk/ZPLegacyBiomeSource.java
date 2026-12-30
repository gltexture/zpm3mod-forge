package ru.gltexture.zpm3.modules.worldgen.retroGen145.chunk;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.*;
import net.minecraft.world.level.biome.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import ru.gltexture.zpm3.modules.worldgen.retroGen145.chunk.LegacyTerrain;
import java.util.*;
import java.util.stream.Stream;

public final class ZPLegacyBiomeSource extends BiomeSource {
    public static final Codec<ZPLegacyBiomeSource> CODEC = RecordCodecBuilder.create(i ->
            i.group(RegistryOps.<Biome,ZPLegacyBiomeSource>retrieveGetter(Registries.BIOME)).apply(i,ZPLegacyBiomeSource::new));

    public static void register(IEventBus modBus) {
        DeferredRegister<Codec<? extends BiomeSource>> r = DeferredRegister.create(Registries.BIOME_SOURCE,"zpm3");
        r.register("legacy145", () -> CODEC);
        r.register(modBus);
    }

    private final Map<Integer,Holder<Biome>> palette = new HashMap<>();
    private final Map<Long,byte[]> cache = new LinkedHashMap<>(128,.75f,true);
    private LegacyTerrain terrain;
    private long seed;

    private ZPLegacyBiomeSource(HolderGetter<Biome> registry) {
        List<ResourceKey<Biome>> keys = List.of(
                Biomes.OCEAN,Biomes.PLAINS,Biomes.DESERT,Biomes.WINDSWEPT_HILLS,
                Biomes.FOREST,Biomes.SNOWY_TAIGA,Biomes.SWAMP,Biomes.RIVER,
                Biomes.NETHER_WASTES,Biomes.THE_END,Biomes.FROZEN_OCEAN,Biomes.FROZEN_RIVER,
                Biomes.SNOWY_PLAINS,Biomes.SNOWY_SLOPES,Biomes.MUSHROOM_FIELDS,
                Biomes.MUSHROOM_FIELDS,Biomes.BEACH,Biomes.DESERT,Biomes.FOREST,
                Biomes.SNOWY_TAIGA,Biomes.WINDSWEPT_HILLS,Biomes.JUNGLE,Biomes.JUNGLE);
        for(int i=0;i<keys.size();i++) if(i!=8 && i!=9)
            palette.put(i,registry.getOrThrow(keys.get(i)));
        for(int id:new int[]{23,50,51,52,53,54,55}) palette.put(id,palette.get(1));
    }

    public synchronized LegacyTerrain bind(long worldSeed) {
        if(terrain==null || seed!=worldSeed){
            seed=worldSeed;
            terrain=new LegacyTerrain(seed);
            cache.clear();
        }
        return terrain;
    }

    public synchronized int legacyId(int x,int z) {
        if(terrain==null) throw new IllegalStateException("Call bind(seed) in createState");
        int cx=x>>4, cz=z>>4;
        long key=((long)cx<<32) | (cz & 0xffffffffL);
        byte[] ids=cache.get(key);
        if(ids==null){
            ids=terrain.surfaceIds(cx,cz);
            if(cache.size()>=512) cache.remove(cache.keySet().iterator().next());
            cache.put(key,ids);
        }
        return ids[(z&15)*16+(x&15)]&255;
    }

    @Override public Holder<Biome> getNoiseBiome(int qx,int qy,int qz,Climate.Sampler sampler){
        return palette.getOrDefault(legacyId(QuartPos.toBlock(qx),QuartPos.toBlock(qz)),palette.get(1));
    }

    @Override protected Stream<Holder<Biome>> collectPossibleBiomes(){
        return palette.values().stream().distinct();
    }

    @Override public Codec<ZPLegacyBiomeSource> codec(){return CODEC;}
}

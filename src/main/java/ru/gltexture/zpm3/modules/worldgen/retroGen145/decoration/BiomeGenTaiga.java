package ru.gltexture.zpm3.modules.worldgen.retroGen145.decoration;

import java.util.Random;

public class BiomeGenTaiga extends BiomeGenBase
{
    public BiomeGenTaiga(int par1)
    {
        super(par1);
        this.theBiomeDecorator.treesPerChunk = 10;
        this.theBiomeDecorator.grassPerChunk = 1;
    }

    /**
     * Gets a WorldGen appropriate for this biome.
     */
    public WorldGenerator getRandomWorldGenForTrees(Random par1Random)
    {
        return (WorldGenerator)(par1Random.nextInt(3) == 0 ? new WorldGenTaiga1() : new WorldGenTaiga2(false));
    }
}


package ru.gltexture.zpm3.modules.worldgen.retroGen145.decoration;

public class BiomeGenMushroomIsland extends BiomeGenBase
{
    public BiomeGenMushroomIsland(int par1)
    {
        super(par1);
        this.theBiomeDecorator.treesPerChunk = -100;
        this.theBiomeDecorator.flowersPerChunk = -100;
        this.theBiomeDecorator.grassPerChunk = -100;
        this.theBiomeDecorator.mushroomsPerChunk = 1;
        this.theBiomeDecorator.bigMushroomsPerChunk = 1;
        this.topBlock = (byte)Block.mycelium.blockID;
    }
}


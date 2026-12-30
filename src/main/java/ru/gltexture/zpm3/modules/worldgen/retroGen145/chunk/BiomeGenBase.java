package ru.gltexture.zpm3.modules.worldgen.retroGen145.chunk;

// Only properties used before populate().
final class BiomeGenBase {
    static final BiomeGenBase[] list = new BiomeGenBase[256];
    final int biomeID;
    final float minHeight, maxHeight, temperature;
    final byte topBlock, fillerBlock;

    private BiomeGenBase(int id, float low, float high, float t) {
        biomeID = id;
        minHeight = low;
        maxHeight = high;
        temperature = t;
        boolean sandy = id == 2 || id == 16 || id == 17;
        topBlock = (byte)(sandy ? 12 : id == 14 || id == 15 ? 110 : id == 9 ? 3 : 2);
        fillerBlock = (byte)(sandy ? 12 : 3);
        list[id] = this;
    }

    float getFloatTemperature() { return temperature; }

    static final BiomeGenBase ocean = new BiomeGenBase(0, -1.0F, 0.4F, 0.5F);
    static final BiomeGenBase plains = new BiomeGenBase(1, 0.1F, 0.3F, 0.8F);
    static final BiomeGenBase desert = new BiomeGenBase(2, 0.1F, 0.2F, 2.0F);
    static final BiomeGenBase extremeHills = new BiomeGenBase(3, 0.3F, 1.5F, 0.2F);
    static final BiomeGenBase forest = new BiomeGenBase(4, 0.1F, 0.3F, 0.7F);
    static final BiomeGenBase taiga = new BiomeGenBase(5, 0.1F, 0.4F, 0.05F);
    static final BiomeGenBase swampland = new BiomeGenBase(6, -0.2F, 0.1F, 0.8F);
    static final BiomeGenBase river = new BiomeGenBase(7, -0.5F, 0.0F, 0.5F);
    static final BiomeGenBase hell = new BiomeGenBase(8, 0.1F, 0.3F, 2.0F);
    static final BiomeGenBase sky = new BiomeGenBase(9, 0.1F, 0.3F, 0.5F);
    static final BiomeGenBase frozenOcean = new BiomeGenBase(10, -1.0F, 0.5F, 0.0F);
    static final BiomeGenBase frozenRiver = new BiomeGenBase(11, -0.5F, 0.0F, 0.0F);
    static final BiomeGenBase icePlains = new BiomeGenBase(12, 0.1F, 0.3F, 0.0F);
    static final BiomeGenBase iceMountains = new BiomeGenBase(13, 0.3F, 1.3F, 0.0F);
    static final BiomeGenBase mushroomIsland = new BiomeGenBase(14, 0.2F, 1.0F, 0.9F);
    static final BiomeGenBase mushroomIslandShore = new BiomeGenBase(15, -1.0F, 0.1F, 0.9F);
    static final BiomeGenBase beach = new BiomeGenBase(16, 0.0F, 0.1F, 0.8F);
    static final BiomeGenBase desertHills = new BiomeGenBase(17, 0.3F, 0.8F, 2.0F);
    static final BiomeGenBase forestHills = new BiomeGenBase(18, 0.3F, 0.7F, 0.7F);
    static final BiomeGenBase taigaHills = new BiomeGenBase(19, 0.3F, 0.8F, 0.05F);
    static final BiomeGenBase extremeHillsEdge = new BiomeGenBase(20, 0.2F, 0.8F, 0.2F);
    static final BiomeGenBase jungle = new BiomeGenBase(21, 0.2F, 0.4F, 1.2F);
    static final BiomeGenBase jungleHills = new BiomeGenBase(22, 1.8F, 0.5F, 1.2F);
    static final BiomeGenBase zarazhennaya = new BiomeGenBase(23, 0.1F, 0.3F, 2.0F);
    static final BiomeGenBase z1 = new BiomeGenBase(50, 0.1F, 0.3F, 2.0F);
    static final BiomeGenBase z1s = new BiomeGenBase(51, 0.1F, 0.3F, 0.05F);
    static final BiomeGenBase z2 = new BiomeGenBase(52, 0.1F, 0.3F, 2.0F);
    static final BiomeGenBase z2s = new BiomeGenBase(53, 0.1F, 0.3F, 0.05F);
    static final BiomeGenBase z3 = new BiomeGenBase(54, 0.1F, 0.3F, 0.2F);
    static final BiomeGenBase z3s = new BiomeGenBase(55, 0.1F, 0.3F, 0.05F);
}
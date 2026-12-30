package ru.gltexture.zpm3.modules.worldgen.retroGen145.decoration;
import java.util.Random;

/** Implement for a writable generation region. All positions are absolute. */
public abstract class World {
    private final BiomeGenBase[] biomes = new BiomeGenBase[256];

    public abstract int biomeId(int x, int z);

    public abstract int getBlockId(int x, int y, int z);

    public abstract boolean setBlockAndMetadata(int x, int y, int z, int id, int data);

    public abstract int getHeightValue(int x, int z);

    public abstract int getTopSolidOrLiquidBlock(int x, int z);

    public abstract int getPrecipitationHeight(int x, int z);

    public abstract int skyLight(int x, int y, int z);

    public abstract boolean isBlockFreezable(int x, int y, int z);

    public abstract boolean canSnowAt(int x, int y, int z);

    /**
     * side is -1 except for vine attachment.
     */
    public abstract boolean canPlace(int id, int x, int y, int z, int side);

    public abstract void liquidTick(int id, int x, int y, int z, Random random);

    final BiomeGenBase getBiomeGenForCoords(int x, int z) {
        int id = biomeId(x, z);
        if (biomes[id] == null) biomes[id] = BiomeGenBase.create(id);
        return biomes[id];
    }

    final Material getBlockMaterial(int x, int y, int z) {
        return Block.blocksList[getBlockId(x, y, z)].blockMaterial;
    }

    final boolean isAirBlock(int x, int y, int z) {
        return getBlockId(x, y, z) == 0;
    }

    final boolean setBlock(int x, int y, int z, int id) {
        return setBlockAndMetadata(x, y, z, id, 0);
    }

    public boolean setBlockWithNotify(int x, int y, int z, int id) {
        return setBlock(x, y, z, id);
    }

    public boolean setBlockAndMetadataWithNotify(int x, int y, int z, int id, int data) {
        return setBlockAndMetadata(x, y, z, id, data);
    }

    public final synchronized void populate(long seed, int cx, int cz) {
        int x = cx * 16, z = cz * 16;
        BiomeGenBase biome = getBiomeGenForCoords(x + 16, z + 16);
        Random r = new Random(seed);
        long a = r.nextLong() / 2L * 2L + 1L, b = r.nextLong() / 2L * 2L + 1L;
        r.setSeed((cx * a + cz * b) ^ seed);
        if (r.nextInt(4) == 0)
            new WorldGenLakes(9).generate(this, r, x + r.nextInt(16) + 8, r.nextInt(128), z + r.nextInt(16) + 8);
        if (r.nextInt(8) == 0) {
            int lx = x + r.nextInt(16) + 8, ly = r.nextInt(r.nextInt(120) + 8), lz = z + r.nextInt(16) + 8;
            if (ly < 63 || r.nextInt(10) == 0) new WorldGenLakes(11).generate(this, r, lx, ly, lz);
        }
        // Preserve the five random draws per failed dungeon attempt without building anything.
        for (int i = 0; i < 8; i++) {
            r.nextInt(16);
            r.nextInt(128);
            r.nextInt(16);
            r.nextInt(2);
            r.nextInt(2);
        }
        biome.decorate(this, r, x, z);
        for (int xx = x; xx < x + 16; xx++)
            for (int zz = z; zz < z + 16; zz++) {
                int y = getPrecipitationHeight(xx, zz);
                if (isBlockFreezable(xx, y - 1, zz))
                    setBlockWithNotify(xx, y - 1, zz, 79);
                if (canSnowAt(xx, y, zz))
                    setBlockWithNotify(xx, y, zz, 78);
            }
    }
}

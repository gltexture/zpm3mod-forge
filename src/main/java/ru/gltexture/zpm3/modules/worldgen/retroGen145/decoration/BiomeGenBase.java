package ru.gltexture.zpm3.modules.worldgen.retroGen145.decoration;
import java.util.Random;

abstract class BiomeGenBase {
    byte topBlock = 2, fillerBlock = 3;
    final BiomeDecorator theBiomeDecorator = new BiomeDecorator(this);
    final WorldGenTrees worldGeneratorTrees = new WorldGenTrees(false);
    final WorldGenBigTree worldGeneratorBigTree = new WorldGenBigTree(false);
    final WorldGenForest worldGeneratorForest = new WorldGenForest(false);
    final WorldGenSwamp worldGeneratorSwamp = new WorldGenSwamp();

    BiomeGenBase(int id) {
    }

    static BiomeGenBase create(int id) {
        return switch (id) {
            case 0 -> new BiomeGenOcean(id);
            case 1 -> new BiomeGenPlains(id);
            case 2 -> new BiomeGenDesert(id);
            case 3 -> new BiomeGenHills(id);
            case 4 -> new BiomeGenForest(id);
            case 5 -> new BiomeGenTaiga(id);
            case 6 -> new BiomeGenSwamp(id);
            case 7 -> new BiomeGenRiver(id);
            case 10 -> new BiomeGenOcean(id);
            case 11 -> new BiomeGenRiver(id);
            case 12 -> new BiomeGenSnow(id);
            case 13 -> new BiomeGenSnow(id);
            case 14 -> new BiomeGenMushroomIsland(id);
            case 15 -> new BiomeGenMushroomIsland(id);
            case 16 -> new BiomeGenBeach(id);
            case 17 -> new BiomeGenDesert(id);
            case 18 -> new BiomeGenForest(id);
            case 19 -> new BiomeGenTaiga(id);
            case 20 -> new BiomeGenHills(id);
            case 21 -> new BiomeGenJungle(id);
            case 22 -> new BiomeGenJungle(id);
            case 23 -> new BiomeGenZarazhennaya(id);
            case 50 -> new BiomeGenZarazhennaya(id);
            case 51 -> new BiomeGenZarazhennaya(id);
            case 52 -> new BiomeGenZarazhennaya(id);
            case 53 -> new BiomeGenZarazhennaya(id);
            case 54 -> new BiomeGenZarazhennaya(id);
            case 55 -> new BiomeGenZarazhennaya(id);
            default -> throw new IllegalArgumentException("Unknown overworld biome " + id);
        };
    }

    public WorldGenerator getRandomWorldGenForTrees(Random r) {
        return r.nextInt(10) == 0 ? worldGeneratorBigTree : worldGeneratorTrees;
    }

    public WorldGenerator getRandomWorldGenForGrass(Random r) {
        return new WorldGenTallGrass(31, 1);
    }

    public void decorate(World w, Random r, int x, int z) {
        theBiomeDecorator.decorate(w, r, x, z);
    }
}

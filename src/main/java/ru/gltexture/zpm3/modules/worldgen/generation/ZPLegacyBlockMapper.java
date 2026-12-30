package ru.gltexture.zpm3.modules.worldgen.generation;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import java.util.*;

public final class ZPLegacyBlockMapper {
    private static final Block[] SIMPLE = new Block[256];
    private static final Block[] LOG = {Blocks.OAK_LOG, Blocks.SPRUCE_LOG, Blocks.BIRCH_LOG, Blocks.JUNGLE_LOG};
    private static final Block[] LEAF = {Blocks.OAK_LEAVES, Blocks.SPRUCE_LEAVES, Blocks.BIRCH_LEAVES, Blocks.JUNGLE_LEAVES};
    private static final Map<Block, Integer> IDS = new IdentityHashMap<>();

    static {
        SIMPLE[0] = Blocks.AIR;
        SIMPLE[1] = Blocks.STONE;
        SIMPLE[2] = Blocks.GRASS_BLOCK;
        SIMPLE[3] = Blocks.DIRT;
        SIMPLE[4] = Blocks.COBBLESTONE;
        SIMPLE[6] = Blocks.OAK_SAPLING;
        SIMPLE[7] = Blocks.BEDROCK;
        SIMPLE[8] = Blocks.WATER;
        SIMPLE[9] = Blocks.WATER;
        SIMPLE[10] = Blocks.LAVA;
        SIMPLE[11] = Blocks.LAVA;
        SIMPLE[12] = Blocks.SAND;
        SIMPLE[13] = Blocks.GRAVEL;
        SIMPLE[14] = Blocks.GOLD_ORE;
        SIMPLE[15] = Blocks.IRON_ORE;
        SIMPLE[16] = Blocks.COAL_ORE;
        SIMPLE[21] = Blocks.LAPIS_ORE;
        SIMPLE[24] = Blocks.SANDSTONE;
        SIMPLE[32] = Blocks.DEAD_BUSH;
        SIMPLE[37] = Blocks.DANDELION;
        SIMPLE[38] = Blocks.POPPY;
        SIMPLE[39] = Blocks.BROWN_MUSHROOM;
        SIMPLE[40] = Blocks.RED_MUSHROOM;
        SIMPLE[56] = Blocks.DIAMOND_ORE;
        SIMPLE[73] = Blocks.REDSTONE_ORE;
        SIMPLE[78] = Blocks.SNOW;
        SIMPLE[79] = Blocks.ICE;
        SIMPLE[81] = Blocks.CACTUS;
        SIMPLE[82] = Blocks.CLAY;
        SIMPLE[83] = Blocks.SUGAR_CANE;
        SIMPLE[86] = Blocks.PUMPKIN;
        SIMPLE[97] = Blocks.INFESTED_STONE;
        SIMPLE[99] = Blocks.BROWN_MUSHROOM_BLOCK;
        SIMPLE[100] = Blocks.RED_MUSHROOM_BLOCK;
        SIMPLE[106] = Blocks.VINE;
        SIMPLE[110] = Blocks.MYCELIUM;
        SIMPLE[111] = Blocks.LILY_PAD;
        SIMPLE[127] = Blocks.COCOA;
        SIMPLE[129] = Blocks.EMERALD_ORE;
        for (int i = 0; i < 256; i++) if (SIMPLE[i] != null) IDS.put(SIMPLE[i], i);
        for (Block b : LOG) IDS.put(b, 17);
        for (Block b : LEAF) IDS.put(b, 18);
        IDS.put(Blocks.GRASS, 31);
        IDS.put(Blocks.FERN, 31);
        IDS.put(Blocks.MUSHROOM_STEM, 99);
    }

    public static int toLegacyId(BlockState s) {
        return s.isAir() ? 0 : IDS.getOrDefault(s.getBlock(), 255);
    }

    public static BlockState fromLegacy(int id, int m, boolean includeOres) {
        return switch (id) {
            case 17 -> LOG[m & 3].defaultBlockState().setValue(RotatedPillarBlock.AXIS, (m & 12) == 4 ? Direction.Axis.X : (m & 12) == 8 ? Direction.Axis.Z : Direction.Axis.Y);
            case 18 -> LEAF[m & 3].defaultBlockState();
            case 31 -> (m == 2 ? Blocks.FERN : Blocks.GRASS).defaultBlockState();
            case 78 -> Blocks.SNOW.defaultBlockState().setValue(SnowLayerBlock.LAYERS, 1 + (m & 7));
            case 106 -> Blocks.VINE.defaultBlockState()
                    .setValue(VineBlock.SOUTH, (m & 1) != 0).setValue(VineBlock.WEST, (m & 2) != 0)
                    .setValue(VineBlock.NORTH, (m & 4) != 0).setValue(VineBlock.EAST, (m & 8) != 0);
            case 127 -> Blocks.COCOA.defaultBlockState()
                    .setValue(CocoaBlock.FACING, Direction.from2DDataValue(m & 3))
                    .setValue(CocoaBlock.AGE, Math.min(2, m >> 2));
            case 99, 100 -> (m == 10 || m == 15 ? Blocks.MUSHROOM_STEM : SIMPLE[id]).defaultBlockState()
                    .setValue(HugeMushroomBlock.UP, m != 0 && m != 10)
                    .setValue(HugeMushroomBlock.DOWN, m >= 14)
                    .setValue(HugeMushroomBlock.NORTH, m >= 10 || m >= 1 && m <= 3)
                    .setValue(HugeMushroomBlock.SOUTH, m >= 7)
                    .setValue(HugeMushroomBlock.WEST, m >= 10 || m == 1 || m == 4 || m == 7)
                    .setValue(HugeMushroomBlock.EAST, m >= 10 || m == 3 || m == 6 || m == 9);
            default -> Objects.requireNonNull(includeOres ? SIMPLE[id] : filter(SIMPLE[id]), "Unknown legacy ID " + id).defaultBlockState();
        };
    }

    private static Block filter(Block block) {
        if (ZPChunkGen.isOre(block.defaultBlockState())) {
            return Blocks.STONE;
        }
        return block;
    }
}
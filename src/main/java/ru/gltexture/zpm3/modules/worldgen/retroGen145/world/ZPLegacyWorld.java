package ru.gltexture.zpm3.modules.worldgen.retroGen145.world;
import net.minecraft.core.*;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.Fluids;
import ru.gltexture.zpm3.modules.worldgen.generation.ZPLegacyBlockMapper;
import ru.gltexture.zpm3.modules.worldgen.retroGen145.chunk.ZPLegacyBiomeSource;
import ru.gltexture.zpm3.modules.worldgen.retroGen145.decoration.World;
import java.util.Random;

public final class ZPLegacyWorld extends World {
    private final WorldGenLevel level;
    private final ZPLegacyBiomeSource source;
    private final boolean eraseOres;

    public ZPLegacyWorld(WorldGenLevel level, ZPLegacyBiomeSource source, boolean eraseOres) {
        this.level = level;
        this.source = source;
        this.eraseOres = eraseOres;
    }

    public int biomeId(int x, int z) {
        return source.legacyId(x, z);
    }

    public int getBlockId(int x, int y, int z) {
        if (y < 0 || y >= 256) return 0;
        return ZPLegacyBlockMapper.toLegacyId(level.getBlockState(new BlockPos(x, y, z)));
    }

    public boolean setBlockAndMetadata(int x, int y, int z, int id, int data) {
        if (y < 0 || y >= 256) {
            return false;
        }
        BlockPos p = new BlockPos(x, y, z);
        if (!level.ensureCanWrite(p)) return false;
        BlockState s = ZPLegacyBlockMapper.fromLegacy(id, data, this.eraseOres);
        boolean ok = level.setBlock(p, s, 2);
        if (ok && id == 18) {
            level.scheduleTick(p, s.getBlock(), 1);
        }
        return ok;
    }

    public int getHeightValue(int x, int z) {
        return Math.max(0, level.getHeight(Heightmap.Types.MOTION_BLOCKING, x, z));
    }

    public int getTopSolidOrLiquidBlock(int x, int z) {
        return Math.max(0, level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z));
    }

    public int getPrecipitationHeight(int x, int z) {
        return getHeightValue(x, z);
    }

    public int skyLight(int x, int y, int z) {
        return y >= getHeightValue(x, z) ? 15 : 0;
    }

    private boolean cold(int x, int z) {
        return switch (biomeId(x, z)) {
            case 5, 10, 11, 12, 13, 19 -> true;
            default -> false;
        };
    }

    public boolean isBlockFreezable(int x, int y, int z) {
        if (y < 0 || !cold(x, z)) {
            return false;
        }
        BlockPos p = new BlockPos(x, y, z);
        return level.getBlockState(p).is(Blocks.WATER) && level.getFluidState(p).isSource();
    }

    public boolean canSnowAt(int x, int y, int z) {
        BlockPos p = new BlockPos(x, y, z);
        return y > 0 && cold(x, z) && level.isEmptyBlock(p) && !level.getBlockState(p.below()).is(Blocks.ICE) && Blocks.SNOW.defaultBlockState().canSurvive(level, p);
    }

    public boolean canPlace(int id, int x, int y, int z, int side) {
        if (y < 1 || y >= 256) {
            return false;
        }
        BlockPos p = new BlockPos(x, y, z);
        if (id == 106) {
            Direction d = Direction.from3DDataValue(side);
            return level.getBlockState(p.relative(d.getOpposite())).isFaceSturdy(level, p.relative(d.getOpposite()), d);
        }
        int below = getBlockId(x, y - 1, z);
        return switch (id) {
            case 32 -> below == 12;
            case 39, 40 -> below == 110 || skyLight(x, y, z) < 13 && level.getBlockState(p.below()).isFaceSturdy(level, p.below(), Direction.UP);
            case 31, 37, 38 -> (below == 2 || below == 3) && skyLight(x, y, z) >= 8;
            default -> ZPLegacyBlockMapper.fromLegacy(id, 0, this.eraseOres).canSurvive(level, p);
        };
    }

    public void liquidTick(int id, int x, int y, int z, Random random) {
        var fluid = id == 10 || id == 11 ? Fluids.LAVA : Fluids.WATER;
        level.scheduleTick(new BlockPos(x, y, z), fluid, fluid.getTickDelay(level));
    }
}

/*
 *
 *  * zpm3forge
 *  * Copyright (C) 2026 gltexture
 *  *
 *  * This program is free software: you can redistribute it and/or modify
 *  * it under the terms of the GNU General Public License as published by
 *  * the Free Software Foundation, either version 3 of the License, or
 *  * (at your option) any later version.
 *  *
 *  * This program is distributed in the hope that it will be useful,
 *  * but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 *  * GNU General Public License for more details.
 *  *
 *  * You should have received a copy of the GNU General Public License
 *  * along with this program. If not, see <https://www.gnu.org/licenses/>.
 *
 */

package ru.gltexture.zpm3.modules.worldgen.generation;

import com.google.common.base.Suppliers;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistryAccess;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.*;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import org.jetbrains.annotations.NotNull;
import ru.gltexture.zpm3.modules.worldgen.retroGen145.chunk.LegacyTerrain;
import ru.gltexture.zpm3.modules.worldgen.retroGen145.chunk.ZPLegacyBiomeSource;
import ru.gltexture.zpm3.modules.worldgen.retroGen145.world.ZPLegacyWorld;

import java.util.EnumSet;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

// TODO: Remake
// Its just a temporary chunk-gen class
public abstract class ZPRetro145ChunkGen extends NoiseBasedChunkGenerator {
    public final Holder<NoiseGeneratorSettings> settings;
    protected final Supplier<List<FeatureSorter.StepFeatureData>> featuresPerStep;
    protected final Function<Holder<Biome>, BiomeGenerationSettings> generationSettingsGetter;

    protected volatile long worldSeed;
    protected volatile LegacyTerrain legacyTerrain;

    public ZPRetro145ChunkGen(BiomeSource pBiomeSource, Holder<NoiseGeneratorSettings> noiseGeneratorSettingsHolder) {
        super(pBiomeSource, noiseGeneratorSettingsHolder);
        this.settings = noiseGeneratorSettingsHolder;
        this.generationSettingsGetter = (biomeHolder) -> biomeHolder.value().getGenerationSettings();
        this.featuresPerStep = Suppliers.memoize(() -> {
            return FeatureSorter.buildFeaturesPerStep(List.copyOf(pBiomeSource.possibleBiomes()), (p_223216_) -> {
                return this.generationSettingsGetter.apply(p_223216_).features();
            }, true);
        });
    }

    private static boolean isOreFeature(PlacedFeature placedFeature) {
        return placedFeature.getFeatures().anyMatch(configuredFeature -> configuredFeature.feature() == Feature.ORE);
    }

    @Override
    public void createStructures(@NotNull RegistryAccess registryAccess, @NotNull ChunkGeneratorStructureState structureState, @NotNull StructureManager structureManager, @NotNull ChunkAccess chunk, @NotNull StructureTemplateManager structureTemplateManager) {
    }

    protected abstract boolean includeOres();

    @Override
    public @NotNull CompletableFuture<ChunkAccess> fillFromNoise(@NotNull Executor executor, @NotNull Blender blender, @NotNull RandomState randomState, @NotNull StructureManager structureManager, @NotNull ChunkAccess chunk) {
        return CompletableFuture.supplyAsync(() -> {
            ChunkPos pos = chunk.getPos();
            LegacyTerrain.Result result = this.legacyTerrain.generate(pos.x, pos.z);
            BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();
            for (int x = 0; x < 16; x++) {
                for (int z = 0; z < 16; z++) {
                    for (int y = 0; y < 128; y++) {
                        int id = result.block(x, y, z);
                        if (id == 0) {
                            continue;
                        }
                        BlockState state = ZPLegacyBlockMapper.fromLegacy(id, 0, this.includeOres());
                        mutable.set(pos.getMinBlockX() + x, y, pos.getMinBlockZ() + z);
                        chunk.setBlockState(mutable, state, false);
                    }
                }
            }
            Heightmap.primeHeightmaps(chunk, EnumSet.of(Heightmap.Types.WORLD_SURFACE_WG, Heightmap.Types.OCEAN_FLOOR_WG));
            return chunk;
        }, executor);
    }


    @Override
    public void buildSurface(WorldGenRegion region, StructureManager structureManager, RandomState randomState, ChunkAccess chunk) {
    }

    @Override
    public void applyCarvers(WorldGenRegion region, long seed, RandomState randomState, BiomeManager biomeManager, StructureManager structureManager, ChunkAccess chunk, GenerationStep.Carving step) {
    }

    /*
    @Override
    public ChunkAccess doFill(Blender pBlender, StructureManager pStructureManager, RandomState pRandom, ChunkAccess pChunk, int pMinCellY, int pCellCountY) {
        NoiseChunk noisechunk = pChunk.getOrCreateNoiseChunk((p_224255_) -> {
            return this.createNoiseChunk(p_224255_, pStructureManager, pBlender, pRandom);
        });
        Heightmap heightmap = pChunk.getOrCreateHeightmapUnprimed(Heightmap.Types.OCEAN_FLOOR_WG);
        Heightmap heightmap1 = pChunk.getOrCreateHeightmapUnprimed(Heightmap.Types.WORLD_SURFACE_WG);
        ChunkPos chunkpos = pChunk.getPos();
        int i = chunkpos.getMinBlockX();
        int j = chunkpos.getMinBlockZ();
        Aquifer aquifer = noisechunk.aquifer();
        noisechunk.initializeForFirstCellX();
        BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();
        int k = noisechunk.cellWidth();
        int l = noisechunk.cellHeight();
        int i1 = 16 / k;
        int j1 = 16 / k;

        for(int k1 = 0; k1 < i1; ++k1) {
            noisechunk.advanceCellX(k1);

            for(int l1 = 0; l1 < j1; ++l1) {
                int i2 = pChunk.getSectionsCount() - 1;
                LevelChunkSection levelchunksection = pChunk.getSection(i2);

                for(int j2 = pCellCountY - 1; j2 >= 0; --j2) {
                    noisechunk.selectCellYZ(j2, l1);

                    for(int k2 = l - 1; k2 >= 0; --k2) {
                        int l2 = (pMinCellY + j2) * l + k2;
                        int i3 = l2 & 15;
                        int j3 = pChunk.getSectionIndex(l2);
                        if (i2 != j3) {
                            i2 = j3;
                            levelchunksection = pChunk.getSection(j3);
                        }

                        double d0 = (double)k2 / (double)l;
                        noisechunk.updateForY(l2, d0);

                        for(int k3 = 0; k3 < k; ++k3) {
                            int l3 = i + k1 * k + k3;
                            int i4 = l3 & 15;
                            double d1 = (double)k3 / (double)k;
                            noisechunk.updateForX(l3, d1);

                            for(int j4 = 0; j4 < k; ++j4) {
                                int k4 = j + l1 * k + j4;
                                int l4 = k4 & 15;
                                double d2 = (double)j4 / (double)k;
                                noisechunk.updateForZ(k4, d2);
                                BlockState blockstate = noisechunk.getInterpolatedState();
                                if (blockstate == null) {
                                    blockstate = this.settings.value().defaultBlock();
                                }

                                blockstate = this.debugPreliminarySurfaceLevel(noisechunk, l3, l2, k4, blockstate);
                                if (!isOre(blockstate)) {
                                    if (blockstate != AIR && !SharedConstants.debugVoidTerrain(pChunk.getPos())) {
                                        levelchunksection.setBlockState(i4, i3, l4, blockstate, false);
                                        heightmap.update(i4, l2, l4, blockstate);
                                        heightmap1.update(i4, l2, l4, blockstate);
                                        if (aquifer.shouldScheduleFluidUpdate() && !blockstate.getFluidState().isEmpty()) {
                                            blockpos$mutableblockpos.set(l3, l2, k4);
                                            pChunk.markPosForPostprocessing(blockpos$mutableblockpos);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            noisechunk.swapSlices();
        }

        noisechunk.stopInterpolation();
        return pChunk;
    }
*/
    @Override
    public void applyBiomeDecoration(WorldGenLevel level, ChunkAccess chunk, StructureManager structureManager) {
        ChunkPos pos = chunk.getPos();
        ZPLegacyWorld world = new ZPLegacyWorld(level, (ZPLegacyBiomeSource) getBiomeSource(), true);
        world.populate(this.worldSeed, pos.x, pos.z);
    }

    private static boolean isOre(BlockState state) {
        return state.is(BlockTags.COAL_ORES)
                || state.is(BlockTags.IRON_ORES)
                || state.is(BlockTags.COPPER_ORES)
                || state.is(BlockTags.GOLD_ORES)
                || state.is(BlockTags.REDSTONE_ORES)
                || state.is(BlockTags.LAPIS_ORES)
                || state.is(BlockTags.DIAMOND_ORES)
                || state.is(BlockTags.EMERALD_ORES);
    }

    @Override
    public ChunkGeneratorStructureState createState(HolderLookup<StructureSet> sets, RandomState state, long seed) {
        this.worldSeed = seed;
        this.legacyTerrain = ((ZPLegacyBiomeSource) getBiomeSource()).bind(seed);
        return ChunkGeneratorStructureState.createForFlat(state, seed, getBiomeSource(), Stream.empty());
    }
}

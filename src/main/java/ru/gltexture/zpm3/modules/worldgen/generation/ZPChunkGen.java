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
import it.unimi.dsi.fastutil.ints.IntArraySet;
import it.unimi.dsi.fastutil.ints.IntSet;
import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import net.minecraft.CrashReport;
import net.minecraft.ReportedException;
import net.minecraft.SharedConstants;
import net.minecraft.core.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.FeatureSorter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.levelgen.*;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Unique;

import java.util.*;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// TODO: Remake
// Its just a temporary chunk-gen class
public class ZPChunkGen extends NoiseBasedChunkGenerator {
    public static final Codec<ZPChunkGen> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    BiomeSource.CODEC
                            .fieldOf("biome_source")
                            .forGetter(generator -> generator.biomeSource),
                    NoiseGeneratorSettings.CODEC
                            .fieldOf("settings")
                            .forGetter(generator -> generator.settings)
            ).apply(instance, instance.stable(ZPChunkGen::new)));

    public final Holder<NoiseGeneratorSettings> settings;
    private final Supplier<List<FeatureSorter.StepFeatureData>> featuresPerStep;
    private final Function<Holder<Biome>, BiomeGenerationSettings> generationSettingsGetter;

    public ZPChunkGen(BiomeSource pBiomeSource, Holder<NoiseGeneratorSettings> noiseGeneratorSettingsHolder) {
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
    public @NotNull ChunkGeneratorStructureState createState(@NotNull HolderLookup<StructureSet> structureSets, @NotNull RandomState randomState, long seed) {
        return ChunkGeneratorStructureState.createForFlat(randomState, seed, this.biomeSource, Stream.empty());
    }
}

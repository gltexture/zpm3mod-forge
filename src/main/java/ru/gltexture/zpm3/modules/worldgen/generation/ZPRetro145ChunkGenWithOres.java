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
public class ZPRetro145ChunkGenWithOres extends ZPRetro145ChunkGen {
    public static final Codec<ZPRetro145ChunkGenWithOres> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    BiomeSource.CODEC
                            .fieldOf("biome_source")
                            .forGetter(generator -> generator.biomeSource),
                    NoiseGeneratorSettings.CODEC
                            .fieldOf("settings")
                            .forGetter(generator -> generator.settings)
            ).apply(instance, instance.stable(ZPRetro145ChunkGenWithOres::new)));

    public ZPRetro145ChunkGenWithOres(BiomeSource pBiomeSource, Holder<NoiseGeneratorSettings> noiseGeneratorSettingsHolder) {
        super(pBiomeSource, noiseGeneratorSettingsHolder);
    }

    @Override
    protected boolean includeOres() {
        return true;
    }

    @Override
    public @NotNull Codec<ZPRetro145ChunkGenWithOres> codec() {
        return CODEC;
    }
}

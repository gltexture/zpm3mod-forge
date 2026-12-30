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

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import org.jetbrains.annotations.NotNull;
import ru.gltexture.zpm3.modules.worldgen.retroGen145.chunk.ZPLegacyBiomeSource;
import ru.gltexture.zpm3.modules.worldgen.retroGen145.world.ZPLegacyWorld;

// TODO: Remake
// Its just a temporary chunk-gen class
public class ZPRetro145ChunkGenWithoutOres extends ZPRetro145ChunkGen {
    public static final Codec<ZPRetro145ChunkGenWithoutOres> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    BiomeSource.CODEC
                            .fieldOf("biome_source")
                            .forGetter(generator -> generator.biomeSource),
                    NoiseGeneratorSettings.CODEC
                            .fieldOf("settings")
                            .forGetter(generator -> generator.settings)
            ).apply(instance, instance.stable(ZPRetro145ChunkGenWithoutOres::new)));

    public ZPRetro145ChunkGenWithoutOres(BiomeSource pBiomeSource, Holder<NoiseGeneratorSettings> noiseGeneratorSettingsHolder) {
        super(pBiomeSource, noiseGeneratorSettingsHolder);
    }

    @Override
    public void applyBiomeDecoration(WorldGenLevel level, ChunkAccess chunk, StructureManager structureManager) {
        ChunkPos pos = chunk.getPos();
        ZPLegacyWorld world = new ZPLegacyWorld(level, (ZPLegacyBiomeSource) getBiomeSource(), false);
        world.populate(this.worldSeed, pos.x, pos.z);
    }


    @Override
    protected boolean includeOres() {
        return false;
    }

    @Override
    public @NotNull Codec<ZPRetro145ChunkGenWithoutOres> codec() {
        return CODEC;
    }
}

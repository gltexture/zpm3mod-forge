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

package ru.gltexture.zpm3.modules.worldgen.init;

import com.mojang.serialization.Codec;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;
import ru.gltexture.zpm3.engine.core.ZPRegistryConveyor;
import ru.gltexture.zpm3.engine.helpers.ZPDispenseProjectileHelper;
import ru.gltexture.zpm3.engine.helpers.gen.ZPDataGenHelper;
import ru.gltexture.zpm3.engine.helpers.gen.data.ZPGenTextureData;
import ru.gltexture.zpm3.engine.instances.items.*;
import ru.gltexture.zpm3.engine.registry.ZPCommonRegistry;
import ru.gltexture.zpm3.engine.registry.collection.IZPCollectRegistryObjects;
import ru.gltexture.zpm3.engine.service.ZPUtility;
import ru.gltexture.zpm3.modules.common.init.ZPTabs;
import ru.gltexture.zpm3.modules.entity.init.ZPEntities;
import ru.gltexture.zpm3.modules.entity.instances.throwables.ZPPlateEntity;
import ru.gltexture.zpm3.modules.melee_throwables_tools.init.ZPMeleeThrowableToolsItems;
import ru.gltexture.zpm3.modules.melee_throwables_tools.init.helper.ZPRegMelee;
import ru.gltexture.zpm3.modules.melee_throwables_tools.init.helper.ZPRegThrowable;
import ru.gltexture.zpm3.modules.melee_throwables_tools.init.helper.ZPRegToolItems;
import ru.gltexture.zpm3.modules.melee_throwables_tools.instances.items.ZPCrowbarSword;
import ru.gltexture.zpm3.modules.melee_throwables_tools.instances.items.ZPMatches;
import ru.gltexture.zpm3.modules.melee_throwables_tools.instances.items.ZPMetalCuttersTool;
import ru.gltexture.zpm3.modules.melee_throwables_tools.instances.items.ZPWrenchTool;
import ru.gltexture.zpm3.modules.melee_throwables_tools.instances.items.admin.ZPAdminWrenchFadingBlocks;
import ru.gltexture.zpm3.modules.melee_throwables_tools.instances.melee.ZPBroomSword;
import ru.gltexture.zpm3.modules.worldgen.generation.ZPChunkGen;
import ru.gltexture.zpm3.modules.worldgen.generation.ZPRetro145ChunkGen;
import ru.gltexture.zpm3.modules.worldgen.generation.ZPRetro145ChunkGenWithOres;
import ru.gltexture.zpm3.modules.worldgen.generation.ZPRetro145ChunkGenWithoutOres;

public class ZPWorldGenCodecs extends ZPCommonRegistry<Codec<? extends ChunkGenerator>> implements IZPCollectRegistryObjects {
    public static RegistryObject<Codec<ZPChunkGen>> zpm_chunk;
    public static RegistryObject<Codec<ZPRetro145ChunkGenWithoutOres>> zpm_retro145_chunk;
    public static RegistryObject<Codec<ZPRetro145ChunkGenWithOres>> zpm_retro145_with_ores__chunk;

    public ZPWorldGenCodecs() {
        super(ZPRegistryConveyor.Target.CHUNK_GENERATOR);
    }

    @Override
    protected void runRegister(@NotNull ZPRegSupplier<Codec<? extends ChunkGenerator>> regSupplier) {
        ZPWorldGenCodecs.zpm_chunk = regSupplier.register("zpm_chunk", () -> ZPChunkGen.CODEC).end();
        ZPWorldGenCodecs.zpm_retro145_chunk = regSupplier.register("zpm_retro145_chunk", () -> ZPRetro145ChunkGenWithoutOres.CODEC).end();
        ZPWorldGenCodecs.zpm_retro145_with_ores__chunk = regSupplier.register("zpm_retro145_with_ores__chunk", () -> ZPRetro145ChunkGenWithOres.CODEC).end();
    }

    @Override
    protected void postRegister(String name, RegistryObject<Codec<? extends ChunkGenerator>> object) {
    }

    @Override
    public int priority() {
        return 0;
    }

    @Override
    public @NotNull String getID() {
        return this.getClass().getSimpleName();
    }
}
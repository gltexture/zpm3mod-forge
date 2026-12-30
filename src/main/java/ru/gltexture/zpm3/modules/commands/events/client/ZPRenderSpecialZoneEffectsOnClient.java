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

package ru.gltexture.zpm3.modules.commands.events.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.ChunkPos;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector2i;
import org.joml.Vector3f;
import ru.gltexture.zpm3.engine.core.ZPSide;
import ru.gltexture.zpm3.engine.core.random.ZPRandom;
import ru.gltexture.zpm3.engine.events.ZPForgeEventHandlerClass;
import ru.gltexture.zpm3.engine.service.Pair;
import ru.gltexture.zpm3.modules.commands.zones.ZPZoneChecks;
import ru.gltexture.zpm3.modules.commands.zones.ZPZoneFlag;
import ru.gltexture.zpm3.modules.commands.zones.ZPZoneManager;
import ru.gltexture.zpm3.engine.client.rendering.util.ZPCommonClientUtils;

import java.util.*;
import java.util.List;

@OnlyIn(Dist.CLIENT)
public class ZPRenderSpecialZoneEffectsOnClient implements ZPForgeEventHandlerClass {
    private static final Map<ZPZoneFlag, RenderZoneEffect> zoneEffectMap = new HashMap<>();

    public ZPRenderSpecialZoneEffectsOnClient() {
    }

    public static void registerZoneEffect(@NotNull final ZPZoneFlag flag, @NotNull final RenderZoneEffect effect) {
        ZPRenderSpecialZoneEffectsOnClient.zoneEffectMap.put(flag, effect);
    }

    @Override
    public @NotNull ZPSide getSide() {
        return ZPSide.CLIENT;
    }

    @Override
    public @NotNull Mod.EventBusSubscriber.Bus getBus() {
        return Mod.EventBusSubscriber.Bus.FORGE;
    }

    @OnlyIn(Dist.CLIENT)
    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        Minecraft mc = Minecraft.getInstance();

        if (mc.level == null || mc.player == null || mc.isPaused()) {
            return;
        }

        ZPZoneManager.ZonesContainer container = ZPZoneManager.INSTANCE.ZONES_CONTAINER(mc.level);
        if (container == null) {
            return;
        }

        ChunkPos center = mc.player.chunkPosition();
        int viewDistance = mc.options.renderDistance().get();

        for (int chunkX = center.x - viewDistance; chunkX <= center.x + viewDistance; chunkX++) {
            for (int chunkZ = center.z - viewDistance; chunkZ <= center.z + viewDistance; chunkZ++) {
                if (mc.level.getChunkSource().getChunk(chunkX, chunkZ, false) == null) {
                    continue;
                }
                List<ZPZoneManager.Zone> zones = container.getFast_ChunkLookupTable().get(new Vector2i(chunkX, chunkZ));
                if (zones == null) {
                    continue;
                }
                for (ZPZoneManager.Zone zone : zones) {
                    for (ZPZoneFlag flag : zone.flags()) {
                        RenderZoneEffect effect = zoneEffectMap.get(flag);
                        if (effect != null) {
                            effect.render(zone, chunkX, chunkZ);
                        }
                    }
                }
            }
        }
    }

    public static void renderCloudDefaultFun(@NotNull ZPZoneManager.Zone zone, int chunkX, int chunkZ, boolean acid) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) {
            return;
        }

        Pair<Vector3f, Vector3f> pair = ZPZoneManager.Zone.min_max(zone.start(), zone.end());

        Vector3f min = pair.first();
        Vector3f max = pair.second();

        float chunkMinX = chunkX * 16.0f;
        float chunkMaxX = chunkMinX + 16.0f;
        float chunkMinZ = chunkZ * 16.0f;
        float chunkMaxZ = chunkMinZ + 16.0f;

        float minX = Math.max(min.x(), chunkMinX);
        float maxX = Math.min(max.x(), chunkMaxX);
        float minZ = Math.max(min.z(), chunkMinZ);
        float maxZ = Math.min(max.z(), chunkMaxZ);

        if (minX >= maxX || minZ >= maxZ) {
            return;
        }

        final int particles = 1;

        final ClientLevel level = Minecraft.getInstance().level;
        if (level == null || minX >= maxX || minZ >= maxZ || min.y() >= max.y()) {
            return;
        }

        final Random random = ZPRandom.getRandom();
        final BlockPos.MutableBlockPos blockPos = new BlockPos.MutableBlockPos();
        final int maxAttempts = 6;
        for (int i = 0; i < particles; i++) {
            float x;
            float y;
            float z;
            int currentAttempt = 0;
            do {
                x = random.nextFloat(minX, maxX);
                y = random.nextFloat(min.y(), max.y());
                z = random.nextFloat(minZ, maxZ);
                blockPos.set(x, y, z);
                currentAttempt++;
            } while (currentAttempt < maxAttempts && level.getBlockState(blockPos).isCollisionShapeFullBlock(level, blockPos));

            if (level.getBlockState(blockPos).isCollisionShapeFullBlock(level, blockPos)) {
                continue;
            }
            if (acid ? ZPZoneChecks.INSTANCE.isNoAcidAffection(level, blockPos) : ZPZoneChecks.INSTANCE.isNoToxicAffection(level, blockPos)) {
                continue;
            }
            final Vector3f pos = new Vector3f(x, y, z);
            final Vector3f vel = ZPRandom.instance.randomVector3f(new Vector3f(-0.005f), new Vector3f(0.005f, 0.02f, 0.005f));
            if (random.nextFloat() <= 0.015f) {
                final float scale = 4.5f + random.nextFloat() * 2.5f;

                if (acid) {
                    ZPCommonClientUtils.emmitAcidParticle(true, scale, pos, vel);
                } else {
                    ZPCommonClientUtils.emmitToxicParticle(true, scale, pos, vel);
                }
            }
            final float scale = 1.5f + random.nextFloat() * 1.5f;
            if (acid) {
                ZPCommonClientUtils.emmitAcidParticle(false, scale, pos, vel);
            } else {
                ZPCommonClientUtils.emmitToxicParticle(false, scale, pos, vel);
            }
        }
    }

    @FunctionalInterface
    public interface RenderZoneEffect {
        void render(ZPZoneManager.Zone zone, int chunkX, int chunkZ);
    }
}

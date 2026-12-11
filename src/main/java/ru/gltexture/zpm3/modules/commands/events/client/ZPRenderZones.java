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

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Transformation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;
import ru.gltexture.zpm3.engine.core.ZPSide;
import ru.gltexture.zpm3.engine.events.ZPForgeEventHandlerClass;
import ru.gltexture.zpm3.modules.commands.zones.ZPZoneManager;
import ru.gltexture.zpm3.modules.commands.imgui.ZPImGuiCreativeUtilityUI;
import ru.gltexture.zpm3.modules.debug.render.ZPRenderLines;

import java.util.Collection;

public class ZPRenderZones implements ZPForgeEventHandlerClass {
    public ZPRenderZones() {
    }

    @Override
    public @NotNull ZPSide getSide() {
        return ZPSide.CLIENT;
    }

    @Override
    public @NotNull Mod.EventBusSubscriber.Bus getBus() {
        return Mod.EventBusSubscriber.Bus.FORGE;
    }

    @SubscribeEvent
    public static void onRenderWorld(RenderLevelStageEvent event) {
        if (Minecraft.getInstance().player != null) {
            if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_ENTITIES && ZPImGuiCreativeUtilityUI.ENABLE_UTILITY) {
                var buffers = Minecraft.getInstance().renderBuffers().bufferSource();
                VertexConsumer consumer = buffers.getBuffer(RenderType.lines());
                //GL46.glDisable(GL46.GL_DEPTH_TEST);
                final Collection<ZPZoneManager.Zone> zones = ZPZoneManager.INSTANCE.getAllZonesOnLevel(Minecraft.getInstance().player.level());
                {
                    final Vector3f stVec = new Vector3f(ZPImGuiCreativeUtilityUI.inputStart[0], ZPImGuiCreativeUtilityUI.inputStart[1], ZPImGuiCreativeUtilityUI.inputStart[2]);
                    final Vector3f ndVec = new Vector3f(ZPImGuiCreativeUtilityUI.inputEnd[0], ZPImGuiCreativeUtilityUI.inputEnd[1], ZPImGuiCreativeUtilityUI.inputEnd[2]);
                    final Vector3f min = new Vector3f(Math.min(stVec.x(), ndVec.x()), Math.min(stVec.y(), ndVec.y()), Math.min(stVec.z(), ndVec.z()));
                    final Vector3f max = new Vector3f(Math.max(stVec.x(), ndVec.x()), Math.max(stVec.y(), ndVec.y()), Math.max(stVec.z(), ndVec.z()));
                    {
                        AABB box = new AABB(min.x + 0.5, min.y,min.z + 0.5, max.x + 0.5, max.y + 0.5, max.z + 0.5);
                        ZPRenderLines.drawBoxDebug(event.getPoseStack(), consumer, box, 0.0f, 1.0f, 1.0f, 1.0f);
                    }
                }
                if (zones == null || zones.isEmpty()) {
                    return;
                }
                zones.forEach(e -> {
                    AABB box = new AABB(e.start().x + 0.5, e.start().y,e.start().z + 0.5, e.end().x + 0.5,e.end().y + 0.5,e.end().z + 0.5);
                    final Vector3f color = ZPImGuiCreativeUtilityUI.currentSelectedZoneID != null && ZPImGuiCreativeUtilityUI.currentSelectedZoneID.equals(e.uniqueId()) ? new Vector3f(1.0f, 0.0f, 0.0f) : new Vector3f(1.0f);
                    ZPRenderLines.drawBoxDebug(event.getPoseStack(), consumer, box, color.x, color.y, color.z, 1.0f);
                });
                buffers.endBatch(RenderType.lines());
                //GL46.glEnable(GL46.GL_DEPTH_TEST);
            }
        }
    }
}
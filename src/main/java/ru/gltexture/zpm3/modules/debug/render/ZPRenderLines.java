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

package ru.gltexture.zpm3.modules.debug.render;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3i;
import ru.gltexture.zpm3.engine.service.Pair;
import ru.gltexture.zpm3.modules.commands.zones.ZPZoneManager;

public class ZPRenderLines {
    public static void drawLine(PoseStack poseStack, Vector3f start, Vector3f end, float r, float g, float b, float a) {
        Camera camera = Minecraft.getInstance().gameRenderer.getMainCamera();
        Vec3 camPos = camera.getPosition();

        final Vector3f s = new Vector3f(start).sub((float) camPos.x, (float) camPos.y, (float) camPos.z);
        final Vector3f e = new Vector3f(end).sub((float) camPos.x, (float) camPos.y, (float) camPos.z);

        Matrix4f matrix = poseStack.last().pose();
        MultiBufferSource.BufferSource bufferSource = Minecraft.getInstance().renderBuffers().bufferSource();
        VertexConsumer builder = bufferSource.getBuffer(RenderType.lines());
        for (Direction direction : LevelRenderer.DIRECTIONS) {
            builder.vertex(matrix, s.x(), s.y(), s.z()).color(r, g, b, a).normal(direction.getStepX(), direction.getStepY(), direction.getStepZ()).endVertex();
            builder.vertex(matrix, e.x(), e.y(), e.z()).color(r, g, b, a).normal(direction.getStepX(), direction.getStepY(), direction.getStepZ()).endVertex();
        }
        bufferSource.endBatch(RenderType.lines());
    }

    public static void drawLine(PoseStack poseStack, VertexConsumer consumer, Vector3f start, Vector3f end, float r, float g, float b, float a) {
        Camera camera = Minecraft.getInstance().gameRenderer.getMainCamera();
        Vec3 cameraPos = camera.getPosition();
        Vector3f s = new Vector3f(start).sub((float) cameraPos.x, (float) cameraPos.y, (float) cameraPos.z);
        Vector3f e = new Vector3f(end).sub((float) cameraPos.x, (float) cameraPos.y, (float) cameraPos.z);
        Vector3f direction = new Vector3f(e).sub(s).normalize();
        Vector3f reference = Math.abs(direction.y) < 0.99F ? new Vector3f(0.0F, 1.0F, 0.0F) : new Vector3f(1.0F, 0.0F, 0.0F);
        Vector3f normal = direction.cross(reference).normalize();
        Matrix4f matrix = poseStack.last().pose();
        consumer.vertex(matrix, s.x, s.y, s.z).color(r, g, b, a).normal(normal.x, normal.y, normal.z).endVertex();
        consumer.vertex(matrix, e.x, e.y, e.z).color(r, g, b, a).normal(normal.x, normal.y, normal.z).endVertex();
    }

    public static void drawBoxDebug(PoseStack poseStack, VertexConsumer consumer, AABB box, float r, float g, float b, float a) {
        float minX = (float) box.minX;
        float minY = (float) box.minY;
        float minZ = (float) box.minZ;

        float maxX = (float) box.maxX;
        float maxY = (float) box.maxY;
        float maxZ = (float) box.maxZ;

        Vector3f p000 = new Vector3f(minX, minY, minZ);
        Vector3f p001 = new Vector3f(minX, minY, maxZ);
        Vector3f p010 = new Vector3f(minX, maxY, minZ);
        Vector3f p011 = new Vector3f(minX, maxY, maxZ);

        Vector3f p100 = new Vector3f(maxX, minY, minZ);
        Vector3f p101 = new Vector3f(maxX, minY, maxZ);
        Vector3f p110 = new Vector3f(maxX, maxY, minZ);
        Vector3f p111 = new Vector3f(maxX, maxY, maxZ);

        drawLine(poseStack, consumer, p000, p001, r, g, b, a);
        drawLine(poseStack, consumer, p001, p101, r, g, b, a);
        drawLine(poseStack, consumer, p101, p100, r, g, b, a);
        drawLine(poseStack, consumer, p100, p000, r, g, b, a);

        drawLine(poseStack, consumer, p010, p011, r, g, b, a);
        drawLine(poseStack, consumer, p011, p111, r, g, b, a);
        drawLine(poseStack, consumer, p111, p110, r, g, b, a);
        drawLine(poseStack, consumer, p110, p010, r, g, b, a);

        drawLine(poseStack, consumer, p000, p010, r, g, b, a);
        drawLine(poseStack, consumer, p001, p011, r, g, b, a);
        drawLine(poseStack, consumer, p100, p110, r, g, b, a);
        drawLine(poseStack, consumer, p101, p111, r, g, b, a);
    }
}

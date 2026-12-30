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

package ru.gltexture.zpm3.modules.guns.rendering;

import com.mojang.blaze3d.shaders.Uniform;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.GameType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import org.joml.*;
import org.lwjgl.opengl.*;
import org.lwjgl.system.MemoryStack;
import ru.gltexture.zpm3.engine.client.rendering.util.ZPRenderingUtil;
import ru.gltexture.zpm3.modules.debug.imgui.ZPImGuiDebugInterface;
import ru.gltexture.zpm3.engine.client.rendering.gl.fbo.FBOTexture2DProgram;
import ru.gltexture.zpm3.modules.guns.rendering.fx.ZPDefaultGunMuzzleflashFX;
import ru.gltexture.zpm3.engine.client.rendering.shaders.ZPDefaultShaders;
import ru.gltexture.zpm3.engine.service.Pair;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.List;
import java.util.Objects;

@Deprecated(forRemoval = true)
@OnlyIn(Dist.CLIENT)
public abstract class ZPGunLayersProcessing {
    @SuppressWarnings("unchecked")
    public static void postRenderMflash1Person(@NotNull Matrix4f orthographic2D, @NotNull Matrix4f fullMatrix, @NotNull Matrix4f halfMatrix, ZPDefaultGunMuzzleflashFX defaultGunMuzzleflashFX) {
        {
           Minecraft.getInstance().getMainRenderTarget().bindWrite(true);
           RenderSystem.enableBlend();
           RenderSystem.defaultBlendFunc();
           RenderSystem.disableDepthTest();
           RenderSystem.depthMask(false);
           RenderSystem.disableCull();
           RenderSystem.disableScissor();
        }
        try (OpenGLStateGuard ignored = new OpenGLStateGuard()) {
            @NotNull Minecraft minecraft = Minecraft.getInstance();
            boolean flag = minecraft.getCameraEntity() instanceof LivingEntity && ((LivingEntity) minecraft.getCameraEntity()).isSleeping();
            if (!(minecraft.options.getCameraType().isFirstPerson() && !flag && !minecraft.options.hideGui && Objects.requireNonNull(minecraft.gameMode).getPlayerMode() != GameType.SPECTATOR)) {
                ZPDefaultGunMuzzleflashFX.muzzleflashFBO.bindFBO();
                GL46.glDrawBuffers(new int[]{GL46.GL_COLOR_ATTACHMENT0, GL46.GL_COLOR_ATTACHMENT1, GL46.GL_COLOR_ATTACHMENT2});
                GL46.glClear(GL46.GL_COLOR_BUFFER_BIT | GL46.GL_DEPTH_BUFFER_BIT | GL46.GL_STENCIL_BUFFER_BIT);
                ZPDefaultGunMuzzleflashFX.muzzleflashFBO.unBindFBO();
                return;
            }

            final int w = ZPRenderingUtil.getWindowSize().x;
            final int h = ZPRenderingUtil.getWindowSize().y;

            final int iterations = ZPImGuiDebugInterface.muzzleflash1PersonFboPingPongOperations;
            FBOTexture2DProgram mainFbo = ZPDefaultGunMuzzleflashFX.muzzleflashBlurFBO;
            FBOTexture2DProgram secondFbo = ZPDefaultGunMuzzleflashFX.muzzleflashBlurFBOPingPong;
            FBOTexture2DProgram temp = null;

            {
                GL46.glEnable(GL46.GL_BLEND);
                GL46.glBlendEquation(GL46.GL_FUNC_ADD);
                GL46.glBlendFuncSeparate(GL46.GL_SRC_ALPHA, GL46.GL_ONE_MINUS_SRC_ALPHA, GL46.GL_ONE, GL46.GL_ONE_MINUS_SRC_ALPHA);
                mainFbo.bindFBO();
                GL46.glClearBufferfv(GL46.GL_COLOR, 0, new float[]{1.0f, 1.0f, 1.0f, 0.0f});
                GL46.glViewport(0, 0, w, h);
                {
                    ZPRenderingUtil.renderTextureIDScreenOverlayFromFBO(Objects.requireNonNull(ZPDefaultShaders.image.getShaderInstance()), (shaderToRender) -> {
                        Uniform mod = shaderToRender.getUniform("sModelViewMat");
                        Uniform proj = shaderToRender.getUniform("sProjMat");
                        Objects.requireNonNull(proj).set(orthographic2D);
                        Objects.requireNonNull(mod).set(halfMatrix);
                    }, List.of(Pair.of("texture_map", ZPDefaultGunMuzzleflashFX.muzzleflashFBO.getTextureByIndex(2))));
                }
                mainFbo.unBindFBO();
            }

            { //BLOOM PING-PONG BLUR(BOX)
                for (int i = 0; i < iterations; i++) {
                    mainFbo.bindFBO();
                    int finalI = i;
                    ZPRenderingUtil.renderTextureIDScreenOverlayFromFBO(Objects.requireNonNull(ZPDefaultShaders.blur13.getShaderInstance()), (shaderToRender) -> {
                        Uniform mod = shaderToRender.getUniform("sModelViewMat");
                        Uniform proj = shaderToRender.getUniform("sProjMat");
                        Uniform direction = shaderToRender.getUniform("direction");
                        if (finalI % 2 == 0) {
                            Objects.requireNonNull(direction).set(0.0f, 1.0f);
                        } else {
                            Objects.requireNonNull(direction).set(1.0f, 0.0f);
                        }
                        Objects.requireNonNull(proj).set(orthographic2D);
                        Objects.requireNonNull(mod).set(halfMatrix);
                    }, List.of(Pair.of("texture_map", mainFbo.getTextureByIndex(0))));
                    mainFbo.unBindFBO();

                    mainFbo.copyFBOtoFBOColor(secondFbo.getFrameBufferId(), new Pair[]{Pair.of(GL46.GL_COLOR_ATTACHMENT0, GL46.GL_COLOR_ATTACHMENT0)}
                            , new Vector2i((int) (w * ZPDefaultGunMuzzleflashFX.MFLASH_FBO_SCALE), (int) (h * ZPDefaultGunMuzzleflashFX.MFLASH_FBO_SCALE))
                            , new Vector2i((int) (w * ZPDefaultGunMuzzleflashFX.MFLASH_FBO_SCALE), (int) (h * ZPDefaultGunMuzzleflashFX.MFLASH_FBO_SCALE)));
                    temp = mainFbo;
                    mainFbo = secondFbo;
                    secondFbo = temp;
                }
            }

            //  ZPDefaultGunMuzzleflashFX.muzzleflashFBO.bindFBO();
            //  ZPDefaultGunMuzzleflashFX.muzzleflashFBO.connectTextureToBuffer(GL46.GL_COLOR_ATTACHMENT1, 1);
            //  if (true) {
            //      ClientRenderFunctions.renderTextureIDScreenOverlayFromFBO(Objects.requireNonNull(ZPDefaultShaders.image.getShaderInstance()), (shaderToRender) -> {
            //          Uniform mod = shaderToRender.getUniform("sModelViewMat");
            //          Uniform proj = shaderToRender.getUniform("sProjMat");
            //          Objects.requireNonNull(proj).set(orthographic2D);
            //          Objects.requireNonNull(mod).set(fullMatrix);
            //      }, List.of(Pair.of("texture_map", ZPDefaultGunMuzzleflashFX.muzzleflashBlurFBO.getTextureByIndex(0))));
            //  }
            //  ZPDefaultGunMuzzleflashFX.muzzleflashFBO.unBindFBO();

            Minecraft.getInstance().getMainRenderTarget().bindWrite(true);
            GL46.glBlendFuncSeparate(GL46.GL_ONE, GL46.GL_ONE_MINUS_SRC_ALPHA, GL46.GL_ONE, GL46.GL_ONE_MINUS_SRC_ALPHA);

            ZPRenderingUtil.renderTextureIDScreenOverlayFromFBO(Objects.requireNonNull(ZPDefaultShaders.gun_gluing.getShaderInstance()), (shaderToRender) -> {
                Uniform mod = shaderToRender.getUniform("sModelViewMat");
                Uniform proj = shaderToRender.getUniform("sProjMat");

                Uniform mflash_posRight = shaderToRender.getUniform("mflash_posRight");
                Uniform mflash_posLeft = shaderToRender.getUniform("mflash_posLeft");
                Uniform mflash_scissorRight = shaderToRender.getUniform("mflash_scissorRight");
                Uniform mflash_scissorLeft = shaderToRender.getUniform("mflash_scissorLeft");

                Vector3f pos1NDC = new Vector3f();
                Vector3f pos2NDC = new Vector3f();

                defaultGunMuzzleflashFX.getMuzzleflashFinal1PersonTransformation()[0].getTranslation(pos1NDC);
                defaultGunMuzzleflashFX.getMuzzleflashFinal1PersonTransformation()[1].getTranslation(pos2NDC);

                Vector4f pos1ScreenSpace = new Vector4f(pos1NDC, 1.0f).mul(RenderSystem.getProjectionMatrix());
                Vector4f pos2ScreenSpace = new Vector4f(pos2NDC, 1.0f).mul(RenderSystem.getProjectionMatrix());

                pos1NDC.set(pos1ScreenSpace.x / pos1ScreenSpace.w, pos1ScreenSpace.y / pos1ScreenSpace.w, pos1ScreenSpace.z / pos1ScreenSpace.w);
                pos2NDC.set(pos2ScreenSpace.x / pos2ScreenSpace.w, pos2ScreenSpace.y / pos2ScreenSpace.w, pos2ScreenSpace.z / pos2ScreenSpace.w);

                if (mflash_posRight != null) {
                    mflash_posRight.set(pos2NDC.x * 0.5f + 0.5f, pos2NDC.y * 0.5f + 0.5f, pos2NDC.z);
                }
                if (mflash_posLeft != null) {
                    mflash_posLeft.set(pos1NDC.x * 0.5f + 0.5f, pos1NDC.y * 0.5f + 0.5f, pos1NDC.z);
                }

                if (mflash_scissorRight != null) {
                    mflash_scissorRight.set(defaultGunMuzzleflashFX.getMuzzleflashScissor1Person()[1]);
                }
                if (mflash_scissorLeft != null) {
                    mflash_scissorLeft.set(defaultGunMuzzleflashFX.getMuzzleflashScissor1Person()[0]);
                }

                Objects.requireNonNull(proj).set(orthographic2D);
                Objects.requireNonNull(mod).set(fullMatrix);
            }, List.of(Pair.of("mflash_map", ZPDefaultGunMuzzleflashFX.muzzleflashFBO.getTextureByIndex(1)), Pair.of("texture_map", ZPDefaultGunMuzzleflashFX.muzzleflashFBO.getTextureByIndex(0)), Pair.of("mfash_bloom_map", ZPDefaultGunMuzzleflashFX.muzzleflashBlurFBO.getTextureByIndex(0))));
            GL46.glBlendFuncSeparate(GL46.GL_SRC_ALPHA, GL46.GL_ONE_MINUS_SRC_ALPHA, GL46.GL_ONE, GL46.GL_ONE_MINUS_SRC_ALPHA);
            GL46.glDisable(GL46.GL_BLEND);
        }
    }

    public static void postRender(ZPDefaultGunMuzzleflashFX defaultMuzzleflashFXUniversal) {
        final int w = ZPRenderingUtil.getWindowSize().x;
        final int h = ZPRenderingUtil.getWindowSize().y;
        final Matrix4f orthographic2D = new Matrix4f().setOrtho2D(0, w, h, 0);
        final Matrix4f fullMatrix = new Matrix4f().identity().translate(new Vector3f(0, h, 0f)).scale(w, -h, 1.0F);
        final Matrix4f halfMatrix = (new Matrix4f().identity().translate(new Vector3f(0, h, 0f)).scaleXY(w * ZPDefaultGunMuzzleflashFX.MFLASH_FBO_SCALE, -h * ZPDefaultGunMuzzleflashFX.MFLASH_FBO_SCALE));

        if (ZPDefaultGunMuzzleflashFX.useFancyRendering1person()) {
            ZPGunLayersProcessing.postRenderMflash1Person(orthographic2D, fullMatrix, halfMatrix, defaultMuzzleflashFXUniversal);
        }
    }

    //TEMP!!!!!!
    @Deprecated(forRemoval = true)
    public static final class OpenGLStateGuard implements AutoCloseable {

        private final int[] viewport = new int[4];
        private final int[] scissorBox = new int[4];

        private final int activeTexture;
        private final int texture2D;

        private final int blendSrcRgb;
        private final int blendDstRgb;
        private final int blendSrcAlpha;
        private final int blendDstAlpha;

        private final int blendEquationRgb;
        private final int blendEquationAlpha;

        private final boolean blend;
        private final boolean depthTest;
        private final boolean cullFace;
        private final boolean scissorTest;
        private final boolean depthMask;

        private boolean closed;

        public OpenGLStateGuard() {
            GL11.glGetIntegerv(GL11.GL_VIEWPORT, viewport);
            GL11.glGetIntegerv(GL11.GL_SCISSOR_BOX, scissorBox);

            activeTexture = GL11.glGetInteger(GL13.GL_ACTIVE_TEXTURE);
            texture2D = GL11.glGetInteger(GL11.GL_TEXTURE_BINDING_2D);

            blendSrcRgb = GL11.glGetInteger(GL14.GL_BLEND_SRC_RGB);
            blendDstRgb = GL11.glGetInteger(GL14.GL_BLEND_DST_RGB);
            blendSrcAlpha = GL11.glGetInteger(GL14.GL_BLEND_SRC_ALPHA);
            blendDstAlpha = GL11.glGetInteger(GL14.GL_BLEND_DST_ALPHA);

            blendEquationRgb = GL11.glGetInteger(GL20.GL_BLEND_EQUATION_RGB);
            blendEquationAlpha = GL11.glGetInteger(GL20.GL_BLEND_EQUATION_ALPHA);

            blend = GL11.glIsEnabled(GL11.GL_BLEND);
            depthTest = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);
            cullFace = GL11.glIsEnabled(GL11.GL_CULL_FACE);
            scissorTest = GL11.glIsEnabled(GL11.GL_SCISSOR_TEST);

            depthMask = GL11.glGetBoolean(GL11.GL_DEPTH_WRITEMASK);
        }

        @Override
        public void close() {
            if (closed) {
                return;
            }

            closed = true;

            GL11.glViewport(viewport[0], viewport[1], viewport[2], viewport[3]);
            GL11.glScissor(scissorBox[0], scissorBox[1], scissorBox[2], scissorBox[3]);

            GL13.glActiveTexture(activeTexture);
            GL11.glBindTexture(GL11.GL_TEXTURE_2D, texture2D);

            GL14.glBlendFuncSeparate(blendSrcRgb, blendDstRgb, blendSrcAlpha, blendDstAlpha);
            GL20.glBlendEquationSeparate(blendEquationRgb, blendEquationAlpha);

            setEnabled(GL11.GL_BLEND, blend);
            setEnabled(GL11.GL_DEPTH_TEST, depthTest);
            setEnabled(GL11.GL_CULL_FACE, cullFace);
            setEnabled(GL11.GL_SCISSOR_TEST, scissorTest);

            GL11.glDepthMask(depthMask);
        }

        private static void setEnabled(int capability, boolean enabled) {
            if (enabled) {
                GL11.glEnable(capability);
            } else {
                GL11.glDisable(capability);
            }
        }
    }
}

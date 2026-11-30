package xyz.bluspring.kilt.injects.blaze3d.opengl;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import org.lwjgl.opengl.GL33C;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import xyz.bluspring.kilt.helpers.mixin.CreateStatic;
import xyz.bluspring.kilt.injections.blaze3d.opengl.GlStateManagerInjection;

@Mixin(GlStateManager.class)
public abstract class GlStateManagerInject {
    @Unique private static final GlStateManagerInjection.StencilState STENCIL = new GlStateManagerInjection.StencilState();

    @CreateStatic
    private static void _disableStencilTest() {
        RenderSystem.assertOnRenderThread();
        STENCIL.mode.disable();
    }

    @CreateStatic
    private static void _enableStencilTest() {
        STENCIL.mode.enable();
    }

    @CreateStatic
    private static void _stencilFunc(int func, int ref, int readMask) {
        RenderSystem.assertOnRenderThread();
        if (func != STENCIL.frontFunc || ref != STENCIL.frontRef || readMask != STENCIL.frontReadMask
            || func != STENCIL.backFunc || ref != STENCIL.backRef || readMask != STENCIL.backReadMask) {
            STENCIL.frontFunc = func;
            STENCIL.frontRef = ref;
            STENCIL.frontReadMask = readMask;

            STENCIL.backFunc = func;
            STENCIL.backRef = ref;
            STENCIL.backReadMask = readMask;
            GL33C.glStencilFuncSeparate(GL33C.GL_FRONT_AND_BACK, func, ref, readMask);
        }
    }

    @CreateStatic
    private static void _stencilFuncFront(int func, int ref, int readMask) {
        RenderSystem.assertOnRenderThread();
        if (func != STENCIL.frontFunc || ref != STENCIL.frontRef || readMask != STENCIL.frontReadMask) {
            STENCIL.frontFunc = func;
            STENCIL.frontRef = ref;
            STENCIL.frontReadMask = readMask;

            GL33C.glStencilFuncSeparate(GL33C.GL_FRONT, func, ref, readMask);
        }
    }

    @CreateStatic
    private static void _stencilFuncBack(int func, int ref, int readMask) {
        RenderSystem.assertOnRenderThread();
        if (func != STENCIL.backFunc || ref != STENCIL.backRef || readMask != STENCIL.backReadMask) {
            STENCIL.backFunc = func;
            STENCIL.backRef = ref;
            STENCIL.backReadMask = readMask;
            GL33C.glStencilFuncSeparate(GL33C.GL_BACK, func, ref, readMask);
        }
    }

    @CreateStatic
    private static void _stencilMask(int mask) {
        RenderSystem.assertOnRenderThread();
        if (mask != STENCIL.writeMask) {
            STENCIL.writeMask = mask;
            GL33C.glStencilMask(mask);
        }
    }

    @CreateStatic
    private static void _stencilOp(int stencilFail, int depthFail, int pass) {
        RenderSystem.assertOnRenderThread();
        if (stencilFail != STENCIL.frontStencilFail || depthFail != STENCIL.frontDepthFail || pass != STENCIL.frontPass
            || stencilFail != STENCIL.backStencilFail || depthFail != STENCIL.backDepthFail || pass != STENCIL.backPass) {
            STENCIL.frontStencilFail = stencilFail;
            STENCIL.frontDepthFail = depthFail;
            STENCIL.frontPass = pass;

            STENCIL.backStencilFail = stencilFail;
            STENCIL.backDepthFail = depthFail;
            STENCIL.backPass = pass;

            GL33C.glStencilOpSeparate(GL33C.GL_FRONT_AND_BACK, stencilFail, depthFail, pass);
        }
    }

    @CreateStatic
    private static void _stencilOpFront(int stencilFail, int depthFail, int pass) {
        RenderSystem.assertOnRenderThread();
        if (stencilFail != STENCIL.frontStencilFail || depthFail != STENCIL.frontDepthFail || pass != STENCIL.frontPass) {
            STENCIL.frontStencilFail = stencilFail;
            STENCIL.frontDepthFail = depthFail;
            STENCIL.frontPass = pass;

            GL33C.glStencilOpSeparate(GL33C.GL_FRONT, stencilFail, depthFail, pass);
        }
    }

    @CreateStatic
    private static void _stencilOpBack(int stencilFail, int depthFail, int pass) {
        RenderSystem.assertOnRenderThread();
        if (stencilFail != STENCIL.backStencilFail || depthFail != STENCIL.backDepthFail || pass != STENCIL.backPass) {
            STENCIL.backStencilFail = stencilFail;
            STENCIL.backDepthFail = depthFail;
            STENCIL.backPass = pass;

            GL33C.glStencilOpSeparate(GL33C.GL_BACK, stencilFail, depthFail, pass);
        }
    }
}

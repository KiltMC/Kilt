package xyz.bluspring.kilt.injections.blaze3d.opengl;

import com.mojang.blaze3d.opengl.GlStateManager;
import org.lwjgl.opengl.GL32C;
import xyz.bluspring.kilt.helpers.FabricImplemented;
import xyz.bluspring.kilt.util.KiltHelper;

@FabricImplemented(GlStateManager.class)
public interface GlStateManagerInjection {
    static void _disableStencilTest() {
        throw KiltHelper.createMixinException(GlStateManagerInjection.class, "_disableStencilTest");
    }

    static void _enableStencilTest() {
        throw KiltHelper.createMixinException(GlStateManagerInjection.class, "_enableStencilTest");
    }

    static void _stencilFunc(int func, int ref, int readMask) {
        throw KiltHelper.createMixinException(GlStateManagerInjection.class, "_stencilFunc");
    }

    static void _stencilFuncFront(int func, int ref, int readMask) {
        throw KiltHelper.createMixinException(GlStateManagerInjection.class, "_stencilFuncFront");
    }

    static void _stencilFuncBack(int func, int ref, int readMask) {
        throw KiltHelper.createMixinException(GlStateManagerInjection.class, "_stencilFuncBack");
    }

    static void _stencilMask(int mask) {
        throw KiltHelper.createMixinException(GlStateManagerInjection.class, "_stencilMask");
    }

    static void _stencilOp(int stencilFail, int depthFail, int pass) {
        throw KiltHelper.createMixinException(GlStateManagerInjection.class, "_stencilOp");
    }

    static void _stencilOpFront(int stencilFail, int depthFail, int pass) {
        throw KiltHelper.createMixinException(GlStateManagerInjection.class, "_stencilOpFront");
    }

    static void _stencilOpBack(int stencilFail, int depthFail, int pass) {
        throw KiltHelper.createMixinException(GlStateManagerInjection.class, "_stencilOpBack");
    }

    class StencilState {
        public final GlStateManager.BooleanState mode = new GlStateManager.BooleanState(GL32C.GL_STENCIL_TEST);

        public int frontFunc = GL32C.GL_ALWAYS;
        public int frontRef;
        public int frontReadMask = -1;

        public int backFunc = GL32C.GL_ALWAYS;
        public int backRef;
        public int backReadMask = -1;

        public int writeMask = -1;

        public int frontStencilFail = GL32C.GL_KEEP;
        public int frontDepthFail = GL32C.GL_KEEP;
        public int frontPass = GL32C.GL_KEEP;

        public int backStencilFail = GL32C.GL_KEEP;
        public int backDepthFail = GL32C.GL_KEEP;
        public int backPass = GL32C.GL_KEEP;
    }
}

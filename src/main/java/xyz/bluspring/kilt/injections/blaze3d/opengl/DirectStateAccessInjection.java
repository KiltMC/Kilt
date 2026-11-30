package xyz.bluspring.kilt.injections.blaze3d.opengl;

import xyz.bluspring.kilt.util.KiltHelper;

public interface DirectStateAccessInjection {
    default boolean kilt$getAndResetHasStencil() {
        throw KiltHelper.createMixinException(DirectStateAccessInjection.class, "kilt$getAndResetHasStencil");
    }

    default void kilt$setStencil(boolean stencil) {
        throw KiltHelper.createMixinException(DirectStateAccessInjection.class, "kilt$setStencil");
    }

    default void bindFrameBufferTextures(int fbo, int color0, int depth, int mipLevel, int bindSlot, boolean useStencil) {
        throw KiltHelper.createMixinException(DirectStateAccessInjection.class, "bindFrameBufferTextures");
    }
}

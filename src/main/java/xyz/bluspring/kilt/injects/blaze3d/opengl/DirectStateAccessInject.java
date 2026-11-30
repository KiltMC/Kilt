package xyz.bluspring.kilt.injects.blaze3d.opengl;

import java.util.concurrent.atomic.AtomicBoolean;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.opengl.DirectStateAccess;
import com.mojang.blaze3d.opengl.GlStateManager;
import org.lwjgl.opengl.ARBDirectStateAccess;
import org.lwjgl.opengl.GL33C;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.bluspring.kilt.injections.blaze3d.opengl.DirectStateAccessInjection;

@Mixin(DirectStateAccess.class)
public abstract class DirectStateAccessInject implements DirectStateAccessInjection {
    @Unique private final AtomicBoolean kilt$hasStencil = new AtomicBoolean(false);

    @Shadow abstract void bindFrameBufferTextures(int fbo, int color0, int depth, int mipLevel, int bindSlot);

    @Override
    public boolean kilt$getAndResetHasStencil() {
        return this.kilt$hasStencil.getAndSet(false);
    }

    @Override
    public void kilt$setStencil(boolean stencil) {
        this.kilt$hasStencil.set(stencil);
    }

    @Override
    public void bindFrameBufferTextures(int fbo, int color0, int depth, int mipLevel, int bindSlot, boolean useStencil) {
        try {
            this.kilt$hasStencil.set(useStencil);
            this.bindFrameBufferTextures(fbo, color0, depth, mipLevel, bindSlot);
        } finally {
            this.kilt$hasStencil.set(false);
        }
    }

    @Mixin(targets = "com.mojang.blaze3d.opengl.DirectStateAccess$Core")
    public abstract static class CoreInject implements DirectStateAccessInjection {
        @Definition(id = "bindSlot", local = @Local(type = int.class, name = "bindSlot", argsOnly = true))
        @Expression("bindSlot != 0")
        @Inject(method = "bindFrameBufferTextures", at = @At("MIXINEXTRAS:EXPRESSION"))
        private void kilt$attachStencilFramebuffer(int fbo, int color0, int depth, int mipLevel, int bindSlot, CallbackInfo ci) {
            if (this.kilt$getAndResetHasStencil()) {
                ARBDirectStateAccess.glNamedFramebufferTexture(fbo, GL33C.GL_STENCIL_ATTACHMENT, depth, mipLevel);
            } else {
                ARBDirectStateAccess.glNamedFramebufferTexture(fbo, GL33C.GL_STENCIL_ATTACHMENT, 0, 0);
            }
        }
    }

    @Mixin(targets = "com.mojang.blaze3d.opengl.DirectStateAccess$Emulated")
    public abstract static class EmulatedInject implements DirectStateAccessInjection {
        @Definition(id = "bindSlot", local = @Local(type = int.class, name = "bindSlot", argsOnly = true))
        @Expression("bindSlot != 0")
        @Inject(method = "bindFrameBufferTextures", at = @At("MIXINEXTRAS:EXPRESSION"))
        private void kilt$attachStencilFramebuffer(int fbo, int color0, int depth, int mipLevel, int bindSlot, CallbackInfo ci) {
            if (this.kilt$getAndResetHasStencil()) {
                // Kilt: Neo's 3553 constant refers to GL_TEXTURE_2D. no idea why they don't do that.
                GlStateManager._glFramebufferTexture2D(fbo, GL33C.GL_STENCIL_ATTACHMENT, GL33C.GL_TEXTURE_2D, depth, mipLevel);
            } else {
                GlStateManager._glFramebufferTexture2D(fbo, GL33C.GL_STENCIL_ATTACHMENT, GL33C.GL_TEXTURE_2D, 0, 0);
            }
        }
    }
}

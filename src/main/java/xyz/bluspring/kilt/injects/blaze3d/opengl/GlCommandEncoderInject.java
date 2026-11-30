package xyz.bluspring.kilt.injects.blaze3d.opengl;

import java.util.Collection;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.opengl.DirectStateAccess;
import com.mojang.blaze3d.opengl.GlConst;
import com.mojang.blaze3d.opengl.GlDevice;
import com.mojang.blaze3d.opengl.GlRenderPass;
import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.opengl.GlTexture;
import com.mojang.blaze3d.systems.CommandEncoderBackend;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.TextureFormat;
import org.lwjgl.opengl.GL33C;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.bluspring.kilt.injections.blaze3d.opengl.GlStateManagerInjection;
import xyz.bluspring.kilt.mixin.client.GlRenderPassAccessor;

@Mixin(targets = "com.mojang.blaze3d.opengl.GlCommandEncoder")
public abstract class GlCommandEncoderInject implements CommandEncoderBackend {
    @Shadow @Final private GlDevice device;
    @Shadow @Final private int drawFbo;

    @WrapOperation(method = "clearDepthTexture", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/opengl/DirectStateAccess;bindFrameBufferTextures(IIIII)V"))
    private void kilt$markStencilAspect(DirectStateAccess instance, int fbo, int color0, int depth, int mipLevel, int bindSlot, Operation<Void> original, @Local(argsOnly = true, name = "depthTexture") GpuTexture texture) {
        instance.kilt$setStencil(texture.getFormat().hasStencilAspect());
        original.call(instance, fbo, color0, depth, mipLevel, bindSlot);
    }

    @Override
    public void clearStencilTexture(GpuTexture texture, int value) {
        this.device.directStateAccess().bindFrameBufferTextures(this.drawFbo, 0, ((GlTexture) texture).glId(), 0, GlConst.GL_FRAMEBUFFER, true);
        GL33C.glDrawBuffer(GlConst.GL_NONE);
        GL33C.glClearStencil(value);
        GlStateManager._depthMask(true);
        GlStateManager._clear(GL33C.GL_STENCIL_BUFFER_BIT);
        GL33C.glDrawBuffer(GlConst.GL_COLOR_ATTACHMENT0);
        GlStateManager._glBindFramebuffer(GlConst.GL_FRAMEBUFFER, 0);
    }

    @Inject(method = "copyTextureToTexture", at = @At("HEAD"))
    private void kilt$validateDepthAndColorAspects(GpuTexture source, GpuTexture destination, int mipLevel, int destX, int destY, int sourceX, int sourceY, int width, int height, CallbackInfo ci) {
        TextureFormat sourceFormat = source.getFormat();
        TextureFormat destFormat = destination.getFormat();

        if (sourceFormat.hasDepthAspect() || sourceFormat.hasStencilAspect())
            if (sourceFormat != destFormat)
                throw new IllegalArgumentException("When copying depth or stencil data, the source and destination texture formats must be identical. Source: " + sourceFormat + ", Destination: " + destFormat);

        if (sourceFormat.hasColorAspect() != destFormat.hasColorAspect())
            throw new IllegalArgumentException("Source and destination texture formats must have consistent color aspects. Source: " + sourceFormat + ", Destination: " + destFormat);
    }

    @WrapOperation(method = "copyTextureToTexture", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/opengl/DirectStateAccess;bindFrameBufferTextures(IIIII)V"))
    private void kilt$wrapSetStencil(DirectStateAccess instance, int fbo, int color0, int depth, int mipLevel, int bindSlot, Operation<Void> original, @Local(name = "source", argsOnly = true) GpuTexture source) {
        instance.kilt$setStencil(source.getFormat().hasStencilAspect());
        original.call(instance, fbo, color0, depth, mipLevel, bindSlot);
    }

    @WrapOperation(method = "copyTextureToTexture", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/opengl/DirectStateAccess;blitFrameBuffers(IIIIIIIIIIII)V"))
    private void kilt$handleBufferMasks(DirectStateAccess instance, int sourceId, int dest, int srcX0, int srcY0, int srcX1, int srcY1, int dstX0, int dstY0, int dstX1, int dstY1, int mask, int filter, Operation<Void> original, @Local(name = "source", argsOnly = true) GpuTexture source) {
        if (source.getFormat().hasColorAspect())
            mask |= GlConst.GL_COLOR_BUFFER_BIT;

        if (source.getFormat().hasDepthAspect())
            mask |= GlConst.GL_DEPTH_BUFFER_BIT;

        if (source.getFormat().hasStencilAspect())
            mask |= GL33C.GL_STENCIL_BUFFER_BIT;

        original.call(instance, sourceId, dest, srcX0, srcY0, srcX1, srcY1, dstX0, dstY0, dstX1, dstY1, mask, filter);
    }

    @Inject(method = "trySetup", at = @At("TAIL"))
    private void kilt$handleStencilTests(GlRenderPass renderPass, Collection<String> dynamicUniforms, CallbackInfoReturnable<Boolean> cir) {
        var stencilTestOpt = ((GlRenderPassAccessor) renderPass).kilt$getPipeline().info().getStencilTest();

        if (stencilTestOpt.isPresent()) {
            var stencilTest = stencilTestOpt.get();
            GlStateManagerInjection._enableStencilTest();
        }
    }
}

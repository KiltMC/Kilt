package xyz.bluspring.kilt.injects.blaze3d.opengl;

import java.util.concurrent.atomic.AtomicBoolean;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.opengl.DirectStateAccess;
import com.mojang.blaze3d.opengl.GlTextureView;
import com.mojang.blaze3d.textures.GpuTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GlTextureView.class)
public abstract class GlTextureViewInject {
    @Shadow protected abstract int createFbo(DirectStateAccess dsa, int depthid);

    @Unique private final AtomicBoolean kilt$useStencil = new AtomicBoolean(false);

    @WrapMethod(method = "getFbo")
    private int kilt$wrapUseStencil(DirectStateAccess dsa, GpuTexture depth, Operation<Integer> original) {
        try {
            kilt$useStencil.set(depth != null && depth.getFormat().hasStencilAspect());
            return original.call(dsa, depth);
        } finally {
            kilt$useStencil.set(false);
        }
    }

    @WrapOperation(method = "createFbo", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/opengl/DirectStateAccess;bindFrameBufferTextures(IIIII)V"))
    private void kilt$setFrameBufferStencil(DirectStateAccess instance, int fbo, int color0, int depth, int mipLevel, int bindSlot, Operation<Void> original) {
        instance.kilt$setStencil(this.kilt$useStencil.get());
        original.call(instance, fbo, color0, depth, mipLevel, bindSlot);
    }

    @Unique
    private int createFbo(DirectStateAccess dsa, int depthid, boolean useStencil) {
        try {
            this.kilt$useStencil.set(useStencil);
            return this.createFbo(dsa, depthid);
        } finally {
            this.kilt$useStencil.set(false);
        }
    }
}

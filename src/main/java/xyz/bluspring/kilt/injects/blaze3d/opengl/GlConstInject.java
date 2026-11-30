package xyz.bluspring.kilt.injects.blaze3d.opengl;

import com.mojang.blaze3d.opengl.GlConst;
import com.mojang.blaze3d.textures.TextureFormat;
import net.neoforged.neoforge.client.stencil.StencilOperation;
import org.lwjgl.opengl.GL33C;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.bluspring.kilt.helpers.mixin.CreateStatic;

@Mixin(GlConst.class)
public abstract class GlConstInject {
    @Inject(method = "toGlInternalId", at = @At("HEAD"), cancellable = true)
    private static void kilt$tryHandleGlInternalDepthStencil(TextureFormat textureFormat, CallbackInfoReturnable<Integer> cir) {
        if (textureFormat == TextureFormat.DEPTH24_STENCIL8)
            cir.setReturnValue(GL33C.GL_DEPTH24_STENCIL8);
        else if (textureFormat == TextureFormat.DEPTH32_STENCIL8)
            cir.setReturnValue(GL33C.GL_DEPTH32F_STENCIL8);
    }

    @Inject(method = "toGlExternalId", at = @At("HEAD"), cancellable = true)
    private static void kilt$tryHandleGlExternalDepthStencil(TextureFormat textureFormat, CallbackInfoReturnable<Integer> cir) {
        if (textureFormat == TextureFormat.DEPTH24_STENCIL8)
            cir.setReturnValue(GL33C.GL_DEPTH_STENCIL);
        else if (textureFormat == TextureFormat.DEPTH32_STENCIL8)
            cir.setReturnValue(GL33C.GL_DEPTH_STENCIL);
    }

    @Inject(method = "toGlType", at = @At("HEAD"), cancellable = true)
    private static void kilt$tryHandleGlDepthStencilType(TextureFormat textureFormat, CallbackInfoReturnable<Integer> cir) {
        if (textureFormat == TextureFormat.DEPTH24_STENCIL8)
            cir.setReturnValue(GL33C.GL_UNSIGNED_INT_24_8);
        else if (textureFormat == TextureFormat.DEPTH32_STENCIL8)
            cir.setReturnValue(GL33C.GL_FLOAT_32_UNSIGNED_INT_24_8_REV);
    }

    @CreateStatic
    private static int toGl(StencilOperation op) {
        return switch (op) {
            case KEEP -> GL33C.GL_KEEP;
            case ZERO -> GL33C.GL_ZERO;
            case REPLACE -> GL33C.GL_REPLACE;
            case INCR -> GL33C.GL_INCR;
            case DECR -> GL33C.GL_DECR;
            case INVERT -> GL33C.GL_INVERT;
            case INCR_WRAP -> GL33C.GL_INCR_WRAP;
            case DECR_WRAP -> GL33C.GL_DECR_WRAP;
        };
    }
}

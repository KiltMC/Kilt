package xyz.bluspring.kilt.injects.blaze3d.platform;

import java.nio.file.Path;
import java.util.function.IntUnaryOperator;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.TextureFormat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TextureUtil.class)
public abstract class TextureUtilInject {
    @Inject(method = "writeAsPNG", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;assertOnRenderThread()V", shift = At.Shift.AFTER))
    private static void kilt$avoidExportingDepthStencilFormats(Path dir, String prefix, GpuTexture texture, int maxMipLevel, IntUnaryOperator pixelModifier, CallbackInfo ci) {
        if (texture.getFormat() == TextureFormat.DEPTH24_STENCIL8 || texture.getFormat() == TextureFormat.DEPTH32_STENCIL8)
            throw new IllegalArgumentException("Textures with packed depth/stencil formats cannot be exported");
    }

    @Definition(id = "offset", local = @Local(type = int.class, name = "offset"))
    @Expression("offset = 0")
    @ModifyExpressionValue(method = "lambda$writeAsPNG$1", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/textures/GpuTexture;getFormat()Lcom/mojang/blaze3d/textures/TextureFormat;"), slice = @Slice(
        from = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/buffers/GpuBuffer$MappedView;data()Ljava/nio/ByteBuffer;"),
        to = @At("MIXINEXTRAS:EXPRESSION")
    ))
    private static TextureFormat kilt$tryHandleDepthStencilFormats(TextureFormat original) {
        if (original == TextureFormat.DEPTH24_STENCIL8 || original == TextureFormat.DEPTH32_STENCIL8)
            return TextureFormat.DEPTH32;

        return original;
    }

    @Definition(id = "offset", local = @Local(type = int.class, name = "offset"))
    @Expression("offset = 0")
    @ModifyVariable(method = "lambda$writeAsPNG$1", at = @At("MIXINEXTRAS:EXPRESSION"), name = "decodeTexel")
    private static IntUnaryOperator kilt$tryWriteOperatorForDepthStencilFormats(IntUnaryOperator decodeTexel, @Local(argsOnly = true, name = "texture") GpuTexture texture) {
        if (texture.getFormat() == TextureFormat.DEPTH24_STENCIL8 || texture.getFormat() == TextureFormat.DEPTH32_STENCIL8)
            return _ -> -1;

        return decodeTexel;
    }
}

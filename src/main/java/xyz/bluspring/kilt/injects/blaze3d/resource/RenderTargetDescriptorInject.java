package xyz.bluspring.kilt.injects.blaze3d.resource;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.resource.RenderTargetDescriptor;
import com.mojang.blaze3d.systems.RenderSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.bluspring.kilt.helpers.ClientRecordMixinRefMaps;
import xyz.bluspring.kilt.helpers.mixin.CreateInitializer;
import xyz.bluspring.kilt.injections.blaze3d.resource.RenderTargetDescriptorInjection;

@Mixin(RenderTargetDescriptor.class)
public abstract class RenderTargetDescriptorInject implements RenderTargetDescriptorInjection {
    public RenderTargetDescriptorInject(int width, int height, boolean useDepth, int clearColor) {}

    @CreateInitializer
    public RenderTargetDescriptorInject(int width, int height, boolean useDepth, int clearColor, boolean useStencil) {
        this(width, height, useDepth, clearColor);
        ClientRecordMixinRefMaps.EXTENDED_RENDER_TARGET_DESCRIPTOR.put((RenderTargetDescriptor) (Object) this, new ClientRecordMixinRefMaps.ExtendedRenderTargetDescriptor(useStencil));
    }

    @Override
    public boolean useStencil() {
        var extended = ClientRecordMixinRefMaps.EXTENDED_RENDER_TARGET_DESCRIPTOR.get(this);
        if (extended != null)
            return extended.useStencil();

        return false;
    }

    @ModifyReturnValue(method = "allocate()Lcom/mojang/blaze3d/pipeline/RenderTarget;", at = @At("RETURN"))
    private RenderTarget kilt$attachStencilToTextureTarget(RenderTarget original) {
        original.kilt$setStencil(this.useStencil());
        return original;
    }

    @Inject(method = "prepare(Lcom/mojang/blaze3d/pipeline/RenderTarget;)V", at = @At("TAIL"))
    private void kilt$clearStencilTexture(RenderTarget resource, CallbackInfo ci) {
        if (this.useStencil()) {
            RenderSystem.getDevice().createCommandEncoder().clearStencilTexture(resource.getDepthTexture(), 0);
        }
    }

    @Definition(id = "useDepth", field = "Lcom/mojang/blaze3d/resource/RenderTargetDescriptor;useDepth:Z")
    @Definition(id = "descriptor", local = @Local(type = RenderTargetDescriptor.class, name = "descriptor"))
    @Expression("this.useDepth == descriptor.useDepth")
    @ModifyExpressionValue(method = "canUsePhysicalResource", at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean kilt$checkUsesStencil(boolean original, @Local(name = "descriptor") RenderTargetDescriptor descriptor) {
        return original && this.useStencil() == descriptor.useStencil();
    }
}

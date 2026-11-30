package xyz.bluspring.kilt.injects.blaze3d.opengl;

import com.mojang.blaze3d.opengl.GlRenderPass;
import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPassBackend;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import xyz.bluspring.kilt.injections.blaze3d.systems.RenderSystemInjection;

@Mixin(GlRenderPass.class)
public abstract class GlRenderPassInject implements RenderPassBackend {
    @ModifyVariable(method = "setPipeline", at = @At("HEAD"), argsOnly = true, name = "pipeline")
    private RenderPipeline kilt$applyPipelineModifiers(RenderPipeline pipeline) {
        return RenderSystemInjection.applyPipelineModifiers(pipeline);
    }

    @Override
    public void setViewport(int x, int y, int width, int height) {
        GlStateManager._viewport(x, y, width, height);
    }
}

package xyz.bluspring.kilt.injects.blaze3d.opengl;

import com.mojang.blaze3d.opengl.GlFence;
import org.lwjgl.opengl.GL33C;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(GlFence.class)
public abstract class GlFenceInject {
    @ModifyArg(method = "awaitCompletion", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/opengl/GlStateManager;_glClientWaitSync(JIJ)I"), index = 1)
    private int kilt$ensureCommandsFlushed(int flags) {
        return flags | GL33C.GL_SYNC_FLUSH_COMMANDS_BIT; // Kilt: is this really needed?
    }
}

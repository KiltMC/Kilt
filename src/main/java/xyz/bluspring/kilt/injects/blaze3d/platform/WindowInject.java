package xyz.bluspring.kilt.injects.blaze3d.platform;

import com.mojang.blaze3d.platform.Window;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Window.class)
public abstract class WindowInject {
    // Kilt: nope, we do not do ELS.
}

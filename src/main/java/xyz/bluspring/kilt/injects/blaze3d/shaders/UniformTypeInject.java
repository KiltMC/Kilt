package xyz.bluspring.kilt.injects.blaze3d.shaders;

import com.mojang.blaze3d.shaders.UniformType;
import net.neoforged.neoforge.internal.NonExhaustiveEnum;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@NonExhaustiveEnum(reason = "Further uniform types such as SSBO and StorageTexelBuffer may be added")
@Mixin(UniformType.class)
public enum UniformTypeInject {
    ;

    @Shadow
    UniformTypeInject(String name) {}
}

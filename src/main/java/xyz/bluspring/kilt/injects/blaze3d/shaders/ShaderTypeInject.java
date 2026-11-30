package xyz.bluspring.kilt.injects.blaze3d.shaders;

import com.mojang.blaze3d.shaders.ShaderType;
import net.neoforged.neoforge.internal.NonExhaustiveEnum;
import org.spongepowered.asm.mixin.Mixin;

@NonExhaustiveEnum(reason = "Further shader types such as Compute, Task, and Mesh may be added")
@Mixin(ShaderType.class)
public enum ShaderTypeInject {
    ;
}

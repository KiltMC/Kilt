package xyz.bluspring.kilt.injects.blaze3d.platform;

import com.mojang.blaze3d.platform.SourceFactor;
import net.neoforged.neoforge.internal.NonExhaustiveEnum;
import org.spongepowered.asm.mixin.Mixin;

@NonExhaustiveEnum(reason = "Further source factors may be added")
@Mixin(SourceFactor.class)
public enum SourceFactorInject {
    ;
}

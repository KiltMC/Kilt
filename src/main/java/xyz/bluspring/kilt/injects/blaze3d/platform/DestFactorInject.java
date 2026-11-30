package xyz.bluspring.kilt.injects.blaze3d.platform;

import com.mojang.blaze3d.platform.DestFactor;
import net.neoforged.neoforge.internal.NonExhaustiveEnum;
import org.spongepowered.asm.mixin.Mixin;

@NonExhaustiveEnum(reason = "Further dest factors may be added")
@Mixin(DestFactor.class)
public enum DestFactorInject {
    ;
}

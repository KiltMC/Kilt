package xyz.bluspring.kilt.injections.blaze3d.resource;

import com.mojang.blaze3d.resource.RenderTargetDescriptor;
import xyz.bluspring.kilt.helpers.ClientRecordMixinRefMaps;
import xyz.bluspring.kilt.util.KiltHelper;

public interface RenderTargetDescriptorInjection {
    default boolean useStencil() {
        throw KiltHelper.createMixinException(RenderTargetDescriptorInjection.class, "useStencil");
    }

    static RenderTargetDescriptor create(int width, int height, boolean useDepth, int clearColor, boolean useStencil) {
        var descriptor = new RenderTargetDescriptor(width, height, useDepth, clearColor);
        ClientRecordMixinRefMaps.EXTENDED_RENDER_TARGET_DESCRIPTOR.put(descriptor, new ClientRecordMixinRefMaps.ExtendedRenderTargetDescriptor(useStencil));
        return descriptor;
    }
}

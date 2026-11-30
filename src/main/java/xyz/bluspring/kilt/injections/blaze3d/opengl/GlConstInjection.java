package xyz.bluspring.kilt.injections.blaze3d.opengl;

import com.mojang.blaze3d.opengl.GlConst;
import net.neoforged.neoforge.client.stencil.StencilOperation;
import xyz.bluspring.kilt.helpers.FabricImplemented;
import xyz.bluspring.kilt.util.KiltHelper;

@FabricImplemented(GlConst.class)
public interface GlConstInjection {
    static int toGl(StencilOperation op) {
        throw KiltHelper.createMixinException(GlConstInjection.class, "toGl");
    }
}

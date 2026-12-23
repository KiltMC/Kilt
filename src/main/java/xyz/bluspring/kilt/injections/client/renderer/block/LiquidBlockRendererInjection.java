package xyz.bluspring.kilt.injections.client.renderer.block;

import xyz.bluspring.kilt.helpers.FabricImplemented;
import xyz.bluspring.kilt.util.KiltHelper;

import net.minecraft.client.renderer.block.LiquidBlockRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;

@FabricImplemented(LiquidBlockRenderer.class)
public interface LiquidBlockRendererInjection {
    static boolean shouldRenderFace(BlockAndTintGetter level, BlockPos pos, FluidState fluidState, BlockState selfState, Direction direction, BlockState otherState) {
        throw KiltHelper.createMixinException(LiquidBlockRendererInjection.class, "shouldRenderFace");
    }
}

package xyz.bluspring.kilt.injections.world.level.block;

import xyz.bluspring.kilt.helpers.FabricImplemented;
import xyz.bluspring.kilt.util.KiltHelper;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

@FabricImplemented(FenceGateBlock.class)
public interface FenceGateBlockInjection {
    static FenceGateBlock kilt$create(BlockBehaviour.Properties properties, SoundEvent openSound, SoundEvent closeSound) {
        throw KiltHelper.createMixinException(FenceGateBlockInjection.class, "create");
    }
}

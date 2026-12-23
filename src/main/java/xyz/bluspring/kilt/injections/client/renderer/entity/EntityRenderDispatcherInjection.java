package xyz.bluspring.kilt.injections.client.renderer.entity;

import java.util.Map;

import xyz.bluspring.kilt.util.KiltHelper;

import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.world.entity.player.Player;

public interface EntityRenderDispatcherInjection {
    default Map<PlayerSkin.Model, EntityRenderer<? extends Player>> getSkinMap() {
        throw KiltHelper.createMixinException(EntityRenderDispatcherInjection.class, "getSkinMap");
    }
}

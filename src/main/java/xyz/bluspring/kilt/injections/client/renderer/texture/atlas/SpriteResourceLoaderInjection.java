package xyz.bluspring.kilt.injections.client.renderer.texture.atlas;

import net.neoforged.neoforge.client.textures.SpriteContentsConstructor;
import xyz.bluspring.kilt.util.KiltHelper;

import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;

public interface SpriteResourceLoaderInjection {
    default SpriteContents loadSprite(ResourceLocation id, Resource resource, SpriteContentsConstructor constructor) {
        throw KiltHelper.createMixinException(SpriteResourceLoaderInjection.class, "loadSprite");
    }
}

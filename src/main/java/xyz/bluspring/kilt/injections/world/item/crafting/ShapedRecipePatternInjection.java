package xyz.bluspring.kilt.injections.world.item.crafting;

import xyz.bluspring.kilt.helpers.FabricImplemented;
import xyz.bluspring.kilt.helpers.ShapedRecipePatternStorage;
import xyz.bluspring.kilt.util.KiltHelper;

import net.minecraft.world.item.crafting.ShapedRecipePattern;

@FabricImplemented(ShapedRecipePattern.class)
public interface ShapedRecipePatternInjection {
    static int getMaxWidth() {
        return ShapedRecipePatternStorage.getMaxWidth();
    }

    static int getMaxHeight() {
        return ShapedRecipePatternStorage.getMaxHeight();
    }

    static void setCraftingSize(int width, int height) {
        throw KiltHelper.createMixinException(ShapedRecipePatternInjection.class, "setCraftingSize");
    }
}

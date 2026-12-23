package xyz.bluspring.kilt.injections.data.recipes;

import java.util.concurrent.CompletableFuture;

import net.neoforged.neoforge.common.conditions.ICondition;
import org.jetbrains.annotations.Nullable;
import xyz.bluspring.kilt.processor.FabricInjectedInterface;
import xyz.bluspring.kilt.util.KiltHelper;

import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.recipes.RecipeProvider;

@FabricInjectedInterface(RecipeProvider.class)
public interface RecipeProviderInjection {
    @Nullable
    default CompletableFuture<?> buildAdvancement(CachedOutput output, HolderLookup.Provider provider, AdvancementHolder holder, ICondition... conditions) {
        throw KiltHelper.createMixinException(RecipeProviderInjection.class, "buildAdvancement");
    }
}

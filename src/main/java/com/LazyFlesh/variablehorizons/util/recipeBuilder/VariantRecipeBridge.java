package com.LazyFlesh.variablehorizons.util.recipeBuilder;

import com.LazyFlesh.variablehorizons.variants.VariantNames;

import gregtech.api.interfaces.IRecipeMap;
import gregtech.api.util.GTRecipeBuilder;
import gregtech.crossmod.variablehorizons.VariantRecipeHookInterface;

public final class VariantRecipeBridge implements VariantRecipeHookInterface {

    @Override
    public boolean isActive(String variantId) {
        return VariantNames.activeContains(variantId);
    }

    @Override
    public void define(String recipeId, GTRecipeBuilder snapshot, IRecipeMap[] maps) {
        RecipeModifiers.defineBase(recipeId, () -> RecipeDraft.fromBuilder(snapshot, maps));
    }
}

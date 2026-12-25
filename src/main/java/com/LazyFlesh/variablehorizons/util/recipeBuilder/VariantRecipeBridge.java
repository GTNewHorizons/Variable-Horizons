package com.LazyFlesh.variablehorizons.util.recipeBuilder;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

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

    @Override
    public void defineAssline(String recipeId, ItemStack researchItem, long totalComputationRequired,
        long computationRequiredPerSec, int researchEUt, int researchAmperage, Object[] inputs,
        FluidStack[] fluidInputs, ItemStack output, int assDuration, int assEUt) {
        RecipeModifiers.defineBase(
            recipeId,
            () -> AsslineDraft.fromSnapshot(
                researchItem,
                totalComputationRequired,
                computationRequiredPerSec,
                researchEUt,
                researchAmperage,
                inputs,
                fluidInputs,
                output,
                assDuration,
                assEUt));
    }
}

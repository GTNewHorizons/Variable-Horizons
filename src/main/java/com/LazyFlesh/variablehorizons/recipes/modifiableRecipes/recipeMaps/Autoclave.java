package com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.recipeMaps;

import static com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.RecipeLoader.circuitCostMultiplier;
import static com.LazyFlesh.variablehorizons.variants.VariantNames.ALTERED_PRICING;
import static gregtech.api.recipe.RecipeMaps.autoclaveRecipes;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;

import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipeDraft;
import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipeModifiers;
import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipePhase;
import com.LazyFlesh.variablehorizons.variants.VariantNames;

import gregtech.api.enums.ItemList;
import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.enums.TierEU;
import gregtech.api.util.GTOreDictUnificator;

public class Autoclave implements Runnable {

    @Override
    public void run() {

        RecipeModifiers.defineBase(
            "autoclave/realized_quantum_mainframe_rack",
            () -> RecipeDraft.of(autoclaveRecipes)
                .requireVariants(ALTERED_PRICING)
                .itemInputs(ItemList.LostQuantumCircuitRack.get(1))
                .fluidInputs(Materials.ExcitedDTSC.getFluid(1000))
                .itemOutputs(ItemList.RealizedQuantumCircuitRack.get(1))
                .duration(1 * SECONDS)
                .eut(TierEU.RECIPE_UMV));

        RecipeModifiers.modify(
            "autoclave/realized_quantum_mainframe_rack",
            ALTERED_PRICING,
            RecipePhase.SCALE,
            d -> d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.LostQuantumCircuitRack.get(1)));

        if (VariantNames.activeContains(VariantNames.GARDEN_OF_GRIND.id)) {
            RecipeModifiers.modify(
                "autoclave/asbestos",
                VariantNames.GARDEN_OF_GRIND,
                RecipePhase.SUBSTITUTE,
                d -> d.itemIn()
                    .replace(
                        GTOreDictUnificator.get(OrePrefixes.dust, Materials.Olivine, 15),
                        GTOreDictUnificator.get(OrePrefixes.gem, Materials.Olivine, 15)));
        }
    }

}

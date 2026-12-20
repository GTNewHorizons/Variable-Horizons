package com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.recipeMaps;

import static com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.RecipeLoader.circuitCostMultiplier;
import static gregtech.api.enums.Mods.OpenComputers;
import static gregtech.api.enums.Mods.SuperSolarPanels;

import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipeModifiers;
import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipePhase;
import com.LazyFlesh.variablehorizons.variants.VariantNames;

import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;

public class EIC implements Runnable {

    private static final OrePrefixes[] MHDCSM_PARTS = new OrePrefixes[] { OrePrefixes.frameGt, OrePrefixes.nugget,
        OrePrefixes.ingot, OrePrefixes.plate, OrePrefixes.plateDense, OrePrefixes.stick, OrePrefixes.round,
        OrePrefixes.bolt, OrePrefixes.screw, OrePrefixes.ring, OrePrefixes.foil, OrePrefixes.itemCasing,
        OrePrefixes.gearGtSmall, OrePrefixes.rotor, OrePrefixes.stickLong, OrePrefixes.springSmall, OrePrefixes.spring,
        OrePrefixes.gearGt, OrePrefixes.wireFine, OrePrefixes.block };

    @Override
    public void run() {
        if (SuperSolarPanels.isModLoaded() && OpenComputers.isModLoaded()) {
            for (OrePrefixes part : MHDCSM_PARTS) {
                RecipeModifiers
                    .modify("EIC/mhdcsm_" + part.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                        d.scaleAllInputsExcept(
                            Math.max(1, circuitCostMultiplier),
                            new Object[] { OrePrefixes.circuit.get(Materials.UHV), 1 });
                        d.scaleAllOutputs(Math.max(1, circuitCostMultiplier));
                    });
            }
        }
    }
}

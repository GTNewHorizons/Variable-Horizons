package com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.recipeMaps;

import static com.LazyFlesh.variablehorizons.variants.VariantNames.SKYBLOCK;
import static gregtech.api.enums.Mods.AppliedEnergistics2;
import static gregtech.api.recipe.RecipeMaps.multiblockRockBreakerRecipes;
import static gregtech.api.util.GTModHandler.getModItem;
import static gregtech.api.util.GTRecipeBuilder.TICKS;

import net.minecraft.init.Blocks;

import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipeDraft;
import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipeModifiers;
import com.LazyFlesh.variablehorizons.variants.VariantNames;

import gregtech.api.enums.Materials;
import gregtech.api.enums.Mods;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.enums.TierEU;
import gregtech.api.util.GTOreDictUnificator;
import gregtech.api.util.GTUtility;
import gregtech.common.tileentities.machines.basic.MTERockBreaker;

public class RockBreaker implements Runnable {

    @Override
    public void run() {
        skyblockRecipes();
    }

    private static void skyblockRecipes() {
        if (Mods.AppliedEnergistics2.isModLoaded() && VariantNames.activeContains(SKYBLOCK.id)) {
            RecipeModifiers.defineBase(
                "rockbreaker/skyblock/skystone",
                () -> RecipeDraft.of(multiblockRockBreakerRecipes)
                    .requireVariants(SKYBLOCK)
                    .itemInputs(
                        GTOreDictUnificator.get(OrePrefixes.dust, Materials.CertusQuartz, 1L),
                        GTUtility.getIntegratedCircuit(6))
                    .itemOutputs(getModItem(AppliedEnergistics2.ID, "tile.BlockSkyStone", 1L))
                    .duration(16 * TICKS)
                    .eut(TierEU.RECIPE_LV));

            MTERockBreaker.addRockBreakerRecipe(
                b -> b.sideBlocks(Blocks.water)
                    .anywhereBlocks(Blocks.lava)
                    .inputItem(GTOreDictUnificator.get(OrePrefixes.dust, Materials.CertusQuartz, 1L), true)
                    .circuit(6)
                    .outputItem(getModItem(AppliedEnergistics2.ID, "tile.BlockSkyStone", 1L))
                    .duration(16 * TICKS));
        }
    }
}

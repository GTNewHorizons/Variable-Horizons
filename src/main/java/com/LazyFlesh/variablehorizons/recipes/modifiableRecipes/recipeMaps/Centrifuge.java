package com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.recipeMaps;

import static com.LazyFlesh.variablehorizons.variants.VariantNames.SKYBLOCK;
import static gregtech.api.recipe.RecipeMaps.centrifugeRecipes;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;
import static gregtech.api.util.GTRecipeBuilder.TICKS;
import static gregtech.api.util.GTRecipeBuilder.WILDCARD;

import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;

import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipeDraft;
import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipeModifiers;

import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.enums.TierEU;
import gregtech.api.util.GTOreDictUnificator;
import gregtech.api.util.GTUtility;

public class Centrifuge implements Runnable {

    @Override
    public void run() {
        skyblockRecipes();
    }

    private static void skyblockRecipes() {
        // custom ore generation recipes
        RecipeModifiers.defineBase(
            "centrifuge/skyblock/gravel_lv",
            () -> RecipeDraft.of(centrifugeRecipes)
                .requireVariants(SKYBLOCK)
                .itemInputs(new ItemStack(Blocks.gravel, 1, WILDCARD), GTUtility.getIntegratedCircuit(1))
                .itemOutputs(
                    GTOreDictUnificator.get(OrePrefixes.crushed, Materials.YellowLimonite, 1),
                    GTOreDictUnificator.get(OrePrefixes.crushed, Materials.Tetrahedrite, 1),
                    GTOreDictUnificator.get(OrePrefixes.dustImpure, Materials.CassiteriteSand, 1),
                    GTOreDictUnificator.get(OrePrefixes.crushed, Materials.Redstone, 1),
                    GTOreDictUnificator.get(OrePrefixes.crushed, Materials.Zinc, 1),
                    GTOreDictUnificator.get(OrePrefixes.dustImpure, Materials.Silver, 1))
                .outputChances(50_00, 40_00, 25_00, 15_00, 10_00, 5_00)
                .duration(1 * SECONDS)
                .eut(TierEU.RECIPE_LV));

        RecipeModifiers.defineBase(
            "centrifuge/skyblock/gravel_mv",
            () -> RecipeDraft.of(centrifugeRecipes)
                .requireVariants(SKYBLOCK)
                .itemInputs(new ItemStack(Blocks.gravel, 1, WILDCARD), GTUtility.getIntegratedCircuit(2))
                .itemOutputs(
                    GTOreDictUnificator.get(OrePrefixes.crushed, Materials.Magnetite, 1),
                    GTOreDictUnificator.get(OrePrefixes.crushed, Materials.Chalcopyrite, 1),
                    GTOreDictUnificator.get(OrePrefixes.dustImpure, Materials.Galena, 1),
                    GTOreDictUnificator.get(OrePrefixes.crushed, Materials.Coal, 1),
                    GTOreDictUnificator.get(OrePrefixes.crushed, Materials.Diamond, 1),
                    GTOreDictUnificator.get(OrePrefixes.dustImpure, Materials.VanadiumMagnetite, 1))
                .outputChances(50_00, 40_00, 25_00, 20_00, 10_00, 10_00)
                .duration(1 * SECONDS)
                .eut(TierEU.RECIPE_MV / 2));

        RecipeModifiers.defineBase(
            "centrifuge/skyblock/gravel_hv",
            () -> RecipeDraft.of(centrifugeRecipes)
                .requireVariants(SKYBLOCK)
                .itemInputs(new ItemStack(Blocks.gravel, 1, WILDCARD), GTUtility.getIntegratedCircuit(3))
                .itemOutputs(
                    GTOreDictUnificator.get(OrePrefixes.crushed, Materials.Aluminium, 1),
                    GTOreDictUnificator.get(OrePrefixes.crushed, Materials.Galena, 1),
                    GTOreDictUnificator.get(OrePrefixes.crushed, Materials.Sphalerite, 1),
                    GTOreDictUnificator.get(OrePrefixes.crushed, Materials.Bauxite, 1),
                    GTOreDictUnificator.get(OrePrefixes.crushed, Materials.Ilmenite, 1),
                    GTOreDictUnificator.get(OrePrefixes.dustImpure, Materials.Neodymium, 1))
                .outputChances(50_00, 40_00, 25_00, 25_00, 5_00, 5_00)
                .duration(50 * TICKS)
                .eut(TierEU.RECIPE_HV));

        RecipeModifiers.defineBase(
            "centrifuge/skyblock/sand_lv",
            () -> RecipeDraft.of(centrifugeRecipes)
                .requireVariants(SKYBLOCK)
                .itemInputs(new ItemStack(Blocks.sand, 1, WILDCARD), GTUtility.getIntegratedCircuit(1))
                .itemOutputs(
                    GTOreDictUnificator.get(OrePrefixes.dustImpure, Materials.CassiteriteSand, 1),
                    GTOreDictUnificator.get(OrePrefixes.dust, Materials.Sulfur, 1),
                    GTOreDictUnificator.get(OrePrefixes.dust, Materials.GarnetSand, 1),
                    GTOreDictUnificator.get(OrePrefixes.dust, Materials.Silver, 1),
                    GTOreDictUnificator.get(OrePrefixes.dust, Materials.GraniticMineralSand, 1),
                    GTOreDictUnificator.get(OrePrefixes.dust, Materials.BasalticMineralSand, 1))
                .outputChances(50_00, 40_00, 25_00, 15_00, 10_00, 10_00)
                .duration(1 * SECONDS)
                .eut(TierEU.RECIPE_LV));

        RecipeModifiers.defineBase(
            "centrifuge/skyblock/sand_mv",
            () -> RecipeDraft.of(centrifugeRecipes)
                .requireVariants(SKYBLOCK)
                .itemInputs(new ItemStack(Blocks.sand, 1, WILDCARD), GTUtility.getIntegratedCircuit(2))
                .itemOutputs(
                    GTOreDictUnificator.get(OrePrefixes.dust, Materials.CertusQuartz, 1),
                    GTOreDictUnificator.get(OrePrefixes.dust, Materials.Spessartine, 1),
                    GTOreDictUnificator.get(OrePrefixes.dust, Materials.Electrotine, 1),
                    GTOreDictUnificator.get(OrePrefixes.dust, Materials.Graphite, 1),
                    GTOreDictUnificator.get(OrePrefixes.dustImpure, Materials.Asbestos, 1),
                    GTOreDictUnificator.get(OrePrefixes.dustImpure, Materials.Mica, 1))
                .outputChances(50_00, 30_00, 25_00, 25_00, 5_00, 5_00)
                .duration(1 * SECONDS)
                .eut(TierEU.RECIPE_MV));
    }

}

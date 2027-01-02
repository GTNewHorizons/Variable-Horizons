package com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.recipeMaps;

import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipeModifiers;
import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipePhase;
import com.LazyFlesh.variablehorizons.variants.VariantNames;

import tectech.thing.CustomItemList;

public class BEC implements Runnable {

    private static final CustomItemList[] EOH_COMPRESSION = { CustomItemList.SpacetimeCompressionFieldGeneratorTier0,
        CustomItemList.SpacetimeCompressionFieldGeneratorTier1, CustomItemList.SpacetimeCompressionFieldGeneratorTier2,
        CustomItemList.SpacetimeCompressionFieldGeneratorTier3, CustomItemList.SpacetimeCompressionFieldGeneratorTier4,
        CustomItemList.SpacetimeCompressionFieldGeneratorTier5, CustomItemList.SpacetimeCompressionFieldGeneratorTier6,
        CustomItemList.SpacetimeCompressionFieldGeneratorTier7,
        CustomItemList.SpacetimeCompressionFieldGeneratorTier8 };
    private static final CustomItemList[] EOH_DILATION = { CustomItemList.TimeAccelerationFieldGeneratorTier0,
        CustomItemList.TimeAccelerationFieldGeneratorTier1, CustomItemList.TimeAccelerationFieldGeneratorTier2,
        CustomItemList.TimeAccelerationFieldGeneratorTier3, CustomItemList.TimeAccelerationFieldGeneratorTier4,
        CustomItemList.TimeAccelerationFieldGeneratorTier5, CustomItemList.TimeAccelerationFieldGeneratorTier6,
        CustomItemList.TimeAccelerationFieldGeneratorTier7, CustomItemList.TimeAccelerationFieldGeneratorTier8 };

    @Override
    public void run() {

        for (int t = 1; t < 9; t++) {
            int finalT = t;
            RecipeModifiers.modify(
                "bec/eoh_compression_" + t,
                VariantNames.RECURSION_SQUARED,
                RecipePhase.SUBSTITUTE,
                d -> {
                    d.itemIn()
                        .replace(
                            CustomItemList.EOH_Reinforced_Spatial_Casing.get(1),
                            EOH_COMPRESSION[finalT - 1].get(1));
                });

            RecipeModifiers.modify(
                "bec/eoh_dilation_" + t,
                VariantNames.RECURSION_SQUARED,
                RecipePhase.SUBSTITUTE,
                d -> {
                    d.itemIn()
                        .replace(CustomItemList.EOH_Reinforced_Temporal_Casing.get(1), EOH_DILATION[finalT - 1].get(1));
                });
        }

        RecipeModifiers.modify("bec/gorge_modulator_2", VariantNames.RECURSION_SQUARED, RecipePhase.SUBSTITUTE, d -> {
            d.itemIn()
                .replace(
                    CustomItemList.Godforge_MagneticConfinementCasing.get(1),
                    CustomItemList.Godforge_GravitonFlowModulatorTier1.get(1));
        });

        RecipeModifiers.modify("bec/gorge_modulator_3", VariantNames.RECURSION_SQUARED, RecipePhase.SUBSTITUTE, d -> {
            d.itemIn()
                .replace(
                    CustomItemList.Godforge_MagneticConfinementCasing.get(1),
                    CustomItemList.Godforge_GravitonFlowModulatorTier2.get(1));
        });
    }
}

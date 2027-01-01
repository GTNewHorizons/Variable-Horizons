package com.LazyFlesh.variablehorizons.variants.invasive;

import com.LazyFlesh.variablehorizons.Config.SkyblockConfig;
import com.LazyFlesh.variablehorizons.util.variantRecipeAdder;
import com.LazyFlesh.variablehorizons.variants.VariantLoader;
import com.LazyFlesh.variablehorizons.variants.VariantNames;

import gregtech.GTMod;
import gregtech.common.config.Worldgen;

public class Skyblock extends VariantLoader {

    @Override
    public void loadVariant(VariantNames... activeVariants) {
        // the hodgepodge mixins have been ported here, because early mixins are hard to toggle config on.
        // disable asteroids in end
        Worldgen.endAsteroids.generateEndAsteroids = false;
        if (SkyblockConfig.disableMobCramming) {
            // disable entity cramming (makes mob farms behave better)
            GTMod.proxy.mMaxEqualEntitiesAtOneSpot = -1;
        }
    }

    @Override
    public void variantRecipes(VariantNames... activeVariants) {
        variantRecipeAdder.skyblockRecipes();
    }
}

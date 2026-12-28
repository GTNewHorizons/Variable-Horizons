package com.LazyFlesh.variablehorizons.variants.invasive;

import com.LazyFlesh.variablehorizons.variants.VariantLoader;
import com.LazyFlesh.variablehorizons.variants.VariantNames;

public class AlteredPricing extends VariantLoader {

    @Override
    public void loadVariant(VariantNames... activeVariants) {
        VariantNames.ALTERED_PRICING.hasLoaded = true;
    }

    @Override
    public void variantRecipes(VariantNames... activeVariants) {}
}

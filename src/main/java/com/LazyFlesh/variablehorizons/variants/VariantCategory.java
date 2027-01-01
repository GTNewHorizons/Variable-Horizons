package com.LazyFlesh.variablehorizons.variants;

import net.minecraft.util.ResourceLocation;

public enum VariantCategory {

    ALL("all"),
    WORLD("world"),
    RECIPES("recipes"),
    DIFFICULTY("difficulty"),
    MISC("misc");

    private final String id;
    public final ResourceLocation icon;

    VariantCategory(String id) {
        this.id = id;
        this.icon = new ResourceLocation("variablehorizons", "textures/gui/categories/" + id + ".png");
    }

    public boolean contains(VariantNames variant) {
        return this == ALL || variant.categories.contains(this);
    }

    public String getTranslationKey() {
        return "variantgui.category." + id;
    }
}
